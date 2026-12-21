package com.hcl.books.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Book details returned by the API")
public record BookResponse(

    @Schema(
        description = "Unique book ID",
        example = "1"
    )
    Long id,

    @Schema(
        description = "Title of the book",
        example = "Effective Java"
    )
    String title,

    @Schema(
        description = "Name of the author",
        example = "James"
    )
    String author,

    @Schema(
        description = "Price of the book",
        example = "850"
    )
    double price,

    @Schema(
        description = "ISBN number of the book",
        example = "9780134685991"
    )
    String isbn

) {}