package com.debalabs.jira.repository;

import com.debalabs.jira.entity.Feature;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface FeatureRepository extends JpaRepository<Feature, UUID> {
    List<Feature> findByEpicId(UUID epicId);
    List<Feature> findByEpicIdAndStatus(UUID epicId, Feature.Status status);
}
