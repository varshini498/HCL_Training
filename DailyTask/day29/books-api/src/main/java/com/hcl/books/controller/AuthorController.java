package com.hcl.books.controller;

import com.hcl.books.dto.BookResponse;
import com.hcl.books.service.BookService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(
    value = "/api/v1/authors",
    produces = {
        MediaType.APPLICATION_JSON_VALUE,
        MediaType.APPLICATION_XML_VALUE
    }
)
public class AuthorController {

    private final BookService bookService;

    public AuthorController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/{id}/books")
    public ResponseEntity<List<BookResponse>> getAuthorBooks(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                bookService.getBooksByAuthor(id)
        );
    }
}