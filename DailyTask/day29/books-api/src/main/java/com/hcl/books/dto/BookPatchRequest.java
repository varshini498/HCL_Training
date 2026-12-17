package com.hcl.books.dto;

public record BookPatchRequest(
        String title,
        String author,
        Double price
) {
}