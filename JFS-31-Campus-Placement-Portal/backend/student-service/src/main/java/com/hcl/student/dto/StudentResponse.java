package com.hcl.student.dto;

public record StudentResponse(
        Long studentId,
        Long userId,
        String registerNumber,
        Long departmentId,
        String departmentName,
        String phone,
        String skills
) {
}