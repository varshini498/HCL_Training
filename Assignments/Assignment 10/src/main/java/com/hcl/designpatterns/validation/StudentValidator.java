package com.hcl.designpatterns.validation;

import com.hcl.designpatterns.model.Student;

public class StudentValidator {

    public void validate(Student student) {

        if (student == null ||
                student.id() <= 0 ||
                student.name() == null ||
                student.name().isBlank() ||
                student.email() == null ||
                !student.email().contains("@")) {

            throw new IllegalArgumentException(
                    "Invalid student details");
        }

        System.out.println("Student validation successful");
    }
}