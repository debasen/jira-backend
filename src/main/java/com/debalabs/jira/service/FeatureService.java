package com.debalabs.jira.service;

import com.debalabs.jira.dto.FeatureDTOs;
import com.debalabs.jira.entity.Epic;
import com.debalabs.jira.entity.Feature;
import com.debalabs.jira.exception.ResourceNotFoundException;
import com.debalabs.jira.repository.EpicRepository;
import com.debalabs.jira.repository.FeatureRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class FeatureService {

    private final FeatureRepository featureRepository;
    private final EpicRepository epicRepository;

    public FeatureDTOs.FeatureResponse createFeature(FeatureDTOs.CreateFeatureRequest request) {
        Epic epic = epicRepository.findById(request.epicId())
                .orElseThrow(() -> new ResourceNotFoundException("Epic", "id", request.epicId()));

        Feature feature = Feature.builder()
                .epic(epic)
                .name(request.name())
                .status(Feature.Status.TODO)
                .build();

        Feature saved = featureRepository.save(feature);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<FeatureDTOs.FeatureResponse> getAllFeatures() {
        return featureRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<FeatureDTOs.FeatureResponse> getFeaturesByEpic(UUID epicId) {
        return featureRepository.findByEpicId(epicId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public FeatureDTOs.FeatureResponse getFeatureById(UUID id) {
        Feature feature = featureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Feature", "id", id));
        return mapToResponse(feature);
    }

    public FeatureDTOs.FeatureResponse updateFeature(UUID id, FeatureDTOs.UpdateFeatureRequest request) {
        Feature feature = featureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Feature", "id", id));

        feature.setName(request.name());
        if (request.status() != null) {
            feature.setStatus(Feature.Status.valueOf(request.status()));
        }

        Feature updated = featureRepository.save(feature);
        return mapToResponse(updated);
    }

    public void deleteFeature(UUID id) {
        if (!featureRepository.existsById(id)) {
            throw new ResourceNotFoundException("Feature", "id", id);
        }
        featureRepository.deleteById(id);
    }

    private FeatureDTOs.FeatureResponse mapToResponse(Feature feature) {
        return FeatureDTOs.FeatureResponse.builder()
                .id(feature.getId())
                .epicId(feature.getEpic().getId())
                .epicName(feature.getEpic().getName())
                .name(feature.getName())
                .status(feature.getStatus().name())
                .createdAt(feature.getCreatedAt())
                .updatedAt(feature.getUpdatedAt())
                .build();
    }
}
