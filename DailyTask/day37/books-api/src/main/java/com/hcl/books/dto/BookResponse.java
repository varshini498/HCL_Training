package com.hcl.books.dto;

public record BookResponse(
        Long id,
        String title,
        String author,
        double price,
        String isbn,
        int availableCopies,
        Long version
) {
}