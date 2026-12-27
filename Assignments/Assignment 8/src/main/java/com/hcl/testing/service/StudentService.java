package com.hcl.testing.service;

import com.hcl.testing.model.Student;
import com.hcl.testing.repository.StudentRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
public class StudentService {

    private final StudentRepository repository;
    private final GradeCalculator calculator;

    public StudentService(
            StudentRepository repository,
            GradeCalculator calculator) {

        this.repository = repository;
        this.calculator = calculator;
    }

    public String getStudentGrade(Long id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found"));

        return calculator.calculateGrade(student.marks());
    }
}