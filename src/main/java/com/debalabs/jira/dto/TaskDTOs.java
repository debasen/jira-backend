package com.debalabs.jira.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

public class TaskDTOs {

    @Builder
    public record CreateTaskRequest(
            @NotNull(message = "Feature ID is required")
            UUID featureId,

            @NotBlank(message = "Title is required")
            @Size(max = 255, message = "Title must be less than 255 characters")
            String title,

            String description,

            String priority,

            String issueType,

            String assignee
    ) {}

    @Builder
    public record UpdateTaskRequest(
            @NotBlank(message = "Title is required")
            @Size(max = 255, message = "Title must be less than 255 characters")
            String title,

            String description,

            String priority,

            String issueType,

            String assignee
    ) {}

    @Builder
    public record UpdateTaskStatusRequest(
            @NotBlank(message = "Status is required")
            String status
    ) {}

    @Builder
    public record TaskResponse(
            UUID id,
            UUID featureId,
            String featureName,
            String title,
            String description,
            String status,
            String priority,
            String issueType,
            String assignee,
            Instant createdAt,
            Instant updatedAt
    ) {}
}
