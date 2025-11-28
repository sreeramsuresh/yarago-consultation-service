package com.yarago.consultation.service;

import com.yarago.common.encryption.DataEncryptionService;
import com.yarago.common.exception.ResourceNotFoundException;
import com.yarago.common.exception.ValidationException;
import com.yarago.consultation.dto.DoctorConsultationDTO;
import com.yarago.consultation.entity.DoctorConsultation;
import com.yarago.consultation.repository.DoctorConsultationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class DoctorConsultationService {

    private final DoctorConsultationRepository consultationRepository;
    private final NumberGeneratorService numberGeneratorService;
    private final DataEncryptionService encryptionService;
    private final ModelMapper modelMapper;

    @Transactional
    public DoctorConsultationDTO createConsultation(DoctorConsultationDTO dto) {
        log.info("Creating new doctor consultation for appointment: {}", dto.getAppointmentId());

        if (consultationRepository.findByAppointmentId(dto.getAppointmentId()).isPresent()) {
            throw new ValidationException("Consultation already exists for this appointment");
        }

        DoctorConsultation consultation = modelMapper.map(dto, DoctorConsultation.class);
        consultation.setConsultationNumber(numberGeneratorService.generateConsultationNumber());

        if (consultation.getStatus() == null) {
            consultation.setStatus(DoctorConsultation.ConsultationStatus.IN_PROGRESS);
        }

        if (consultation.getConsultedAt() == null) {
            consultation.setConsultedAt(LocalDateTime.now());
        }

        encryptConsultationData(consultation);
        DoctorConsultation saved = consultationRepository.save(consultation);
        log.info("Created doctor consultation: {}", saved.getConsultationNumber());

        return mapToDTO(saved);
    }

    @Transactional(readOnly = true)
    public DoctorConsultationDTO getConsultationById(Long id) {
        DoctorConsultation consultation = consultationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Consultation not found with id: " + id));
        return mapToDTO(consultation);
    }

    @Transactional(readOnly = true)
    public DoctorConsultationDTO getConsultationByAppointmentId(Long appointmentId) {
        DoctorConsultation consultation = consultationRepository.findByAppointmentId(appointmentId)
            .orElseThrow(() -> new ResourceNotFoundException("Consultation not found for appointment: " + appointmentId));
        return mapToDTO(consultation);
    }

    @Transactional(readOnly = true)
    public List<DoctorConsultationDTO> getPatientConsultations(Long patientId) {
        return consultationRepository.findByPatientIdOrderByConsultedAtDesc(patientId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }

    @Transactional
    public DoctorConsultationDTO updateConsultation(Long id, DoctorConsultationDTO dto) {
        log.info("Updating doctor consultation: {}", id);

        DoctorConsultation consultation = consultationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Consultation not found with id: " + id));

        if (consultation.getStatus() == DoctorConsultation.ConsultationStatus.COMPLETED) {
            throw new ValidationException("Cannot update completed consultation");
        }

        updateConsultationFields(consultation, dto);
        encryptConsultationData(consultation);

        DoctorConsultation updated = consultationRepository.save(consultation);
        log.info("Updated doctor consultation: {}", updated.getConsultationNumber());

        return mapToDTO(updated);
    }

    @Transactional
    public DoctorConsultationDTO completeConsultation(Long id) {
        log.info("Completing doctor consultation: {}", id);

        DoctorConsultation consultation = consultationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Consultation not found with id: " + id));

        consultation.setStatus(DoctorConsultation.ConsultationStatus.COMPLETED);
        DoctorConsultation updated = consultationRepository.save(consultation);

        log.info("Completed doctor consultation: {}", updated.getConsultationNumber());
        return mapToDTO(updated);
    }

    private void encryptConsultationData(DoctorConsultation consultation) {
        try {
            if (consultation.getChiefComplaint() != null) {
                consultation.setChiefComplaint(encryptionService.encrypt(consultation.getChiefComplaint()));
            }
            if (consultation.getHistoryOfPresentIllness() != null) {
                consultation.setHistoryOfPresentIllness(encryptionService.encrypt(consultation.getHistoryOfPresentIllness()));
            }
            if (consultation.getPastOcularHistory() != null) {
                consultation.setPastOcularHistory(encryptionService.encrypt(consultation.getPastOcularHistory()));
            }
            if (consultation.getMedicalHistory() != null) {
                consultation.setMedicalHistory(encryptionService.encrypt(consultation.getMedicalHistory()));
            }
            if (consultation.getFamilyHistory() != null) {
                consultation.setFamilyHistory(encryptionService.encrypt(consultation.getFamilyHistory()));
            }
            if (consultation.getAllergies() != null) {
                consultation.setAllergies(encryptionService.encrypt(consultation.getAllergies()));
            }
            if (consultation.getRightEyeAnteriorSegment() != null) {
                consultation.setRightEyeAnteriorSegment(encryptionService.encrypt(consultation.getRightEyeAnteriorSegment()));
            }
            if (consultation.getLeftEyeAnteriorSegment() != null) {
                consultation.setLeftEyeAnteriorSegment(encryptionService.encrypt(consultation.getLeftEyeAnteriorSegment()));
            }
            if (consultation.getRightEyePosteriorSegment() != null) {
                consultation.setRightEyePosteriorSegment(encryptionService.encrypt(consultation.getRightEyePosteriorSegment()));
            }
            if (consultation.getLeftEyePosteriorSegment() != null) {
                consultation.setLeftEyePosteriorSegment(encryptionService.encrypt(consultation.getLeftEyePosteriorSegment()));
            }
            if (consultation.getRightEyeFundus() != null) {
                consultation.setRightEyeFundus(encryptionService.encrypt(consultation.getRightEyeFundus()));
            }
            if (consultation.getLeftEyeFundus() != null) {
                consultation.setLeftEyeFundus(encryptionService.encrypt(consultation.getLeftEyeFundus()));
            }
            if (consultation.getAdditionalFindings() != null) {
                consultation.setAdditionalFindings(encryptionService.encrypt(consultation.getAdditionalFindings()));
            }
            if (consultation.getDiagnosis() != null) {
                consultation.setDiagnosis(encryptionService.encrypt(consultation.getDiagnosis()));
            }
            if (consultation.getDifferentialDiagnosis() != null) {
                consultation.setDifferentialDiagnosis(encryptionService.encrypt(consultation.getDifferentialDiagnosis()));
            }
            if (consultation.getTreatmentPlan() != null) {
                consultation.setTreatmentPlan(encryptionService.encrypt(consultation.getTreatmentPlan()));
            }
            if (consultation.getFollowUpAdvice() != null) {
                consultation.setFollowUpAdvice(encryptionService.encrypt(consultation.getFollowUpAdvice()));
            }
            if (consultation.getInvestigationsAdvised() != null) {
                consultation.setInvestigationsAdvised(encryptionService.encrypt(consultation.getInvestigationsAdvised()));
            }
            if (consultation.getReferralReason() != null) {
                consultation.setReferralReason(encryptionService.encrypt(consultation.getReferralReason()));
            }
        } catch (Exception e) {
            log.error("Error encrypting consultation data", e);
            throw new RuntimeException("Failed to encrypt consultation data", e);
        }
    }

    private DoctorConsultationDTO mapToDTO(DoctorConsultation consultation) {
        DoctorConsultationDTO dto = modelMapper.map(consultation, DoctorConsultationDTO.class);

        try {
            if (consultation.getChiefComplaint() != null) {
                dto.setChiefComplaint(encryptionService.decrypt(consultation.getChiefComplaint()));
            }
            if (consultation.getHistoryOfPresentIllness() != null) {
                dto.setHistoryOfPresentIllness(encryptionService.decrypt(consultation.getHistoryOfPresentIllness()));
            }
            if (consultation.getPastOcularHistory() != null) {
                dto.setPastOcularHistory(encryptionService.decrypt(consultation.getPastOcularHistory()));
            }
            if (consultation.getMedicalHistory() != null) {
                dto.setMedicalHistory(encryptionService.decrypt(consultation.getMedicalHistory()));
            }
            if (consultation.getFamilyHistory() != null) {
                dto.setFamilyHistory(encryptionService.decrypt(consultation.getFamilyHistory()));
            }
            if (consultation.getAllergies() != null) {
                dto.setAllergies(encryptionService.decrypt(consultation.getAllergies()));
            }
            if (consultation.getRightEyeAnteriorSegment() != null) {
                dto.setRightEyeAnteriorSegment(encryptionService.decrypt(consultation.getRightEyeAnteriorSegment()));
            }
            if (consultation.getLeftEyeAnteriorSegment() != null) {
                dto.setLeftEyeAnteriorSegment(encryptionService.decrypt(consultation.getLeftEyeAnteriorSegment()));
            }
            if (consultation.getRightEyePosteriorSegment() != null) {
                dto.setRightEyePosteriorSegment(encryptionService.decrypt(consultation.getRightEyePosteriorSegment()));
            }
            if (consultation.getLeftEyePosteriorSegment() != null) {
                dto.setLeftEyePosteriorSegment(encryptionService.decrypt(consultation.getLeftEyePosteriorSegment()));
            }
            if (consultation.getRightEyeFundus() != null) {
                dto.setRightEyeFundus(encryptionService.decrypt(consultation.getRightEyeFundus()));
            }
            if (consultation.getLeftEyeFundus() != null) {
                dto.setLeftEyeFundus(encryptionService.decrypt(consultation.getLeftEyeFundus()));
            }
            if (consultation.getAdditionalFindings() != null) {
                dto.setAdditionalFindings(encryptionService.decrypt(consultation.getAdditionalFindings()));
            }
            if (consultation.getDiagnosis() != null) {
                dto.setDiagnosis(encryptionService.decrypt(consultation.getDiagnosis()));
            }
            if (consultation.getDifferentialDiagnosis() != null) {
                dto.setDifferentialDiagnosis(encryptionService.decrypt(consultation.getDifferentialDiagnosis()));
            }
            if (consultation.getTreatmentPlan() != null) {
                dto.setTreatmentPlan(encryptionService.decrypt(consultation.getTreatmentPlan()));
            }
            if (consultation.getFollowUpAdvice() != null) {
                dto.setFollowUpAdvice(encryptionService.decrypt(consultation.getFollowUpAdvice()));
            }
            if (consultation.getInvestigationsAdvised() != null) {
                dto.setInvestigationsAdvised(encryptionService.decrypt(consultation.getInvestigationsAdvised()));
            }
            if (consultation.getReferralReason() != null) {
                dto.setReferralReason(encryptionService.decrypt(consultation.getReferralReason()));
            }
        } catch (Exception e) {
            log.error("Error decrypting consultation data", e);
        }

        return dto;
    }

    private void updateConsultationFields(DoctorConsultation consultation, DoctorConsultationDTO dto) {
        consultation.setChiefComplaint(dto.getChiefComplaint());
        consultation.setHistoryOfPresentIllness(dto.getHistoryOfPresentIllness());
        consultation.setPastOcularHistory(dto.getPastOcularHistory());
        consultation.setMedicalHistory(dto.getMedicalHistory());
        consultation.setFamilyHistory(dto.getFamilyHistory());
        consultation.setAllergies(dto.getAllergies());
        consultation.setRightEyeAnteriorSegment(dto.getRightEyeAnteriorSegment());
        consultation.setLeftEyeAnteriorSegment(dto.getLeftEyeAnteriorSegment());
        consultation.setRightEyePosteriorSegment(dto.getRightEyePosteriorSegment());
        consultation.setLeftEyePosteriorSegment(dto.getLeftEyePosteriorSegment());
        consultation.setRightEyeFundus(dto.getRightEyeFundus());
        consultation.setLeftEyeFundus(dto.getLeftEyeFundus());
        consultation.setAdditionalFindings(dto.getAdditionalFindings());
        consultation.setDiagnosis(dto.getDiagnosis());
        consultation.setDifferentialDiagnosis(dto.getDifferentialDiagnosis());
        consultation.setTreatmentPlan(dto.getTreatmentPlan());
        consultation.setFollowUpAdvice(dto.getFollowUpAdvice());
        consultation.setFollowUpDate(dto.getFollowUpDate());
        consultation.setInvestigationsAdvised(dto.getInvestigationsAdvised());
        consultation.setReferredTo(dto.getReferredTo());
        consultation.setReferralReason(dto.getReferralReason());
        if (dto.getStatus() != null) {
            consultation.setStatus(dto.getStatus());
        }
    }
}
