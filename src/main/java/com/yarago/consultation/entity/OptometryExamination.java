package com.yarago.consultation.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * Entity representing optometry examination
 * All vision and refraction data is encrypted for HIPAA compliance
 */
@Entity
@Table(name = "optometry_examinations", indexes = {
    @Index(name = "idx_examination_number", columnList = "examinationNumber"),
    @Index(name = "idx_appointment_id", columnList = "appointmentId"),
    @Index(name = "idx_patient_uhid", columnList = "patientUhid"),
    @Index(name = "idx_optometrist_id", columnList = "optometristId"),
    @Index(name = "idx_status", columnList = "status"),
    @Index(name = "idx_examined_at", columnList = "examinedAt")
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OptometryExamination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 50)
    private String examinationNumber; // OPT-YYYYMMDD-XXXX

    @Column(nullable = false)
    private Long appointmentId;

    @Column(nullable = false)
    private Long patientId;

    @Column(nullable = false, length = 50)
    private String patientUhid;

    @Column(nullable = false)
    private Long optometristId;

    @Column(nullable = false, length = 100)
    private String optometristName;

    // Vision Tests - Encrypted
    @Column(columnDefinition = "TEXT")
    private String rightEyeDistanceVision; // Encrypted: e.g., "6/6", "6/9"

    @Column(columnDefinition = "TEXT")
    private String leftEyeDistanceVision; // Encrypted

    @Column(columnDefinition = "TEXT")
    private String rightEyeNearVision; // Encrypted: e.g., "N6", "N8"

    @Column(columnDefinition = "TEXT")
    private String leftEyeNearVision; // Encrypted

    @Column(columnDefinition = "TEXT")
    private String rightEyeWithGlasses; // Encrypted: Vision with existing glasses

    @Column(columnDefinition = "TEXT")
    private String leftEyeWithGlasses; // Encrypted

    // Refraction Data - Encrypted
    @Column(columnDefinition = "TEXT")
    private String rightEyeSphere; // Encrypted: e.g., "-2.50"

    @Column(columnDefinition = "TEXT")
    private String rightEyeCylinder; // Encrypted: e.g., "-0.75"

    @Column(columnDefinition = "TEXT")
    private String rightEyeAxis; // Encrypted: e.g., "180"

    @Column(columnDefinition = "TEXT")
    private String leftEyeSphere; // Encrypted

    @Column(columnDefinition = "TEXT")
    private String leftEyeCylinder; // Encrypted

    @Column(columnDefinition = "TEXT")
    private String leftEyeAxis; // Encrypted

    @Column(columnDefinition = "TEXT")
    private String rightEyeAdd; // Encrypted: Addition for reading (presbyopia)

    @Column(columnDefinition = "TEXT")
    private String leftEyeAdd; // Encrypted

    @Column(columnDefinition = "TEXT")
    private String pupillaryDistance; // Encrypted: PD in mm

    // Intraocular Pressure (IOP) - Encrypted
    @Column(name = "right_eye_iop", columnDefinition = "TEXT")
    private String rightEyeIOP; // Encrypted: IOP reading in mmHg

    @Column(name = "left_eye_iop", columnDefinition = "TEXT")
    private String leftEyeIOP; // Encrypted

    @Column(length = 50)
    private String iopMethod; // NCT, GAT, ICARE (not encrypted - method type)

    // Dilation Information
    private Boolean dilationRequired;

    private LocalDateTime dilationDoneAt;

    @Column(length = 100)
    private String dilationDropUsed; // e.g., "Tropicamide 1%"

    // Device Readings - Stored as JSON (not encrypted - device data)
    @Column(columnDefinition = "TEXT")
    private String autoRefractometerReadings; // JSON format

    @Column(columnDefinition = "TEXT")
    private String keratometryReadings; // JSON format

    // Notes - Encrypted
    @Column(columnDefinition = "TEXT")
    private String notes; // Encrypted: Additional observations

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ExaminationStatus status;

    private LocalDateTime examinedAt;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public enum ExaminationStatus {
        PENDING,
        IN_PROGRESS,
        COMPLETED,
        REFERRED_TO_DOCTOR
    }
}
