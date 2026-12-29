package com.hcl.designpatterns.repository;

import com.hcl.designpatterns.model.Student;
import java.util.HashMap;
import java.util.Map;

public class InMemoryStudentRepository
        implements StudentRepository {

    private final Map<Integer, Student> database =
            new HashMap<>();

    @Override
    public void save(Student student) {

        database.put(student.id(), student);

        System.out.println("Student saved successfully");
    }
}