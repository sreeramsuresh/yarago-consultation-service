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
import java.util.ArrayList;
import java.util.List;

/**
 * Entity representing prescription (glasses/medications)
 * Glasses prescription data is encrypted
 */
@Entity
@Table(name = "prescriptions", indexes = {
    @Index(name = "idx_prescription_number", columnList = "prescriptionNumber"),
    @Index(name = "idx_prescription_consultation", columnList = "consultationId"),
    @Index(name = "idx_prescription_patient", columnList = "patientUhid"),
    @Index(name = "idx_prescription_doctor", columnList = "doctorId"),
    @Index(name = "idx_prescription_status", columnList = "status"),
    @Index(name = "idx_valid_until", columnList = "validUntil")
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 50)
    private String prescriptionNumber; // PRE-YYYYMMDD-XXXX

    @Column(nullable = false)
    private Long consultationId;

    @Column(nullable = false)
    private Long patientId;

    @Column(nullable = false, length = 50)
    private String patientUhid;

    @Column(nullable = false)
    private Long doctorId;

    @Column(nullable = false, length = 100)
    private String doctorName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private PrescriptionType prescriptionType;

    // Glasses Prescription - All Encrypted
    @Column(columnDefinition = "TEXT")
    private String rightEyeSphere; // Encrypted

    @Column(columnDefinition = "TEXT")
    private String rightEyeCylinder; // Encrypted

    @Column(columnDefinition = "TEXT")
    private String rightEyeAxis; // Encrypted

    @Column(columnDefinition = "TEXT")
    private String rightEyeAdd; // Encrypted: For progressive/bifocal

    @Column(columnDefinition = "TEXT")
    private String leftEyeSphere; // Encrypted

    @Column(columnDefinition = "TEXT")
    private String leftEyeCylinder; // Encrypted

    @Column(columnDefinition = "TEXT")
    private String leftEyeAxis; // Encrypted

    @Column(columnDefinition = "TEXT")
    private String leftEyeAdd; // Encrypted

    @Column(columnDefinition = "TEXT")
    private String pupillaryDistance; // Encrypted: PD in mm

    @Column(length = 100)
    private String lensType; // SINGLE_VISION, BIFOCAL, PROGRESSIVE, READING

    @Column(length = 200)
    private String coatingType; // ANTI_GLARE, BLUE_CUT, PHOTOCHROMIC, etc.

    @Column(columnDefinition = "TEXT")
    private String frameAdvice; // Encrypted: Frame recommendations

    // Medication List (One-to-Many relationship)
    @OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<PrescriptionMedication> medications = new ArrayList<>();

    // Validity
    private LocalDate validUntil; // Prescription validity

    @Column(columnDefinition = "TEXT")
    private String notes; // Encrypted: Additional notes

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private PrescriptionStatus status;

    private LocalDateTime prescribedAt;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public enum PrescriptionType {
        MEDICATION,
        GLASSES,
        CONTACT_LENS,
        BOTH // Both medication and glasses
    }

    public enum PrescriptionStatus {
        ACTIVE,
        DISPENSED,
        EXPIRED,
        CANCELLED
    }

    // Helper methods
    public void addMedication(PrescriptionMedication medication) {
        medications.add(medication);
        medication.setPrescription(this);
    }

    public void removeMedication(PrescriptionMedication medication) {
        medications.remove(medication);
        medication.setPrescription(null);
    }
}
