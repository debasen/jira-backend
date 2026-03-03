package com.debalabs.jira.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

public class FeatureDTOs {

    @Builder
    public record CreateFeatureRequest(
            @NotNull(message = "Epic ID is required")
            UUID epicId,

            @NotBlank(message = "Name is required")
            @Size(max = 255, message = "Name must be less than 255 characters")
            String name
    ) {}

    @Builder
    public record UpdateFeatureRequest(
            @NotBlank(message = "Name is required")
            @Size(max = 255, message = "Name must be less than 255 characters")
            String name,

            String status
    ) {}

    @Builder
    public record FeatureResponse(
            UUID id,
            UUID epicId,
            String epicName,
            String name,
            String status,
            Instant createdAt,
            Instant updatedAt
    ) {}
}
