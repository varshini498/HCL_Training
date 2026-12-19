package com.hcl.books.dto;

import com.hcl.books.validation.ValidIsbn;
import jakarta.validation.constraints.*;

public record BookPatchRequest(

        @Size(max = 150, message = "Title must not exceed 150 characters")
        @Pattern(regexp = "(?s).*\\S.*",
                 message = "Title must not be blank")
        String title,

        @Size(max = 100, message = "Author must not exceed 100 characters")
        @Pattern(regexp = "(?s).*\\S.*",
                 message = "Author must not be blank")
        String author,

        @Positive(message = "Price must be positive")
        Double price,

        @ValidIsbn
        String isbn

) {
}