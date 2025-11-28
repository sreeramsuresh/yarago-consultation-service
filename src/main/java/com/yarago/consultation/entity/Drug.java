package com.yarago.consultation.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Entity representing Drug/Medication master data for ophthalmology
 */
@Entity
@Table(name = "drugs", indexes = {
    @Index(name = "idx_drug_code", columnList = "drugCode"),
    @Index(name = "idx_drug_name", columnList = "drugName"),
    @Index(name = "idx_generic_name", columnList = "genericName"),
    @Index(name = "idx_category", columnList = "category"),
    @Index(name = "idx_drug_type", columnList = "drugType"),
    @Index(name = "idx_is_active", columnList = "isActive")
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Drug {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String drugCode;

    @Column(nullable = false, length = 200)
    private String drugName;

    @Column(nullable = false, length = 200)
    private String genericName;

    @Column(length = 200)
    private String brandName;

    @Column(length = 200)
    private String manufacturer;

    // Classification
    @Column(nullable = false, length = 50)
    private String category; // ANTIBIOTIC, ANTI_INFLAMMATORY, LUBRICANT, ANTIGLAUCOMA, etc.

    @Column(nullable = false, length = 50)
    private String drugType; // EYE_DROPS, TABLET, CAPSULE, OINTMENT, INJECTION

    // Dosage Information
    @Column(nullable = false, length = 100)
    private String strength;

    @Column(nullable = false, length = 20)
    private String unit; // mg, ml, %, IU

    @Column(length = 200)
    private String packaging;

    @Column(length = 50)
    private String administration; // ORAL, TOPICAL, OPHTHALMIC, INTRAVENOUS, INTRAMUSCULAR

    // Common Usage Templates (stored as JSON)
    @Column(columnDefinition = "TEXT")
    private String commonDosages; // JSON array

    @Column(columnDefinition = "TEXT")
    private String commonFrequencies; // JSON array

    @Column(columnDefinition = "TEXT")
    private String commonDurations; // JSON array

    @Column(columnDefinition = "TEXT")
    private String defaultInstructions;

    // Clinical Information (stored as JSON)
    @Column(columnDefinition = "TEXT")
    private String precautions; // JSON array

    @Column(columnDefinition = "TEXT")
    private String sideEffects; // JSON array

    @Column(columnDefinition = "TEXT")
    private String contraindications; // JSON array

    // Pricing
    @Column(precision = 10, scale = 2)
    private BigDecimal pricePerUnit;

    // Regulatory
    @Column(nullable = false)
    private Boolean requiresPrescription = true;

    @Column(nullable = false)
    private Boolean isControlled = false;

    // Status
    @Column(nullable = false)
    private Boolean isActive = true;

    @Column(nullable = false)
    private Integer sortOrder = 0;

    // Audit
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    /**
     * Helper method to parse JSON array string to List
     */
    public List<String> parseJsonArray(String jsonArray) {
        if (jsonArray == null || jsonArray.trim().isEmpty()) {
            return List.of();
        }
        try {
            // Simple JSON array parsing - remove brackets and split by comma
            String cleaned = jsonArray.trim().replaceAll("^\\[|\\]$", "");
            if (cleaned.isEmpty()) {
                return List.of();
            }
            return List.of(cleaned.split(",\\s*"));
        } catch (Exception e) {
            return List.of();
        }
    }

    public List<String> getCommonDosagesList() {
        return parseJsonArray(commonDosages);
    }

    public List<String> getCommonFrequenciesList() {
        return parseJsonArray(commonFrequencies);
    }

    public List<String> getCommonDurationsList() {
        return parseJsonArray(commonDurations);
    }

    public List<String> getPrecautionsList() {
        return parseJsonArray(precautions);
    }

    public List<String> getSideEffectsList() {
        return parseJsonArray(sideEffects);
    }

    public List<String> getContraindicationsList() {
        return parseJsonArray(contraindications);
    }
}
