package com.hcl.product.controller;

import com.hcl.product.dto.ProductDto;
import com.hcl.product.dto.ProductRequest;
import com.hcl.product.service.ProductService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductDto> createProduct(
            @Valid @RequestBody ProductRequest request) {

        ProductDto product = productService.createProduct(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(product.id())
                .toUri();

        return ResponseEntity.created(location).body(product);
    }

    @GetMapping
    public Page<ProductDto> getAllProducts(
            @PageableDefault(size = 10, sort = "id")
            Pageable pageable) {

        return productService.getAllProducts(pageable);
    }

    @GetMapping("/{id}")
    public ProductDto getProductById(
            @PathVariable @Positive Long id) {

        return productService.getProductById(id);
    }

    @PutMapping("/{id}")
    public ProductDto updateProduct(
            @PathVariable @Positive Long id,
            @Valid @RequestBody ProductRequest request) {

        return productService.updateProduct(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable @Positive Long id) {

        productService.deleteProduct(id);

        return ResponseEntity.noContent().build();
    }
}