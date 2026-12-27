package com.hcl.testing.service;

import org.springframework.stereotype.Component;

@Component
public class GradeCalculator {

    public String calculateGrade(int marks) {

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Invalid marks");
        }

        if (marks < 50) {
            return "FAIL";
        }

        if (marks < 75) {
            return "PASS";
        }

        return "DISTINCTION";
    }
}