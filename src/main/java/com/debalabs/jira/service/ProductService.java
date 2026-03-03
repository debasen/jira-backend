package com.debalabs.jira.service;

import com.debalabs.jira.dto.ProductDTOs;
import com.debalabs.jira.entity.Product;
import com.debalabs.jira.exception.ResourceNotFoundException;
import com.debalabs.jira.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    public ProductDTOs.ProductResponse createProduct(ProductDTOs.CreateProductRequest request) {
        if (productRepository.existsByKey(request.key())) {
            throw new IllegalArgumentException("Product with key '" + request.key() + "' already exists");
        }

        Product product = Product.builder()
                .name(request.name())
                .key(request.key())
                .description(request.description())
                .build();

        Product saved = productRepository.save(product);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<ProductDTOs.ProductResponse> getAllProducts() {
        return productRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ProductDTOs.ProductResponse getProductById(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));
        return mapToResponse(product);
    }

    public ProductDTOs.ProductResponse updateProduct(UUID id, ProductDTOs.UpdateProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));

        product.setName(request.name());
        product.setDescription(request.description());

        Product updated = productRepository.save(product);
        return mapToResponse(updated);
    }

    public void deleteProduct(UUID id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product", "id", id);
        }
        productRepository.deleteById(id);
    }

    private ProductDTOs.ProductResponse mapToResponse(Product product) {
        return ProductDTOs.ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .key(product.getKey())
                .description(product.getDescription())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();
    }
}
