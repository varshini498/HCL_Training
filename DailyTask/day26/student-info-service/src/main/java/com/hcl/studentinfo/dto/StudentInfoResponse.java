package com.hcl.studentinfo.dto;

public record StudentInfoResponse(
        String applicationName,
        String collegeName,
        int maxStudents
) {
}