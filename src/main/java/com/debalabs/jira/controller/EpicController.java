package com.debalabs.jira.controller;

import com.debalabs.jira.dto.EpicDTOs;
import com.debalabs.jira.service.EpicService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/epics")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EpicController {

    private final EpicService epicService;

    @PostMapping
    public ResponseEntity<EpicDTOs.EpicResponse> createEpic(
            @Valid @RequestBody EpicDTOs.CreateEpicRequest request) {
        EpicDTOs.EpicResponse response = epicService.createEpic(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<EpicDTOs.EpicResponse>> getAllEpics() {
        return ResponseEntity.ok(epicService.getAllEpics());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EpicDTOs.EpicResponse> getEpicById(@PathVariable UUID id) {
        return ResponseEntity.ok(epicService.getEpicById(id));
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<EpicDTOs.EpicResponse>> getEpicsByProduct(@PathVariable UUID productId) {
        return ResponseEntity.ok(epicService.getEpicsByProduct(productId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EpicDTOs.EpicResponse> updateEpic(
            @PathVariable UUID id,
            @Valid @RequestBody EpicDTOs.UpdateEpicRequest request) {
        return ResponseEntity.ok(epicService.updateEpic(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEpic(@PathVariable UUID id) {
        epicService.deleteEpic(id);
        return ResponseEntity.noContent().build();
    }
}
