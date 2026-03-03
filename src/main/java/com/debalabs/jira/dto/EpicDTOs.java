package com.debalabs.jira.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

public class EpicDTOs {

    @Builder
    public record CreateEpicRequest(
            @NotNull(message = "Product ID is required")
            UUID productId,

            @NotBlank(message = "Name is required")
            @Size(max = 255, message = "Name must be less than 255 characters")
            String name
    ) {}

    @Builder
    public record UpdateEpicRequest(
            @NotBlank(message = "Name is required")
            @Size(max = 255, message = "Name must be less than 255 characters")
            String name,

            String status
    ) {}

    @Builder
    public record EpicResponse(
            UUID id,
            UUID productId,
            String productName,
            String name,
            String status,
            Instant createdAt,
            Instant updatedAt
    ) {}
}
