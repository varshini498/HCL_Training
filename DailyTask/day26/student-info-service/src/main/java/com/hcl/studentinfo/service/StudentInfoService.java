package com.hcl.studentinfo.service;

import com.hcl.studentinfo.config.StudentProperties;
import com.hcl.studentinfo.dto.StudentInfoResponse;
import org.springframework.stereotype.Service;

@Service
public class StudentInfoService {

    private final StudentProperties studentProperties;

    public StudentInfoService(
            StudentProperties studentProperties) {

        this.studentProperties = studentProperties;
    }

    public StudentInfoResponse getStudentInfo() {

        return new StudentInfoResponse(
                studentProperties.getApplicationName(),
                studentProperties.getCollegeName(),
                studentProperties.getMaxStudents()
        );
    }
}