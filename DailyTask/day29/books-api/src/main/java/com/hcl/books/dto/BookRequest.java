package com.hcl.books.dto;

public record BookRequest(
    String title,
    String author,
    double price
) {}