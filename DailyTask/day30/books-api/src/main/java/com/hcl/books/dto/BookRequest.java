package com.hcl.books.dto;

import com.hcl.books.validation.ValidIsbn;
import jakarta.validation.constraints.*;

public record BookRequest(

        @NotBlank(message = "Title is required")
        @Size(max = 150, message = "Title must not exceed 150 characters")
        String title,

        @NotBlank(message = "Author is required")
        @Size(max = 100, message = "Author must not exceed 100 characters")
        String author,

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be positive")
        Double price,

        @NotBlank(message = "ISBN is required")
        @ValidIsbn
        String isbn

) {
}