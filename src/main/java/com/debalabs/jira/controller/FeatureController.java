package com.debalabs.jira.controller;

import com.debalabs.jira.dto.FeatureDTOs;
import com.debalabs.jira.service.FeatureService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/features")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FeatureController {

    private final FeatureService featureService;

    @PostMapping
    public ResponseEntity<FeatureDTOs.FeatureResponse> createFeature(
            @Valid @RequestBody FeatureDTOs.CreateFeatureRequest request) {
        FeatureDTOs.FeatureResponse response = featureService.createFeature(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<FeatureDTOs.FeatureResponse>> getAllFeatures() {
        return ResponseEntity.ok(featureService.getAllFeatures());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FeatureDTOs.FeatureResponse> getFeatureById(@PathVariable UUID id) {
        return ResponseEntity.ok(featureService.getFeatureById(id));
    }

    @GetMapping("/epic/{epicId}")
    public ResponseEntity<List<FeatureDTOs.FeatureResponse>> getFeaturesByEpic(@PathVariable UUID epicId) {
        return ResponseEntity.ok(featureService.getFeaturesByEpic(epicId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FeatureDTOs.FeatureResponse> updateFeature(
            @PathVariable UUID id,
            @Valid @RequestBody FeatureDTOs.UpdateFeatureRequest request) {
        return ResponseEntity.ok(featureService.updateFeature(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeature(@PathVariable UUID id) {
        featureService.deleteFeature(id);
        return ResponseEntity.noContent().build();
    }
}
