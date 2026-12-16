package com.hcl.studentinfo.controller;

import com.hcl.studentinfo.dto.StudentInfoResponse;
import com.hcl.studentinfo.service.StudentInfoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentInfoController {

    private final StudentInfoService studentInfoService;

    public StudentInfoController(
            StudentInfoService studentInfoService) {
        this.studentInfoService = studentInfoService;
    }

    @GetMapping("/info")
    public StudentInfoResponse getStudentInfo() {
        return studentInfoService.getStudentInfo();
    }
}