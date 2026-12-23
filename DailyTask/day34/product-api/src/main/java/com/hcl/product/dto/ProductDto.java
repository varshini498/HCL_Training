package com.hcl.product.dto;

public record ProductDto(
        Long id,
        String name,
        String description,
        Double price,
        Integer quantity
) {
}