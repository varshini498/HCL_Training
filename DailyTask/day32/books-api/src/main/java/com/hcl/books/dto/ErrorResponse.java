package com.hcl.books.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(description = "Standard API error response")
public record ErrorResponse(

    @Schema(example = "about:blank")
    String type,

    @Schema(example = "Validation Failed")
    String title,

    @Schema(example = "400")
    int status,

    @Schema(example = "Request validation failed")
    String detail,

    @Schema(example = "/api/v1/books")
    String instance,

    @Schema(description = "Field errors when validation fails")
    List<FieldError> errors

) {

    public record FieldError(

        @Schema(example = "price")
        String field,

        @Schema(example = "Price must be positive")
        String message

    ) {}
}