package com.hcl.books.dto;

import com.hcl.books.validation.ValidIsbn;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request for creating or updating a book")
public record BookRequest(

    @Schema(
        description = "Title of the book",
        example = "Effective Java"
    )
    @NotBlank(message = "Title is required")
    @Size(max = 150, message = "Title must not exceed 150 characters")
    String title,

    @Schema(
        description = "Name of the author",
        example = "James"
    )
    @NotBlank(message = "Author is required")
    @Size(max = 100, message = "Author must not exceed 100 characters")
    String author,

    @Schema(
        description = "Price of the book",
        example = "850"
    )
    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    Double price,

    @Schema(
        description = "Valid ISBN-10 or ISBN-13 number",
        example = "9780134685991"
    )
    @NotBlank(message = "ISBN is required")
    @ValidIsbn
    String isbn

) {}