package com.hcl.student.dto;

import java.math.BigDecimal;

public record AcademicRecordResponse(
        Long recordId,
        Long studentId,
        Integer graduationYear,
        BigDecimal cgpa,
        BigDecimal tenthPercentage,
        BigDecimal twelfthPercentage,
        Integer activeBacklogs
) {
}