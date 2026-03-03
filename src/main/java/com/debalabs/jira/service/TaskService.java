package com.debalabs.jira.service;

import com.debalabs.jira.dto.TaskDTOs;
import com.debalabs.jira.entity.Feature;
import com.debalabs.jira.entity.Task;
import com.debalabs.jira.exception.ResourceNotFoundException;
import com.debalabs.jira.repository.FeatureRepository;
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
public class TaskService {

    private final TaskRepository taskRepository;
    private final FeatureRepository featureRepository;

    public TaskDTOs.TaskResponse createTask(TaskDTOs.CreateTaskRequest request) {
        Feature feature = featureRepository.findById(request.featureId())
                .orElseThrow(() -> new ResourceNotFoundException("Feature", "id", request.featureId()));

        Task.Priority priority = request.priority() != null 
                ? Task.Priority.valueOf(request.priority()) 
                : Task.Priority.MEDIUM;

        Task.IssueType issueType = request.issueType() != null
                ? Task.IssueType.valueOf(request.issueType())
                : Task.IssueType.TASK;

        Task task = Task.builder()
                .feature(feature)
                .title(request.title())
                .description(request.description())
                .status(Task.Status.TODO)
                .priority(priority)
                .issueType(issueType)
                .assignee(request.assignee())
                .build();

        Task saved = taskRepository.save(task);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<TaskDTOs.TaskResponse> getAllTasks() {
        return taskRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TaskDTOs.TaskResponse> getTasksByFeature(UUID featureId) {
        return taskRepository.findByFeatureId(featureId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TaskDTOs.TaskResponse> getTasksByStatus(String status) {
        return taskRepository.findByStatus(Task.Status.valueOf(status)).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TaskDTOs.TaskResponse> getTasksByIssueType(String issueType) {
        return taskRepository.findByIssueType(Task.IssueType.valueOf(issueType)).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TaskDTOs.TaskResponse getTaskById(UUID id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "id", id));
        return mapToResponse(task);
    }

    public TaskDTOs.TaskResponse updateTask(UUID id, TaskDTOs.UpdateTaskRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "id", id));

        task.setTitle(request.title());
        task.setDescription(request.description());
        if (request.priority() != null) {
            task.setPriority(Task.Priority.valueOf(request.priority()));
        }
        if (request.issueType() != null) {
            task.setIssueType(Task.IssueType.valueOf(request.issueType()));
        }
        task.setAssignee(request.assignee());

        Task updated = taskRepository.save(task);
        return mapToResponse(updated);
    }

    public TaskDTOs.TaskResponse updateTaskStatus(UUID id, String status) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "id", id));

        task.setStatus(Task.Status.valueOf(status));
        Task updated = taskRepository.save(task);
        return mapToResponse(updated);
    }

    public void deleteTask(UUID id) {
        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException("Task", "id", id);
        }
        taskRepository.deleteById(id);
    }

    private TaskDTOs.TaskResponse mapToResponse(Task task) {
        return TaskDTOs.TaskResponse.builder()
                .id(task.getId())
                .featureId(task.getFeature().getId())
                .featureName(task.getFeature().getName())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus().name())
                .priority(task.getPriority().name())
                .issueType(task.getIssueType().name())
                .assignee(task.getAssignee())
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .build();
    }
}
