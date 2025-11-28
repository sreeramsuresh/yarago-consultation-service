package com.yarago.consultation.repository;

import com.yarago.consultation.entity.OptometryExamination;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OptometryExaminationRepository extends JpaRepository<OptometryExamination, Long> {

    Optional<OptometryExamination> findByExaminationNumber(String examinationNumber);

    Optional<OptometryExamination> findByAppointmentId(Long appointmentId);

    List<OptometryExamination> findByPatientIdOrderByExaminedAtDesc(Long patientId);

    List<OptometryExamination> findByPatientUhidOrderByExaminedAtDesc(String patientUhid);

    List<OptometryExamination> findByOptometristIdAndExaminedAtBetween(
        Long optometristId,
        LocalDateTime startDate,
        LocalDateTime endDate
    );

    List<OptometryExamination> findByStatus(OptometryExamination.ExaminationStatus status);

    @Query("SELECT o FROM OptometryExamination o WHERE o.dilationRequired = true " +
           "AND o.dilationDoneAt IS NOT NULL " +
           "AND o.status = 'IN_PROGRESS' " +
           "ORDER BY o.dilationDoneAt ASC")
    List<OptometryExamination> findPendingDilationExaminations();

    @Query("SELECT COUNT(o) FROM OptometryExamination o WHERE " +
           "o.optometristId = :optometristId AND " +
           "CAST(o.examinedAt AS LocalDate) = CURRENT_DATE")
    Long countTodayExaminationsByOptometrist(@Param("optometristId") Long optometristId);

    boolean existsByExaminationNumber(String examinationNumber);
}
