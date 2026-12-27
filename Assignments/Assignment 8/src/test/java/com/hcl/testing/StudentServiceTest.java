package com.hcl.testing;

import com.hcl.testing.model.Student;
import com.hcl.testing.repository.StudentRepository;
import com.hcl.testing.service.GradeCalculator;
import com.hcl.testing.service.StudentService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    private StudentService service;

    @BeforeEach
    void setUp() {
        service = new StudentService(
                repository, new GradeCalculator());
    }

    @Test
    void testGetStudentGrade() {

        Student student = new Student(
                1L, "Varshini", 85);

        when(repository.findById(1L))
                .thenReturn(Optional.of(student));

        String grade = service.getStudentGrade(1L);

        assertEquals("DISTINCTION", grade);

        verify(repository, times(1)).findById(1L);
    }

    @Test
    void testStudentNotFound() {

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception =
                assertThrows(ResponseStatusException.class,
                        () -> service.getStudentGrade(99L));

        assertEquals(HttpStatus.NOT_FOUND,
                exception.getStatusCode());

        verify(repository, times(1)).findById(99L);
    }
}