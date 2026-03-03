package com.debalabs.jira.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

public class ProductDTOs {

    @Builder
    public record CreateProductRequest(
            @NotBlank(message = "Name is required")
            @Size(max = 255, message = "Name must be less than 255 characters")
            String name,

            @NotBlank(message = "Key is required")
            @Size(max = 50, message = "Key must be less than 50 characters")
            String key,

            String description
    ) {}

    @Builder
    public record UpdateProductRequest(
            @NotBlank(message = "Name is required")
            @Size(max = 255, message = "Name must be less than 255 characters")
            String name,

            String description
    ) {}

    @Builder
    public record ProductResponse(
            UUID id,
            String name,
            String key,
            String description,
            Instant createdAt,
            Instant updatedAt
    ) {}
}
