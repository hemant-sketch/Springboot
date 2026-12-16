package org.example.springdatajpademo.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.springdatajpademo.dto.ProductDto;
import org.example.springdatajpademo.dto.ProductResponseDto;
import org.example.springdatajpademo.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    // Public catalog: active products only (USER or ADMIN)
    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getActiveCatalog() {
        return ResponseEntity.ok(productService.getActiveCatalog());
    }

    // Admin: all products including inactive
    @GetMapping("/admin")
    public ResponseEntity<List<ProductResponseDto>> getAllForAdmin() {
        return ResponseEntity.ok(productService.getAllForAdmin());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getById(id));
    }

    @PostMapping
    public ResponseEntity<ProductResponseDto> create(
            @Valid @RequestBody ProductDto dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDto> update(
            @PathVariable Long id,
            @Valid @RequestBody ProductDto dto) {

        return ResponseEntity.ok(productService.update(id, dto));
    }

    // Soft delete: marks product inactive (ADMIN)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivate(@PathVariable Long id) {
        productService.deactivate(id);
        return ResponseEntity.noContent().build();
    }
}