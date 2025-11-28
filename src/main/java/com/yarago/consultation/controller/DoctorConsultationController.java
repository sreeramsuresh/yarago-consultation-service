package com.yarago.consultation.controller;

import com.yarago.common.dto.ApiResponse;
import com.yarago.consultation.dto.DoctorConsultationDTO;
import com.yarago.consultation.service.DoctorConsultationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/consultations")
@RequiredArgsConstructor
@Tag(name = "Doctor Consultation", description = "Doctor consultation management APIs")
public class DoctorConsultationController {

    private final DoctorConsultationService consultationService;

    @PostMapping
    @Operation(summary = "Create new doctor consultation")
    public ResponseEntity<ApiResponse<DoctorConsultationDTO>> createConsultation(
            @Valid @RequestBody DoctorConsultationDTO dto) {
        DoctorConsultationDTO created = consultationService.createConsultation(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success("Consultation created successfully", created));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get doctor consultation by ID")
    public ResponseEntity<ApiResponse<DoctorConsultationDTO>> getConsultationById(@PathVariable Long id) {
        DoctorConsultationDTO consultation = consultationService.getConsultationById(id);
        return ResponseEntity.ok(ApiResponse.success("Consultation retrieved successfully", consultation));
    }

    @GetMapping("/appointment/{appointmentId}")
    @Operation(summary = "Get doctor consultation by appointment ID")
    public ResponseEntity<ApiResponse<DoctorConsultationDTO>> getConsultationByAppointmentId(
            @PathVariable Long appointmentId) {
        DoctorConsultationDTO consultation = consultationService.getConsultationByAppointmentId(appointmentId);
        return ResponseEntity.ok(ApiResponse.success("Consultation retrieved successfully", consultation));
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "Get all consultations for a patient")
    public ResponseEntity<ApiResponse<List<DoctorConsultationDTO>>> getPatientConsultations(
            @PathVariable Long patientId) {
        List<DoctorConsultationDTO> consultations = consultationService.getPatientConsultations(patientId);
        return ResponseEntity.ok(ApiResponse.success("Consultations retrieved successfully", consultations));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update doctor consultation")
    public ResponseEntity<ApiResponse<DoctorConsultationDTO>> updateConsultation(
            @PathVariable Long id,
            @Valid @RequestBody DoctorConsultationDTO dto) {
        DoctorConsultationDTO updated = consultationService.updateConsultation(id, dto);
        return ResponseEntity.ok(ApiResponse.success("Consultation updated successfully", updated));
    }

    @PatchMapping("/{id}/complete")
    @Operation(summary = "Mark consultation as complete")
    public ResponseEntity<ApiResponse<DoctorConsultationDTO>> completeConsultation(@PathVariable Long id) {
        DoctorConsultationDTO completed = consultationService.completeConsultation(id);
        return ResponseEntity.ok(ApiResponse.success("Consultation completed successfully", completed));
    }
}
