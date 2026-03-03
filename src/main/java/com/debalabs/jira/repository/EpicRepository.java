package com.debalabs.jira.repository;

import com.debalabs.jira.entity.Epic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface EpicRepository extends JpaRepository<Epic, UUID> {
    List<Epic> findByProductId(UUID productId);
    List<Epic> findByProductIdAndStatus(UUID productId, Epic.Status status);
}
