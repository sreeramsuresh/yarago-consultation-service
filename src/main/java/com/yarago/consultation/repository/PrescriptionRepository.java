package com.yarago.consultation.repository;

import com.yarago.consultation.entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {

    Optional<Prescription> findByPrescriptionNumber(String prescriptionNumber);

    Optional<Prescription> findByConsultationId(Long consultationId);

    List<Prescription> findByPatientIdOrderByPrescribedAtDesc(Long patientId);

    List<Prescription> findByPatientUhidOrderByPrescribedAtDesc(String patientUhid);

    List<Prescription> findByDoctorIdAndPrescribedAtBetween(
        Long doctorId,
        LocalDate startDate,
        LocalDate endDate
    );

    List<Prescription> findByStatus(Prescription.PrescriptionStatus status);

    List<Prescription> findByPrescriptionType(Prescription.PrescriptionType prescriptionType);

    @Query("SELECT p FROM Prescription p WHERE " +
           "p.validUntil < CURRENT_DATE AND " +
           "p.status = 'ACTIVE'")
    List<Prescription> findExpiredPrescriptions();

    @Query("SELECT COUNT(p) FROM Prescription p WHERE " +
           "p.doctorId = :doctorId AND " +
           "CAST(p.prescribedAt AS LocalDate) = CURRENT_DATE")
    Long countTodayPrescriptionsByDoctor(@Param("doctorId") Long doctorId);

    boolean existsByPrescriptionNumber(String prescriptionNumber);
}
