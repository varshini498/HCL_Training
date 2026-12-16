package com.hcl.student.controller;

import com.hcl.student.dto.StudentDTO;
import com.hcl.student.dto.StudentPatchDTO;
import com.hcl.student.entity.Student;
import com.hcl.student.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return service.getStudentById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student addStudent(@Valid @RequestBody StudentDTO dto) {
        return service.addStudent(dto);
    }

    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentDTO dto) {
        return service.updateStudent(id, dto);
    }

    @PatchMapping("/{id}")
    public Student patchStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentPatchDTO dto) {
        return service.patchStudent(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
    }
}