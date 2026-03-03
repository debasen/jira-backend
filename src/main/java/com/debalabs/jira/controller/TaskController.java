package com.debalabs.jira.controller;

import com.debalabs.jira.dto.TaskDTOs;
import com.debalabs.jira.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskDTOs.TaskResponse> createTask(
            @Valid @RequestBody TaskDTOs.CreateTaskRequest request) {
        TaskDTOs.TaskResponse response = taskService.createTask(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskDTOs.TaskResponse>> getAllTasks(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String issueType) {
        if (status != null) {
            return ResponseEntity.ok(taskService.getTasksByStatus(status));
        }
        if (issueType != null) {
            return ResponseEntity.ok(taskService.getTasksByIssueType(issueType));
        }
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskDTOs.TaskResponse> getTaskById(@PathVariable UUID id) {
        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    @GetMapping("/feature/{featureId}")
    public ResponseEntity<List<TaskDTOs.TaskResponse>> getTasksByFeature(@PathVariable UUID featureId) {
        return ResponseEntity.ok(taskService.getTasksByFeature(featureId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskDTOs.TaskResponse> updateTask(
            @PathVariable UUID id,
            @Valid @RequestBody TaskDTOs.UpdateTaskRequest request) {
        return ResponseEntity.ok(taskService.updateTask(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<TaskDTOs.TaskResponse> updateTaskStatus(
            @PathVariable UUID id,
            @Valid @RequestBody TaskDTOs.UpdateTaskStatusRequest request) {
        return ResponseEntity.ok(taskService.updateTaskStatus(id, request.status()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable UUID id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
