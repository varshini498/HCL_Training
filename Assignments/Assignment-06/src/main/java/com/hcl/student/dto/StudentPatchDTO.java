package com.hcl.student.dto;

import jakarta.validation.constraints.*;

public record StudentPatchDTO(

    @Pattern(regexp = ".*\\S.*", message = "Name must not be blank")
    String name,

    @Pattern(regexp = ".*\\S.*", message = "Department must not be blank")
    String department,

    @DecimalMin(value = "0.0", message = "Marks must be at least 0")
    @DecimalMax(value = "100.0", message = "Marks must not exceed 100")
    Double marks

) {}