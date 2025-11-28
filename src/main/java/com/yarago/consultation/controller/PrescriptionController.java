package com.yarago.consultation.controller;

import com.yarago.common.dto.ApiResponse;
import com.yarago.consultation.dto.PrescriptionDTO;
import com.yarago.consultation.dto.PrescriptionMedicationDTO;
import com.yarago.consultation.service.PrescriptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/prescriptions")
@RequiredArgsConstructor
@Tag(name = "Prescription", description = "Prescription management APIs")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    @PostMapping
    @Operation(summary = "Create new prescription")
    public ResponseEntity<ApiResponse<PrescriptionDTO>> createPrescription(
            @Valid @RequestBody PrescriptionDTO dto) {
        PrescriptionDTO created = prescriptionService.createPrescription(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success("Prescription created successfully", created));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get prescription by ID")
    public ResponseEntity<ApiResponse<PrescriptionDTO>> getPrescriptionById(@PathVariable Long id) {
        PrescriptionDTO prescription = prescriptionService.getPrescriptionById(id);
        return ResponseEntity.ok(ApiResponse.success("Prescription retrieved successfully", prescription));
    }

    @GetMapping("/consultation/{consultationId}")
    @Operation(summary = "Get prescription by consultation ID")
    public ResponseEntity<ApiResponse<PrescriptionDTO>> getPrescriptionByConsultationId(
            @PathVariable Long consultationId) {
        PrescriptionDTO prescription = prescriptionService.getPrescriptionByConsultationId(consultationId);
        return ResponseEntity.ok(ApiResponse.success("Prescription retrieved successfully", prescription));
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "Get all prescriptions for a patient")
    public ResponseEntity<ApiResponse<List<PrescriptionDTO>>> getPatientPrescriptions(
            @PathVariable Long patientId) {
        List<PrescriptionDTO> prescriptions = prescriptionService.getPatientPrescriptions(patientId);
        return ResponseEntity.ok(ApiResponse.success("Patient prescriptions retrieved successfully", prescriptions));
    }

    @PostMapping("/{id}/medications")
    @Operation(summary = "Add medication to prescription")
    public ResponseEntity<ApiResponse<PrescriptionDTO>> addMedication(
            @PathVariable Long id,
            @Valid @RequestBody PrescriptionMedicationDTO medicationDTO) {
        PrescriptionDTO updated = prescriptionService.addMedication(id, medicationDTO);
        return ResponseEntity.ok(ApiResponse.success("Medication added successfully", updated));
    }

    @GetMapping("/{id}/print")
    @Operation(summary = "Get prescription in print-ready format")
    public ResponseEntity<ApiResponse<PrescriptionDTO>> getPrintReadyPrescription(@PathVariable Long id) {
        PrescriptionDTO prescription = prescriptionService.getPrintReadyPrescription(id);
        return ResponseEntity.ok(ApiResponse.success("Print-ready prescription retrieved successfully", prescription));
    }
}
