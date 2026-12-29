package com.hcl.designpatterns;

import com.hcl.designpatterns.model.Student;
import com.hcl.designpatterns.repository.*;
import com.hcl.designpatterns.service.*;
import com.hcl.designpatterns.strategy.*;
import com.hcl.designpatterns.validation.StudentValidator;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Student Registration ===");

        Student student = new Student(
                101,
                "Varshini",
                "student@example.com"
        );

        StudentService studentService = new StudentService(
                new StudentValidator(),
                new InMemoryStudentRepository(),
                new ConsoleEmailService()
        );

        studentService.registerStudent(student);

        System.out.println("\n=== Fee Calculation ===");

        double baseFee = 10000;

        FeeService regularService =
                new FeeService(new RegularFeeStrategy());

        FeeService scholarshipService =
                new FeeService(new ScholarshipFeeStrategy());

        System.out.println("Base fee: " + baseFee);

        System.out.println("Regular student fee: " +
                regularService.calculateFee(baseFee));

        System.out.println("Scholarship student fee: " +
                scholarshipService.calculateFee(baseFee));

        System.out.println("\n=== Invalid Student Test ===");

        try {

            studentService.registerStudent(
                    new Student(102, "", "invalid-email")
            );

        } catch (IllegalArgumentException ex) {

            System.out.println(ex.getMessage());
        }
    }
}