package com.debalabs.jira.repository;

import com.debalabs.jira.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {
    List<Task> findByFeatureId(UUID featureId);
    List<Task> findByFeatureIdAndStatus(UUID featureId, Task.Status status);
    List<Task> findByStatus(Task.Status status);
    List<Task> findByAssignee(String assignee);
    List<Task> findByIssueType(Task.IssueType issueType);
}
