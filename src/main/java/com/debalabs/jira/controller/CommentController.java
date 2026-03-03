package com.debalabs.jira.controller;

import com.debalabs.jira.dto.CommentDTOs;
import com.debalabs.jira.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CommentController {

    private final CommentService commentService;

    @PostMapping
    public ResponseEntity<CommentDTOs.CommentResponse> createComment(
            @Valid @RequestBody CommentDTOs.CreateCommentRequest request) {
        CommentDTOs.CommentResponse response = commentService.createComment(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CommentDTOs.CommentResponse>> getAllComments() {
        return ResponseEntity.ok(commentService.getAllComments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommentDTOs.CommentResponse> getCommentById(@PathVariable UUID id) {
        return ResponseEntity.ok(commentService.getCommentById(id));
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<CommentDTOs.CommentResponse>> getCommentsByTask(@PathVariable UUID taskId) {
        return ResponseEntity.ok(commentService.getCommentsByTask(taskId));
    }

    @GetMapping("/task/{taskId}/count")
    public ResponseEntity<Long> getCommentCountForTask(@PathVariable UUID taskId) {
        return ResponseEntity.ok(commentService.getCommentCountForTask(taskId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CommentDTOs.CommentResponse> updateComment(
            @PathVariable UUID id,
            @Valid @RequestBody CommentDTOs.UpdateCommentRequest request) {
        return ResponseEntity.ok(commentService.updateComment(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable UUID id) {
        commentService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }
}
