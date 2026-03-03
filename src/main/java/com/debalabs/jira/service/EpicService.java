package com.debalabs.jira.service;

import com.debalabs.jira.dto.EpicDTOs;
import com.debalabs.jira.entity.Epic;
import com.debalabs.jira.entity.Product;
import com.debalabs.jira.exception.ResourceNotFoundException;
import com.debalabs.jira.repository.EpicRepository;
import com.debalabs.jira.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class EpicService {

    private final EpicRepository epicRepository;
    private final ProductRepository productRepository;

    public EpicDTOs.EpicResponse createEpic(EpicDTOs.CreateEpicRequest request) {
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", request.productId()));

        Epic epic = Epic.builder()
                .product(product)
                .name(request.name())
                .status(Epic.Status.TODO)
                .build();

        Epic saved = epicRepository.save(epic);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<EpicDTOs.EpicResponse> getAllEpics() {
        return epicRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<EpicDTOs.EpicResponse> getEpicsByProduct(UUID productId) {
        return epicRepository.findByProductId(productId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public EpicDTOs.EpicResponse getEpicById(UUID id) {
        Epic epic = epicRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Epic", "id", id));
        return mapToResponse(epic);
    }

    public EpicDTOs.EpicResponse updateEpic(UUID id, EpicDTOs.UpdateEpicRequest request) {
        Epic epic = epicRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Epic", "id", id));

        epic.setName(request.name());
        if (request.status() != null) {
            epic.setStatus(Epic.Status.valueOf(request.status()));
        }

        Epic updated = epicRepository.save(epic);
        return mapToResponse(updated);
    }

    public void deleteEpic(UUID id) {
        if (!epicRepository.existsById(id)) {
            throw new ResourceNotFoundException("Epic", "id", id);
        }
        epicRepository.deleteById(id);
    }

    private EpicDTOs.EpicResponse mapToResponse(Epic epic) {
        return EpicDTOs.EpicResponse.builder()
                .id(epic.getId())
                .productId(epic.getProduct().getId())
                .productName(epic.getProduct().getName())
                .name(epic.getName())
                .status(epic.getStatus().name())
                .createdAt(epic.getCreatedAt())
                .updatedAt(epic.getUpdatedAt())
                .build();
    }
}
