package com.bsaa.bow.capaslab4.controllers;


import com.bsaa.bow.capaslab4.dto.request.CreateSpecimenRequest;
import com.bsaa.bow.capaslab4.dto.request.UpdateSpecimenRequest;
import com.bsaa.bow.capaslab4.dto.response.GeneralResponse;
import com.bsaa.bow.capaslab4.dto.response.PageableResponse;
import com.bsaa.bow.capaslab4.dto.response.SpecimenResponse;
import com.bsaa.bow.capaslab4.services.SpecimenService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/specimens")
@RequiredArgsConstructor
public class SpecimenController {

    private final SpecimenService specimenService;

    // ──────────────────────────────────────────────────────────────────────────
    // POST /api/v1/specimens
    // ──────────────────────────────────────────────────────────────────────────

    @PostMapping
    public ResponseEntity<GeneralResponse<SpecimenResponse>> createSpecimen(
            @Valid @RequestBody CreateSpecimenRequest request,
            HttpServletRequest httpRequest) {

        SpecimenResponse data = specimenService.createSpecimen(request);
        return buildResponse("Specimen registered in the Sheikah Slate successfully.",
                HttpStatus.CREATED, data, httpRequest);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // GET /api/v1/specimens?page=0&size=10&sortBy=name&sortOrder=asc
    // ──────────────────────────────────────────────────────────────────────────

    @GetMapping
    public ResponseEntity<GeneralResponse<PageableResponse<SpecimenResponse>>> getAllSpecimens(
            @RequestParam(defaultValue = "0")  int    page,
            @RequestParam(defaultValue = "10") int    size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc")  String sortOrder,
            HttpServletRequest httpRequest) {

        PageableResponse<SpecimenResponse> data =
                specimenService.getAllSpecimens(page, size, sortBy, sortOrder);
        return buildResponse("Specimens retrieved successfully.", HttpStatus.OK, data, httpRequest);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // GET /api/v1/specimens/{id}
    // ──────────────────────────────────────────────────────────────────────────

    @GetMapping("/{id}")
    public ResponseEntity<GeneralResponse<SpecimenResponse>> getSpecimenById(
            @PathVariable UUID id,
            HttpServletRequest httpRequest) {

        SpecimenResponse data = specimenService.getSpecimenById(id);
        return buildResponse("Specimen retrieved from Sheikah Slate.", HttpStatus.OK, data, httpRequest);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // PUT /api/v1/specimens/{id}
    // ──────────────────────────────────────────────────────────────────────────

    @PutMapping("/{id}")
    public ResponseEntity<GeneralResponse<SpecimenResponse>> updateSpecimen(
            @PathVariable UUID id,
            @RequestBody UpdateSpecimenRequest request,
            HttpServletRequest httpRequest) {

        SpecimenResponse data = specimenService.updateSpecimen(id, request);
        return buildResponse("Specimen record updated in Sheikah Slate.", HttpStatus.OK, data, httpRequest);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // DELETE /api/v1/specimens/{id}
    // ──────────────────────────────────────────────────────────────────────────

    @DeleteMapping("/{id}")
    public ResponseEntity<GeneralResponse<SpecimenResponse>> deleteSpecimen(
            @PathVariable UUID id,
            HttpServletRequest httpRequest) {

        SpecimenResponse data = specimenService.deleteSpecimen(id);
        return buildResponse("Specimen removed from Sheikah Slate records.", HttpStatus.OK, data, httpRequest);
    }
    
    private <T> ResponseEntity<GeneralResponse<T>> buildResponse(
            String message,
            HttpStatus status,
            T data,
            HttpServletRequest request) {

        GeneralResponse<T> body = GeneralResponse.<T>builder()
                .message(message)
                .status(status.value())
                .httpStatus(status.name())
                .timestamp(LocalDateTime.now())
                .path(request.getRequestURI())
                .data(data)
                .build();

        return ResponseEntity.status(status).body(body);
    }
}