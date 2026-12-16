package com.hcl.student.dto;

import jakarta.validation.constraints.*;

public record StudentDTO(

    @NotBlank(message = "Name is required")
    String name,

    @NotBlank(message = "Department is required")
    String department,

    @NotNull(message = "Marks are required")
    @DecimalMin(value = "0.0", message = "Marks must be at least 0")
    @DecimalMax(value = "100.0", message = "Marks must not exceed 100")
    Double marks

) {}