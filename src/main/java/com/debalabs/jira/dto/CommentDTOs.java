package com.debalabs.jira.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

public class CommentDTOs {

    @Builder
    public record CreateCommentRequest(
            @NotNull(message = "Task ID is required")
            UUID taskId,

            @NotBlank(message = "Author is required")
            @Size(max = 255, message = "Author must be less than 255 characters")
            String author,

            @NotBlank(message = "Content is required")
            String content
    ) {}

    @Builder
    public record UpdateCommentRequest(
            @NotBlank(message = "Content is required")
            String content
    ) {}

    @Builder
    public record CommentResponse(
            UUID id,
            UUID taskId,
            String taskTitle,
            String author,
            String content,
            Instant createdAt,
            Instant updatedAt
    ) {}
}
