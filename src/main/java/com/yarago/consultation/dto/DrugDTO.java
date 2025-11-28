package com.yarago.consultation.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for Drug/Medication master data
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DrugDTO {

    private Long id;

    @NotBlank(message = "Drug code is required")
    @Size(max = 50, message = "Drug code must not exceed 50 characters")
    private String drugCode;

    @NotBlank(message = "Drug name is required")
    @Size(max = 200, message = "Drug name must not exceed 200 characters")
    private String drugName;

    @NotBlank(message = "Generic name is required")
    @Size(max = 200, message = "Generic name must not exceed 200 characters")
    private String genericName;

    @Size(max = 200, message = "Brand name must not exceed 200 characters")
    private String brandName;

    @Size(max = 200, message = "Manufacturer must not exceed 200 characters")
    private String manufacturer;

    // Classification
    @NotBlank(message = "Category is required")
    @Size(max = 50, message = "Category must not exceed 50 characters")
    private String category;

    @NotBlank(message = "Drug type is required")
    @Size(max = 50, message = "Drug type must not exceed 50 characters")
    private String drugType;

    // Dosage Information
    @NotBlank(message = "Strength is required")
    @Size(max = 100, message = "Strength must not exceed 100 characters")
    private String strength;

    @NotBlank(message = "Unit is required")
    @Size(max = 20, message = "Unit must not exceed 20 characters")
    private String unit;

    @Size(max = 200, message = "Packaging must not exceed 200 characters")
    private String packaging;

    @Size(max = 50, message = "Administration must not exceed 50 characters")
    private String administration;

    // Common Usage Templates
    private List<String> commonDosages;
    private List<String> commonFrequencies;
    private List<String> commonDurations;
    private String defaultInstructions;

    // Clinical Information
    private List<String> precautions;
    private List<String> sideEffects;
    private List<String> contraindications;

    // Pricing
    @DecimalMin(value = "0.0", inclusive = true, message = "Price must be non-negative")
    private BigDecimal pricePerUnit;

    // Regulatory
    @NotNull(message = "Requires prescription flag is required")
    private Boolean requiresPrescription;

    @NotNull(message = "Is controlled flag is required")
    private Boolean isControlled;

    // Status
    @NotNull(message = "Active status is required")
    private Boolean isActive;

    @Min(value = 0, message = "Sort order must be non-negative")
    private Integer sortOrder;

    // Audit
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime updatedAt;
}
