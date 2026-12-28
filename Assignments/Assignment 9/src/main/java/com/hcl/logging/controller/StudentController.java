package com.hcl.logging.controller;

import com.hcl.logging.service.StudentService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private static final Logger logger =
            LoggerFactory.getLogger(StudentController.class);

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/grade")
    public ResponseEntity<String> getGrade(
            @RequestParam int marks) {

        logger.info("Grade request received");

        try {
            return ResponseEntity.ok(
                    service.calculateGrade(marks));

        } catch (IllegalArgumentException ex) {

            return ResponseEntity.badRequest()
                    .body("Invalid marks");
        }
    }

    @GetMapping("/failure")
    public ResponseEntity<String> testFailure() {

        logger.info("Service failure test requested");

        try {
            service.simulateFailure();

            return ResponseEntity.ok("Success");

        } catch (IllegalStateException ex) {

            return ResponseEntity.status(500)
                    .body("Service unavailable");
        }
    }
}