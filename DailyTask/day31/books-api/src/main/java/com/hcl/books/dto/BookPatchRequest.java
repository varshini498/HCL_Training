package com.hcl.books.dto;

import com.hcl.books.validation.ValidIsbn;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
    description = "Request for partially updating a book",
    example = """
    {
        "price": 950
    }
    """
)
public record BookPatchRequest(

    @Schema(
        description = "Updated book title",
        example = "Effective Java"
    )
    @Size(max = 150, message = "Title must not exceed 150 characters")
    @Pattern(
        regexp = "[\\s\\S]*\\S[\\s\\S]*",
        message = "Title must not be blank"
    )
    String title,

    @Schema(
        description = "Updated author name",
        example = "James"
    )
    @Size(max = 100, message = "Author must not exceed 100 characters")
    @Pattern(
        regexp = "[\\s\\S]*\\S[\\s\\S]*",
        message = "Author must not be blank"
    )
    String author,

    @Schema(
        description = "Updated book price",
        example = "950"
    )
    @Positive(message = "Price must be positive")
    Double price,

    @Schema(
        description = "Updated ISBN number",
        example = "9780134685991"
    )
    @ValidIsbn
    String isbn

) {}