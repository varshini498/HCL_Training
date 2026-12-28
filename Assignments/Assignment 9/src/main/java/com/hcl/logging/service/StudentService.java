package com.hcl.logging.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private static final Logger logger =
            LoggerFactory.getLogger(StudentService.class);

    public String calculateGrade(int marks) {

        logger.info("Grade calculation started");

        if (marks < 0 || marks > 100) {

            logger.warn("Validation failed: marks outside allowed range");

            throw new IllegalArgumentException("Invalid marks");
        }

        String grade = marks >= 50 ? "PASS" : "FAIL";

        logger.info("Grade calculation completed successfully");

        return grade;
    }

    public void simulateFailure() {

        logger.error("Student service failed: simulated service failure");

        throw new IllegalStateException("Service unavailable");
    }
}