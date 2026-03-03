package com.debalabs.jira.service;

import com.debalabs.jira.dto.CommentDTOs;
import com.debalabs.jira.entity.Comment;
import com.debalabs.jira.entity.Task;
import com.debalabs.jira.exception.ResourceNotFoundException;
import com.debalabs.jira.repository.CommentRepository;
import com.debalabs.jira.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CommentService {

    private final CommentRepository commentRepository;
    private final TaskRepository taskRepository;

    public CommentDTOs.CommentResponse createComment(CommentDTOs.CreateCommentRequest request) {
        Task task = taskRepository.findById(request.taskId())
                .orElseThrow(() -> new ResourceNotFoundException("Task", "id", request.taskId()));

        Comment comment = Comment.builder()
                .task(task)
                .author(request.author())
                .content(request.content())
                .build();

        Comment saved = commentRepository.save(comment);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<CommentDTOs.CommentResponse> getAllComments() {
        return commentRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<CommentDTOs.CommentResponse> getCommentsByTask(UUID taskId) {
        // Verify task exists
        if (!taskRepository.existsById(taskId)) {
            throw new ResourceNotFoundException("Task", "id", taskId);
        }
        return commentRepository.findByTaskIdOrderByCreatedAtDesc(taskId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CommentDTOs.CommentResponse getCommentById(UUID id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comment", "id", id));
        return mapToResponse(comment);
    }

    public CommentDTOs.CommentResponse updateComment(UUID id, CommentDTOs.UpdateCommentRequest request) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comment", "id", id));

        comment.setContent(request.content());

        Comment updated = commentRepository.save(comment);
        return mapToResponse(updated);
    }

    public void deleteComment(UUID id) {
        if (!commentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Comment", "id", id);
        }
        commentRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public long getCommentCountForTask(UUID taskId) {
        return commentRepository.countByTaskId(taskId);
    }

    private CommentDTOs.CommentResponse mapToResponse(Comment comment) {
        return CommentDTOs.CommentResponse.builder()
                .id(comment.getId())
                .taskId(comment.getTask().getId())
                .taskTitle(comment.getTask().getTitle())
                .author(comment.getAuthor())
                .content(comment.getContent())
                .createdAt(comment.getCreatedAt())
                .updatedAt(comment.getUpdatedAt())
                .build();
    }
}
