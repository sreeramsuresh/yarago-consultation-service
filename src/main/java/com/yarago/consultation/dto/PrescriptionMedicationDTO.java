package com.yarago.consultation.dto;

import com.yarago.consultation.entity.PrescriptionMedication;
import jakarta.validation.constraints.NotBlank;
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
public class PrescriptionMedicationDTO {

    private Long id;

    @NotBlank(message = "Medicine name is required")
    private String medicineName;

    private String genericName;

    @NotNull(message = "Dosage form is required")
    private PrescriptionMedication.DosageForm dosageForm;

    private String strength;
    private String dosage;
    private String frequency;
    private String duration;
    private Integer quantity;

    @NotNull(message = "Route is required")
    private PrescriptionMedication.Route route;

    private String instructions;
    private Boolean beforeFood;
    private LocalDateTime createdAt;
}
