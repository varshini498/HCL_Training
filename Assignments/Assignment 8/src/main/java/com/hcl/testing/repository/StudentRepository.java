package com.hcl.testing.repository;

import com.hcl.testing.model.Student;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class StudentRepository {

    private final Map<Long, Student> students = new HashMap<>();

    public StudentRepository() {
        students.put(1L, new Student(1L, "Varshini", 85));
        students.put(2L, new Student(2L, "Priya", 65));
        students.put(3L, new Student(3L, "Rahul", 45));
    }

    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(students.get(id));
    }
}