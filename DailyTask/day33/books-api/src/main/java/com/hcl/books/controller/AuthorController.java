package com.hcl.books.controller;

import com.hcl.books.dto.BookResponse;
import com.hcl.books.service.BookService;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import com.hcl.books.dto.ErrorResponse;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ExampleObject;

import java.util.List;

@RestController
@RequestMapping(
    value = "/api/v1/authors",
    produces = {
        MediaType.APPLICATION_JSON_VALUE,
        MediaType.APPLICATION_XML_VALUE
    }
)
@Tag(
    name = "Authors",
    description = "API endpoints for author-related operations"
)
public class AuthorController {

    private final BookService bookService;

    public AuthorController(BookService bookService) {
        this.bookService = bookService;
    }

    @Operation(
        summary = "Get books by author",
        description = "Retrieve all books belonging to a specific author"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Books retrieved successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid author ID",
            content = @Content(
                mediaType = "application/problem+json",
                schema = @Schema(
                    implementation = ErrorResponse.class
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Author not found",
            content = @Content(
                mediaType = "application/problem+json",
                schema = @Schema(
                    implementation = ErrorResponse.class
                ),
                examples = @ExampleObject(
                    value = """
                    {
                        "type": "about:blank",
                        "title": "Not Found",
                        "status": 404,
                        "detail": "Author not found",
                        "instance": "/api/v1/authors/999/books"
                    }
                    """
                )
            )
        )
    })
    @GetMapping("/{id}/books")
    public ResponseEntity<List<BookResponse>> getAuthorBooks(
            @Parameter(
                description = "Unique author ID",
                example = "1"
            )
            @PathVariable Long id) {

        return ResponseEntity.ok(
                bookService.getBooksByAuthor(id)
        );
    }
}