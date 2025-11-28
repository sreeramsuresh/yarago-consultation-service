package com.yarago.consultation.dto;

import com.yarago.consultation.entity.OptometryExamination;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OptometryExaminationDTO {

    private Long id;
    private String examinationNumber;

    @NotNull(message = "Appointment ID is required")
    private Long appointmentId;

    @NotNull(message = "Patient ID is required")
    private Long patientId;

    @NotNull(message = "Patient UHID is required")
    private String patientUhid;

    @NotNull(message = "Optometrist ID is required")
    private Long optometristId;

    @NotNull(message = "Optometrist name is required")
    private String optometristName;

    // Vision Tests (will be encrypted)
    private String rightEyeDistanceVision;
    private String leftEyeDistanceVision;
    private String rightEyeNearVision;
    private String leftEyeNearVision;
    private String rightEyeWithGlasses;
    private String leftEyeWithGlasses;

    // Refraction Data (will be encrypted)
    private String rightEyeSphere;
    private String rightEyeCylinder;
    private String rightEyeAxis;
    private String leftEyeSphere;
    private String leftEyeCylinder;
    private String leftEyeAxis;
    private String rightEyeAdd;
    private String leftEyeAdd;
    private String pupillaryDistance;

    // IOP (will be encrypted)
    private String rightEyeIOP;
    private String leftEyeIOP;
    private String iopMethod;

    // Dilation
    private Boolean dilationRequired;
    private LocalDateTime dilationDoneAt;
    private String dilationDropUsed;

    // Device Readings (JSON)
    private String autoRefractometerReadings;
    private String keratometryReadings;

    // Notes (will be encrypted)
    private String notes;

    private OptometryExamination.ExaminationStatus status;
    private LocalDateTime examinedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
