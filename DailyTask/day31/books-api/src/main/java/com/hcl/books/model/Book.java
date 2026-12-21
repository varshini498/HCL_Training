package com.hcl.books.model;

public record Book(
        Long id,
        String title,
        String author,
        double price,
        String isbn
) {
}