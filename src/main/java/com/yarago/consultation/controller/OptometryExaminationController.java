package com.yarago.consultation.controller;

import com.yarago.common.dto.ApiResponse;
import com.yarago.consultation.dto.OptometryExaminationDTO;
import com.yarago.consultation.service.OptometryExaminationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/optometry")
@RequiredArgsConstructor
@Tag(name = "Optometry Examination", description = "Optometry examination management APIs")
public class OptometryExaminationController {

    private final OptometryExaminationService examinationService;

    @PostMapping
    @Operation(summary = "Create new optometry examination")
    public ResponseEntity<ApiResponse<OptometryExaminationDTO>> createExamination(
            @Valid @RequestBody OptometryExaminationDTO dto) {
        OptometryExaminationDTO created = examinationService.createExamination(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success("Examination created successfully", created));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get optometry examination by ID")
    public ResponseEntity<ApiResponse<OptometryExaminationDTO>> getExaminationById(@PathVariable Long id) {
        OptometryExaminationDTO examination = examinationService.getExaminationById(id);
        return ResponseEntity.ok(ApiResponse.success("Examination retrieved successfully", examination));
    }

    @GetMapping("/appointment/{appointmentId}")
    @Operation(summary = "Get optometry examination by appointment ID")
    public ResponseEntity<ApiResponse<OptometryExaminationDTO>> getExaminationByAppointmentId(
            @PathVariable Long appointmentId) {
        OptometryExaminationDTO examination = examinationService.getExaminationByAppointmentId(appointmentId);
        return ResponseEntity.ok(ApiResponse.success("Examination retrieved successfully", examination));
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "Get all examinations for a patient")
    public ResponseEntity<ApiResponse<List<OptometryExaminationDTO>>> getPatientExaminations(
            @PathVariable Long patientId) {
        List<OptometryExaminationDTO> examinations = examinationService.getPatientExaminations(patientId);
        return ResponseEntity.ok(ApiResponse.success("Examinations retrieved successfully", examinations));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update optometry examination")
    public ResponseEntity<ApiResponse<OptometryExaminationDTO>> updateExamination(
            @PathVariable Long id,
            @Valid @RequestBody OptometryExaminationDTO dto) {
        OptometryExaminationDTO updated = examinationService.updateExamination(id, dto);
        return ResponseEntity.ok(ApiResponse.success("Examination updated successfully", updated));
    }

    @PatchMapping("/{id}/complete")
    @Operation(summary = "Mark examination as complete")
    public ResponseEntity<ApiResponse<OptometryExaminationDTO>> completeExamination(@PathVariable Long id) {
        OptometryExaminationDTO completed = examinationService.completeExamination(id);
        return ResponseEntity.ok(ApiResponse.success("Examination completed successfully", completed));
    }

    @PatchMapping("/{id}/refer")
    @Operation(summary = "Refer examination to doctor")
    public ResponseEntity<ApiResponse<OptometryExaminationDTO>> referToDoctor(@PathVariable Long id) {
        OptometryExaminationDTO referred = examinationService.referToDoctor(id);
        return ResponseEntity.ok(ApiResponse.success("Referred to doctor successfully", referred));
    }
}
