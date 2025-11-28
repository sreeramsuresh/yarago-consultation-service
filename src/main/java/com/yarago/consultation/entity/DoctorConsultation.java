package com.yarago.consultation.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entity representing doctor consultation
 * All clinical findings and patient history is encrypted
 */
@Entity
@Table(name = "doctor_consultations", indexes = {
    @Index(name = "idx_consultation_number", columnList = "consultationNumber"),
    @Index(name = "idx_consultation_appointment", columnList = "appointmentId"),
    @Index(name = "idx_consultation_patient", columnList = "patientUhid"),
    @Index(name = "idx_doctor_id", columnList = "doctorId"),
    @Index(name = "idx_consultation_status", columnList = "status"),
    @Index(name = "idx_consulted_at", columnList = "consultedAt")
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorConsultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 50)
    private String consultationNumber; // CON-YYYYMMDD-XXXX

    @Column(nullable = false)
    private Long appointmentId;

    @Column(nullable = false)
    private Long patientId;

    @Column(nullable = false, length = 50)
    private String patientUhid;

    @Column(nullable = false)
    private Long doctorId;

    @Column(nullable = false, length = 100)
    private String doctorName;

    // Link to optometry examination if exists
    private Long optometryExaminationId;

    // Chief Complaints and History - All Encrypted
    @Column(columnDefinition = "TEXT")
    private String chiefComplaint; // Encrypted: Main complaint

    @Column(columnDefinition = "TEXT")
    private String historyOfPresentIllness; // Encrypted: HPI

    @Column(columnDefinition = "TEXT")
    private String pastOcularHistory; // Encrypted: Previous eye conditions

    @Column(columnDefinition = "TEXT")
    private String medicalHistory; // Encrypted: Diabetes, hypertension, etc.

    @Column(columnDefinition = "TEXT")
    private String familyHistory; // Encrypted: Family history of eye diseases

    @Column(columnDefinition = "TEXT")
    private String allergies; // Encrypted: Drug allergies

    // Examination Findings - All Encrypted
    @Column(columnDefinition = "TEXT")
    private String rightEyeAnteriorSegment; // Encrypted: Slit lamp findings

    @Column(columnDefinition = "TEXT")
    private String leftEyeAnteriorSegment; // Encrypted

    @Column(columnDefinition = "TEXT")
    private String rightEyePosteriorSegment; // Encrypted: Dilated fundus exam

    @Column(columnDefinition = "TEXT")
    private String leftEyePosteriorSegment; // Encrypted

    @Column(columnDefinition = "TEXT")
    private String rightEyeFundus; // Encrypted: Fundus findings

    @Column(columnDefinition = "TEXT")
    private String leftEyeFundus; // Encrypted

    // Additional Clinical Findings - Encrypted
    @Column(columnDefinition = "TEXT")
    private String additionalFindings; // Encrypted: Other clinical observations

    // Diagnosis - Encrypted (can include ICD codes)
    @Column(columnDefinition = "TEXT")
    private String diagnosis; // Encrypted: Primary diagnosis with ICD codes

    @Column(columnDefinition = "TEXT")
    private String differentialDiagnosis; // Encrypted: Differential diagnosis

    // Treatment Plan - Encrypted
    @Column(columnDefinition = "TEXT")
    private String treatmentPlan; // Encrypted: Treatment recommendations

    @Column(columnDefinition = "TEXT")
    private String followUpAdvice; // Encrypted: Follow-up instructions

    private LocalDate followUpDate;

    // Investigation/Tests Advised - Encrypted
    @Column(columnDefinition = "TEXT")
    private String investigationsAdvised; // Encrypted: Tests recommended

    // Referral Information
    @Column(length = 100)
    private String referredTo; // If referred to specialist

    @Column(columnDefinition = "TEXT")
    private String referralReason; // Encrypted: Reason for referral

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ConsultationStatus status;

    private LocalDateTime consultedAt;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public enum ConsultationStatus {
        IN_PROGRESS,
        COMPLETED,
        REFERRED
    }
}
