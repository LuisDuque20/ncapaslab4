package com.bsaa.bow.capaslab4.mappers;


import com.bsaa.bow.capaslab4.dto.request.CreateSpecimenRequest;
import com.bsaa.bow.capaslab4.dto.request.UpdateSpecimenRequest;
import com.bsaa.bow.capaslab4.dto.response.PageableResponse;
import com.bsaa.bow.capaslab4.dto.response.SpecimenResponse;
import com.bsaa.bow.capaslab4.entities.Specimen;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class SpecimenMapper {

    // ── Entity creation ────────────────────────────────────────────────────────

    public Specimen toEntityCreate(CreateSpecimenRequest request) {
        return Specimen.builder()
                .name(request.getName())
                .region(request.getRegion())
                .dangerLevel(request.getDangerLevel())
                .isFriendly(request.getIsFriendly())
                .build();
    }

    public Specimen toEntityUpdate(UpdateSpecimenRequest request, UUID id) {
        return Specimen.builder()
                .id(id)
                .name(request.getName())
                .region(request.getRegion())
                .dangerLevel(request.getDangerLevel())
                .isFriendly(request.getIsFriendly())
                .build();
    }

    // ── Single DTO ─────────────────────────────────────────────────────────────

    public SpecimenResponse toDto(Specimen specimen) {
        return SpecimenResponse.builder()
                .id(specimen.getId())
                .name(specimen.getName())
                .region(specimen.getRegion())
                .dangerLevel(specimen.getDangerLevel())
                .isFriendly(specimen.getIsFriendly())
                .build();
    }

    // ── Page → PageableResponse ────────────────────────────────────────────────

    public PageableResponse<SpecimenResponse> toPageableResponse(Page<Specimen> page) {
        List<SpecimenResponse> content = page
                .map(this::toDto)
                .getContent();

        return PageableResponse.<SpecimenResponse>builder()
                .content(content)
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }
}
