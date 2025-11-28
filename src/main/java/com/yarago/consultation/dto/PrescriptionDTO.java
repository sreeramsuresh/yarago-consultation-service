package com.yarago.consultation.dto;

import com.yarago.consultation.entity.Prescription;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionDTO {

    private Long id;
    private String prescriptionNumber;

    @NotNull(message = "Consultation ID is required")
    private Long consultationId;

    @NotNull(message = "Patient ID is required")
    private Long patientId;

    @NotNull(message = "Patient UHID is required")
    private String patientUhid;

    @NotNull(message = "Doctor ID is required")
    private Long doctorId;

    @NotNull(message = "Doctor name is required")
    private String doctorName;

    @NotNull(message = "Prescription type is required")
    private Prescription.PrescriptionType prescriptionType;

    // Glasses Prescription (will be encrypted)
    private String rightEyeSphere;
    private String rightEyeCylinder;
    private String rightEyeAxis;
    private String rightEyeAdd;
    private String leftEyeSphere;
    private String leftEyeCylinder;
    private String leftEyeAxis;
    private String leftEyeAdd;
    private String pupillaryDistance;
    private String lensType;
    private String coatingType;
    private String frameAdvice;

    // Medications
    @Builder.Default
    private List<PrescriptionMedicationDTO> medications = new ArrayList<>();

    private LocalDate validUntil;
    private String notes;
    private Prescription.PrescriptionStatus status;
    private LocalDateTime prescribedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
