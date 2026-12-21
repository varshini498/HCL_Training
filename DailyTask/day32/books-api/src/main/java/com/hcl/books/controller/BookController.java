package com.hcl.books.controller;

import com.hcl.books.dto.BookRequest;
import com.hcl.books.dto.BookResponse;
import com.hcl.books.dto.BookPatchRequest;
import com.hcl.books.dto.ErrorResponse;
import com.hcl.books.service.BookService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ExampleObject;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(
    value = "/api/v1/books",
    produces = {
        MediaType.APPLICATION_JSON_VALUE,
        MediaType.APPLICATION_XML_VALUE
    }
)
@Tag(
    name = "Books",
    description = "API endpoints for managing books"
)
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // GET ALL BOOKS

    @Operation(
        summary = "Get all books",
        description = "Retrieve all books with optional title filtering"
    )
    @ApiResponse(
        responseCode = "200",
        description = "Books retrieved successfully"
    )
    @GetMapping
    public ResponseEntity<List<BookResponse>> getAllBooks(
            @Parameter(
                description = "Filter books by title",
                example = "Effective Java"
            )
            @RequestParam(required = false) String title) {

        return ResponseEntity.ok(
                bookService.getAllBooks(title));
    }

    // GET BOOK BY ID

    @Operation(
        summary = "Get book by ID",
        description = "Retrieve a specific book using its ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Book retrieved successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid book ID",
            content = @Content(
                mediaType = "application/problem+json",
                schema = @Schema(
                    implementation = ErrorResponse.class
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Book not found",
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
                        "detail": "Book not found",
                        "instance": "/api/v1/books/999"
                    }
                    """
                )
            )
        )
    })
    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> getBook(
            @Parameter(
                description = "Unique book ID",
                example = "1"
            )
            @PathVariable Long id) {

        return ResponseEntity.ok(
                bookService.getBook(id));
    }

    // CREATE BOOK

    @Operation(
        summary = "Create a book",
        description = "Create a new book with valid book details"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Book created successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid book details",
            content = @Content(
                mediaType = "application/problem+json",
                schema = @Schema(
                    implementation = ErrorResponse.class
                ),
                examples = @ExampleObject(
                    value = """
                    {
                        "type": "about:blank",
                        "title": "Validation Failed",
                        "status": 400,
                        "detail": "Request validation failed",
                        "instance": "/api/v1/books",
                        "errors": [
                            {
                                "field": "price",
                                "message": "Price must be positive"
                            }
                        ]
                    }
                    """
                )
            )
        )
    })
    @PostMapping(
        consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<BookResponse> createBook(
            @Valid @RequestBody BookRequest request) {

        BookResponse book = bookService.createBook(request);

        URI location = URI.create(
                "/api/v1/books/" + book.id());

        return ResponseEntity.created(location).body(book);
    }

    @Operation(
        summary = "Update a book",
        description = "Replace all details of an existing book"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Book updated successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid book details or book ID",
            content = @Content(
                mediaType = "application/problem+json",
                schema = @Schema(
                    implementation = ErrorResponse.class
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Book not found",
            content = @Content(
                mediaType = "application/problem+json",
                schema = @Schema(
                    implementation = ErrorResponse.class
                )
            )
        )
    })
    @PutMapping(
        value = "/{id}",
        consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<BookResponse> updateBook(
            @Parameter(
                description = "Unique book ID",
                example = "1"
            )
            @PathVariable Long id,
            @Valid @RequestBody BookRequest request) {

        return ResponseEntity.ok(
                bookService.updateBook(id, request));
    }

    // DELETE BOOK

    @Operation(
        summary = "Delete a book",
        description = "Remove an existing book using its ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "204",
            description = "Book deleted successfully",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid book ID",
            content = @Content(
                mediaType = "application/problem+json",
                schema = @Schema(
                    implementation = ErrorResponse.class
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Book not found",
            content = @Content(
                mediaType = "application/problem+json",
                schema = @Schema(
                    implementation = ErrorResponse.class
                )
            )
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(
            @Parameter(
                description = "Unique book ID",
                example = "1"
            )
            @PathVariable Long id) {

        bookService.deleteBook(id);

        return ResponseEntity.noContent().build();
    }

    @Operation(
        summary = "Partially update a book",
        description = "Update only the provided book fields"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Book updated successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid update details or book ID",
            content = @Content(
                mediaType = "application/problem+json",
                schema = @Schema(
                    implementation = ErrorResponse.class
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Book not found",
            content = @Content(
                mediaType = "application/problem+json",
                schema = @Schema(
                    implementation = ErrorResponse.class
                )
            )
        )
    })
    @PatchMapping(
        value = "/{id}",
        consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<BookResponse> patchBook(
            @Parameter(
                description = "Unique book ID",
                example = "1"
            )
            @PathVariable Long id,
            @Valid @RequestBody BookPatchRequest request) {

        return ResponseEntity.ok(
                bookService.patchBook(id, request));
    }
    @Operation(
    summary = "Search books by author",
    description = "Search books using a partial author name"
)
@ApiResponse(
    responseCode = "200",
    description = "Matching books retrieved successfully"
)
@GetMapping("/search")
public ResponseEntity<List<BookResponse>> searchByAuthor(
        @Parameter(
            description = "Author name",
            example = "jam"
        )
        @RequestParam String author) {

    return ResponseEntity.ok(
            bookService.searchByAuthor(author));
}
}