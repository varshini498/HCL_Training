package com.hcl.designpatterns.before;

import com.hcl.designpatterns.model.Student;
import java.util.HashMap;
import java.util.Map;

public class BadStudentService {

    private final Map<Integer, Student> database =
            new HashMap<>();

    public void registerStudent(Student student) {

        // Validation
        if (student.name().isBlank() ||
                !student.email().contains("@")) {
            throw new IllegalArgumentException(
                    "Invalid student details");
        }

        // Database access
        database.put(student.id(), student);
        System.out.println("Student saved");

        // Email sending
        System.out.println(
                "Confirmation email sent to " + student.email());
    }
}