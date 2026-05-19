package com.bsaa.bow.capaslab4.services.impl;

import com.bsaa.bow.capaslab4.dto.request.CreateSpecimenRequest;
import com.bsaa.bow.capaslab4.dto.request.UpdateSpecimenRequest;
import com.bsaa.bow.capaslab4.dto.response.PageableResponse;
import com.bsaa.bow.capaslab4.dto.response.SpecimenResponse;
import com.bsaa.bow.capaslab4.entities.Specimen;
import com.bsaa.bow.capaslab4.exceptions.ResourceNotFoundException;
import com.bsaa.bow.capaslab4.mappers.SpecimenMapper;
import com.bsaa.bow.capaslab4.repositories.SpecimenRepository;
import com.bsaa.bow.capaslab4.services.SpecimenService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SpecimenServiceImpl implements SpecimenService {

    private final SpecimenRepository specimenRepository;
    private final SpecimenMapper specimenMapper;

    // ── CREATE ─────────────────────────────────────────────────────────────────

    @Override
    @Transactional
    public SpecimenResponse createSpecimen(CreateSpecimenRequest request) {
        Specimen saved = specimenRepository.save(specimenMapper.toEntityCreate(request));
        return specimenMapper.toDto(saved);
    }

    // ── READ ALL (paginated) ───────────────────────────────────────────────────

    @Override
    public PageableResponse<SpecimenResponse> getAllSpecimens(
            int page, int size, String sortBy, String sortOrder) {

        Sort.Direction direction = sortOrder.equalsIgnoreCase("desc")
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

        Page<Specimen> specimenPage = specimenRepository.findAll(pageable);

        if (specimenPage.isEmpty()) {
            throw new ResourceNotFoundException("No specimens are registered in Hyrule");
        }

        return specimenMapper.toPageableResponse(specimenPage);
    }

    // ── READ ONE ───────────────────────────────────────────────────────────────

    @Override
    public SpecimenResponse getSpecimenById(UUID id) {
        Specimen specimen = specimenRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Specimen not found in Sheikah Slate records — ID: " + id));
        return specimenMapper.toDto(specimen);
    }

    // ── UPDATE ─────────────────────────────────────────────────────────────────

    @Override
    @Transactional
    public SpecimenResponse updateSpecimen(UUID id, UpdateSpecimenRequest request) {
        this.getSpecimenById(id);
        Specimen updated = specimenRepository.save(specimenMapper.toEntityUpdate(request, id));
        return specimenMapper.toDto(updated);
    }

    // ── DELETE ─────────────────────────────────────────────────────────────────

    @Override
    @Transactional
    public SpecimenResponse deleteSpecimen(UUID id) {
        SpecimenResponse existing = this.getSpecimenById(id);
        specimenRepository.deleteById(id);
        return existing;
    }
}
