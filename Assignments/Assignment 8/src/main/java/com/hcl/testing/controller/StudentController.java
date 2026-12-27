package com.hcl.testing.controller;

import com.hcl.testing.service.StudentService;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/{id}/grade")
    public Map<String, String> getGrade(@PathVariable Long id) {

        return Map.of(
                "grade", service.getStudentGrade(id));
    }
}