package com.hcl.designpatterns.service;

import com.hcl.designpatterns.model.Student;
import com.hcl.designpatterns.repository.StudentRepository;
import com.hcl.designpatterns.validation.StudentValidator;

public class StudentService {

    private final StudentValidator validator;
    private final StudentRepository repository;
    private final EmailService emailService;

    public StudentService(
            StudentValidator validator,
            StudentRepository repository,
            EmailService emailService) {

        this.validator = validator;
        this.repository = repository;
        this.emailService = emailService;
    }

    public void registerStudent(Student student) {

        validator.validate(student);

        repository.save(student);

        emailService.sendEmail(student.email());
    }
}