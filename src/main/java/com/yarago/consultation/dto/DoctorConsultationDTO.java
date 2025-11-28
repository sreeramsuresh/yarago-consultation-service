package com.yarago.consultation.dto;

import com.yarago.consultation.entity.DoctorConsultation;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorConsultationDTO {

    private Long id;
    private String consultationNumber;

    @NotNull(message = "Appointment ID is required")
    private Long appointmentId;

    @NotNull(message = "Patient ID is required")
    private Long patientId;

    @NotNull(message = "Patient UHID is required")
    private String patientUhid;

    @NotNull(message = "Doctor ID is required")
    private Long doctorId;

    @NotNull(message = "Doctor name is required")
    private String doctorName;

    private Long optometryExaminationId;

    // Chief Complaints and History (will be encrypted)
    private String chiefComplaint;
    private String historyOfPresentIllness;
    private String pastOcularHistory;
    private String medicalHistory;
    private String familyHistory;
    private String allergies;

    // Examination Findings (will be encrypted)
    private String rightEyeAnteriorSegment;
    private String leftEyeAnteriorSegment;
    private String rightEyePosteriorSegment;
    private String leftEyePosteriorSegment;
    private String rightEyeFundus;
    private String leftEyeFundus;
    private String additionalFindings;

    // Diagnosis (will be encrypted)
    private String diagnosis;
    private String differentialDiagnosis;

    // Treatment Plan (will be encrypted)
    private String treatmentPlan;
    private String followUpAdvice;
    private LocalDate followUpDate;
    private String investigationsAdvised;

    // Referral
    private String referredTo;
    private String referralReason;

    private DoctorConsultation.ConsultationStatus status;
    private LocalDateTime consultedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
