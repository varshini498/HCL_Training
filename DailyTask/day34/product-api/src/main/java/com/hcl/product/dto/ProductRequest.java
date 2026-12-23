package com.hcl.product.dto;

import jakarta.validation.constraints.*;

public record ProductRequest(

        @NotBlank
        @Size(max = 100)
        String name,

        @Size(max = 255)
        String description,

        @NotNull
        @PositiveOrZero
        Double price,

        @NotNull
        @PositiveOrZero
        Integer quantity

) {
}