package com.hcl.books.controller;

import com.hcl.books.dto.BookRequest;
import com.hcl.books.dto.BookPatchRequest;
import com.hcl.books.dto.BookResponse;
import com.hcl.books.service.BookService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.access.prepost.PreAuthorize;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
@Tag(name = "Books", description = "Book management APIs")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }
@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(summary = "Get all books")
    @GetMapping
    public ResponseEntity<List<BookResponse>> getAllBooks(
            @RequestParam(required = false) String title) {

        return ResponseEntity.ok(
                bookService.getAllBooks(title));
    }
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(summary = "Get book by ID")
    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> getBook(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                bookService.getBook(id));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create a new book")
    @PostMapping
    public ResponseEntity<BookResponse> createBook(
            @Valid @RequestBody BookRequest request) {

        BookResponse response = bookService.createBook(request);

        URI location = URI.create(
                "/api/v1/books/" + response.id());

        return ResponseEntity.created(location).body(response);
    }
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update a book")
    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookRequest request) {

        return ResponseEntity.ok(
                bookService.updateBook(id, request));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Partially update a book")
    @PatchMapping("/{id}")
    public ResponseEntity<BookResponse> patchBook(
            @PathVariable Long id,
            @Valid @RequestBody BookPatchRequest request) {

        return ResponseEntity.ok(
                bookService.patchBook(id, request));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete a book")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(
            @PathVariable Long id) {

        bookService.deleteBook(id);

        return ResponseEntity.noContent().build();
    }
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(summary = "Search books by author")
    @GetMapping("/search")
    public ResponseEntity<List<BookResponse>> searchByAuthor(
            @RequestParam String author) {

        return ResponseEntity.ok(
                bookService.searchByAuthor(author));
    }

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(summary = "Get paginated and sorted books")
    @GetMapping("/page")
    public ResponseEntity<Page<BookResponse>> getPaginatedBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid page or size");
        }

        if (!List.of("id", "title", "price").contains(sortBy)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid sort field");
        }

        if (!direction.equalsIgnoreCase("asc")
                && !direction.equalsIgnoreCase("desc")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid sort direction");
        }

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        if (!sortBy.equals("id")) {
            sort = sort.and(Sort.by("id"));
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        return ResponseEntity.ok(
                bookService.getPaginatedBooks(pageable));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Borrow a book with rollback demonstration")
    @PostMapping("/{id}/borrow")
    public ResponseEntity<BookResponse> borrowBook(
            @PathVariable Long id,
            @RequestParam(defaultValue = "false") boolean fail) {

        return ResponseEntity.ok(
                bookService.borrowBook(id, fail));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Borrow book using optimistic locking")
@PostMapping("/{id}/borrow-version")
public ResponseEntity<BookResponse> borrowWithVersion(
        @PathVariable Long id,
        @RequestParam Long version) {

    return ResponseEntity.ok(
            bookService.borrowWithVersion(id, version));
}
}