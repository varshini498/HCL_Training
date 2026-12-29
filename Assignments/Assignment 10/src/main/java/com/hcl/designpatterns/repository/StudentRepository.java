package com.hcl.designpatterns.repository;

import com.hcl.designpatterns.model.Student;

public interface StudentRepository {

    void save(Student student);
}