package com.yarago.consultation.repository;

import com.yarago.consultation.entity.PrescriptionMedication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrescriptionMedicationRepository extends JpaRepository<PrescriptionMedication, Long> {

    List<PrescriptionMedication> findByPrescriptionId(Long prescriptionId);

    @Query("SELECT pm FROM PrescriptionMedication pm WHERE " +
           "pm.prescription.id = :prescriptionId " +
           "ORDER BY pm.createdAt ASC")
    List<PrescriptionMedication> findByPrescriptionIdOrderByCreatedAt(Long prescriptionId);
}
