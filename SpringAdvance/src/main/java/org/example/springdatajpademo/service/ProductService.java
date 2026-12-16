package org.example.springdatajpademo.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.springdatajpademo.dto.ProductDto;
import org.example.springdatajpademo.dto.ProductResponseDto;
import org.example.springdatajpademo.entities.Product;
import org.example.springdatajpademo.repository.ProductRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    private ProductResponseDto map(Product product) {
        return new ProductResponseDto(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.isActive()
        );
    }

    // Get only active products for the public catalog
    public List<ProductResponseDto> getActiveCatalog() {
        return productRepository.findAllByActiveTrueOrderByNameAsc()
                .stream()
                .map(this::map)
                .toList();
    }

    // Admin can see all products, including inactive ones
    public List<ProductResponseDto> getAllForAdmin() {
        return productRepository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    // Get a single active product
    @Cacheable(value = "products", key = "#id")
    public ProductResponseDto getById(Long id) {
        log.info("Getting product from DB for Id: {}", id);
        Product product = productRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return map(product);
    }

    // Create a new product
    public ProductResponseDto create(ProductDto dto) {

        if (productRepository.existsByNameIgnoreCase(dto.getName())) {
            throw new RuntimeException("Product with this name already exists");
        }

        Product product = new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setActive(true);

        Product savedProduct = productRepository.save(product);

        return map(savedProduct);
    }

    // Update an existing product
    @CacheEvict(value = "products", key = "#id")
    public ProductResponseDto update(Long id, ProductDto dto) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (productRepository.existsByNameIgnoreCaseAndIdNot(dto.getName(), id)) {
            throw new RuntimeException("Another product with this name already exists");
        }

        product.setName(dto.getName());
        product.setPrice(dto.getPrice());

        Product updatedProduct = productRepository.save(product);

        return map(updatedProduct);
    }

    // Soft delete: mark product as inactive
    public void deactivate(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setActive(false);

        productRepository.save(product);
    }
}