package com.yarago.consultation.repository;

import com.yarago.consultation.entity.DoctorConsultation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorConsultationRepository extends JpaRepository<DoctorConsultation, Long> {

    Optional<DoctorConsultation> findByConsultationNumber(String consultationNumber);

    Optional<DoctorConsultation> findByAppointmentId(Long appointmentId);

    List<DoctorConsultation> findByPatientIdOrderByConsultedAtDesc(Long patientId);

    List<DoctorConsultation> findByPatientUhidOrderByConsultedAtDesc(String patientUhid);

    List<DoctorConsultation> findByDoctorIdAndConsultedAtBetween(
        Long doctorId,
        LocalDateTime startDate,
        LocalDateTime endDate
    );

    List<DoctorConsultation> findByStatus(DoctorConsultation.ConsultationStatus status);

    Optional<DoctorConsultation> findByOptometryExaminationId(Long optometryExaminationId);

    @Query("SELECT COUNT(c) FROM DoctorConsultation c WHERE " +
           "c.doctorId = :doctorId AND " +
           "CAST(c.consultedAt AS LocalDate) = CURRENT_DATE")
    Long countTodayConsultationsByDoctor(@Param("doctorId") Long doctorId);

    @Query("SELECT c FROM DoctorConsultation c WHERE " +
           "c.followUpDate = CURRENT_DATE " +
           "ORDER BY c.followUpDate ASC")
    List<DoctorConsultation> findTodayFollowUps();

    boolean existsByConsultationNumber(String consultationNumber);
}
