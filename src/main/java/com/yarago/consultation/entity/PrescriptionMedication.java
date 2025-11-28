package com.yarago.consultation.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

/**
 * Entity representing individual medication in a prescription
 * Medication instructions are encrypted
 */
@Entity
@Table(name = "prescription_medications", indexes = {
    @Index(name = "idx_medication_prescription", columnList = "prescription_id"),
    @Index(name = "idx_medicine_name", columnList = "medicineName")
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionMedication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prescription_id", nullable = false)
    private Prescription prescription;

    @Column(nullable = false, length = 200)
    private String medicineName;

    @Column(length = 200)
    private String genericName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private DosageForm dosageForm;

    @Column(length = 100)
    private String strength; // e.g., "5mg", "0.5%"

    @Column(columnDefinition = "TEXT")
    private String dosage; // Encrypted: e.g., "1 drop"

    @Column(columnDefinition = "TEXT")
    private String frequency; // Encrypted: e.g., "TDS", "BD", "QID"

    @Column(length = 50)
    private String duration; // e.g., "7 days", "2 weeks"

    private Integer quantity; // Total quantity to dispense

    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private Route route;

    @Column(columnDefinition = "TEXT")
    private String instructions; // Encrypted: Special instructions

    private Boolean beforeFood; // true = before food, false = after food

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public enum DosageForm {
        TABLET,
        CAPSULE,
        DROP,
        OINTMENT,
        INJECTION,
        SYRUP,
        CREAM,
        GEL,
        SPRAY
    }

    public enum Route {
        ORAL,
        TOPICAL,
        OPHTHALMIC,
        INJECTION,
        SUBLINGUAL,
        INTRAVENOUS
    }
}
