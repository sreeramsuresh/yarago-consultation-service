package com.yarago.consultation.service;

import com.yarago.common.encryption.DataEncryptionService;
import com.yarago.common.exception.ResourceNotFoundException;
import com.yarago.common.exception.ValidationException;
import com.yarago.consultation.dto.OptometryExaminationDTO;
import com.yarago.consultation.entity.OptometryExamination;
import com.yarago.consultation.repository.OptometryExaminationRepository;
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
public class OptometryExaminationService {

    private final OptometryExaminationRepository examinationRepository;
    private final NumberGeneratorService numberGeneratorService;
    private final DataEncryptionService encryptionService;
    private final ModelMapper modelMapper;

    @Transactional
    public OptometryExaminationDTO createExamination(OptometryExaminationDTO dto) {
        log.info("Creating new optometry examination for appointment: {}", dto.getAppointmentId());

        // Check if examination already exists for this appointment
        if (examinationRepository.findByAppointmentId(dto.getAppointmentId()).isPresent()) {
            throw new ValidationException("Examination already exists for this appointment");
        }

        OptometryExamination examination = modelMapper.map(dto, OptometryExamination.class);

        // Generate examination number
        examination.setExaminationNumber(numberGeneratorService.generateExaminationNumber());

        // Set default status if not provided
        if (examination.getStatus() == null) {
            examination.setStatus(OptometryExamination.ExaminationStatus.IN_PROGRESS);
        }

        // Set examined time
        if (examination.getExaminedAt() == null) {
            examination.setExaminedAt(LocalDateTime.now());
        }

        // Encrypt sensitive fields
        encryptExaminationData(examination);

        OptometryExamination saved = examinationRepository.save(examination);
        log.info("Created optometry examination: {}", saved.getExaminationNumber());

        return mapToDTO(saved);
    }

    @Transactional(readOnly = true)
    public OptometryExaminationDTO getExaminationById(Long id) {
        OptometryExamination examination = examinationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Optometry examination not found with id: " + id));

        return mapToDTO(examination);
    }

    @Transactional(readOnly = true)
    public OptometryExaminationDTO getExaminationByNumber(String examinationNumber) {
        OptometryExamination examination = examinationRepository.findByExaminationNumber(examinationNumber)
            .orElseThrow(() -> new ResourceNotFoundException("Optometry examination not found: " + examinationNumber));

        return mapToDTO(examination);
    }

    @Transactional(readOnly = true)
    public OptometryExaminationDTO getExaminationByAppointmentId(Long appointmentId) {
        OptometryExamination examination = examinationRepository.findByAppointmentId(appointmentId)
            .orElseThrow(() -> new ResourceNotFoundException("Optometry examination not found for appointment: " + appointmentId));

        return mapToDTO(examination);
    }

    @Transactional(readOnly = true)
    public List<OptometryExaminationDTO> getPatientExaminations(Long patientId) {
        return examinationRepository.findByPatientIdOrderByExaminedAtDesc(patientId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<OptometryExaminationDTO> getPatientExaminationsByUhid(String patientUhid) {
        return examinationRepository.findByPatientUhidOrderByExaminedAtDesc(patientUhid)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }

    @Transactional
    public OptometryExaminationDTO updateExamination(Long id, OptometryExaminationDTO dto) {
        log.info("Updating optometry examination: {}", id);

        OptometryExamination examination = examinationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Optometry examination not found with id: " + id));

        // Don't allow updating if already completed
        if (examination.getStatus() == OptometryExamination.ExaminationStatus.COMPLETED) {
            throw new ValidationException("Cannot update completed examination");
        }

        // Update fields
        updateExaminationFields(examination, dto);

        // Encrypt sensitive fields
        encryptExaminationData(examination);

        OptometryExamination updated = examinationRepository.save(examination);
        log.info("Updated optometry examination: {}", updated.getExaminationNumber());

        return mapToDTO(updated);
    }

    @Transactional
    public OptometryExaminationDTO completeExamination(Long id) {
        log.info("Completing optometry examination: {}", id);

        OptometryExamination examination = examinationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Optometry examination not found with id: " + id));

        examination.setStatus(OptometryExamination.ExaminationStatus.COMPLETED);
        OptometryExamination updated = examinationRepository.save(examination);

        log.info("Completed optometry examination: {}", updated.getExaminationNumber());
        return mapToDTO(updated);
    }

    @Transactional
    public OptometryExaminationDTO referToDoctor(Long id) {
        log.info("Referring examination to doctor: {}", id);

        OptometryExamination examination = examinationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Optometry examination not found with id: " + id));

        examination.setStatus(OptometryExamination.ExaminationStatus.REFERRED_TO_DOCTOR);
        OptometryExamination updated = examinationRepository.save(examination);

        log.info("Referred examination to doctor: {}", updated.getExaminationNumber());
        return mapToDTO(updated);
    }

    private void encryptExaminationData(OptometryExamination examination) {
        try {
            // Vision tests
            if (examination.getRightEyeDistanceVision() != null) {
                examination.setRightEyeDistanceVision(encryptionService.encrypt(examination.getRightEyeDistanceVision()));
            }
            if (examination.getLeftEyeDistanceVision() != null) {
                examination.setLeftEyeDistanceVision(encryptionService.encrypt(examination.getLeftEyeDistanceVision()));
            }
            if (examination.getRightEyeNearVision() != null) {
                examination.setRightEyeNearVision(encryptionService.encrypt(examination.getRightEyeNearVision()));
            }
            if (examination.getLeftEyeNearVision() != null) {
                examination.setLeftEyeNearVision(encryptionService.encrypt(examination.getLeftEyeNearVision()));
            }
            if (examination.getRightEyeWithGlasses() != null) {
                examination.setRightEyeWithGlasses(encryptionService.encrypt(examination.getRightEyeWithGlasses()));
            }
            if (examination.getLeftEyeWithGlasses() != null) {
                examination.setLeftEyeWithGlasses(encryptionService.encrypt(examination.getLeftEyeWithGlasses()));
            }

            // Refraction data
            if (examination.getRightEyeSphere() != null) {
                examination.setRightEyeSphere(encryptionService.encrypt(examination.getRightEyeSphere()));
            }
            if (examination.getRightEyeCylinder() != null) {
                examination.setRightEyeCylinder(encryptionService.encrypt(examination.getRightEyeCylinder()));
            }
            if (examination.getRightEyeAxis() != null) {
                examination.setRightEyeAxis(encryptionService.encrypt(examination.getRightEyeAxis()));
            }
            if (examination.getLeftEyeSphere() != null) {
                examination.setLeftEyeSphere(encryptionService.encrypt(examination.getLeftEyeSphere()));
            }
            if (examination.getLeftEyeCylinder() != null) {
                examination.setLeftEyeCylinder(encryptionService.encrypt(examination.getLeftEyeCylinder()));
            }
            if (examination.getLeftEyeAxis() != null) {
                examination.setLeftEyeAxis(encryptionService.encrypt(examination.getLeftEyeAxis()));
            }
            if (examination.getRightEyeAdd() != null) {
                examination.setRightEyeAdd(encryptionService.encrypt(examination.getRightEyeAdd()));
            }
            if (examination.getLeftEyeAdd() != null) {
                examination.setLeftEyeAdd(encryptionService.encrypt(examination.getLeftEyeAdd()));
            }
            if (examination.getPupillaryDistance() != null) {
                examination.setPupillaryDistance(encryptionService.encrypt(examination.getPupillaryDistance()));
            }

            // IOP
            if (examination.getRightEyeIOP() != null) {
                examination.setRightEyeIOP(encryptionService.encrypt(examination.getRightEyeIOP()));
            }
            if (examination.getLeftEyeIOP() != null) {
                examination.setLeftEyeIOP(encryptionService.encrypt(examination.getLeftEyeIOP()));
            }

            // Notes
            if (examination.getNotes() != null) {
                examination.setNotes(encryptionService.encrypt(examination.getNotes()));
            }
        } catch (Exception e) {
            log.error("Error encrypting examination data", e);
            throw new RuntimeException("Failed to encrypt examination data", e);
        }
    }

    private OptometryExaminationDTO mapToDTO(OptometryExamination examination) {
        OptometryExaminationDTO dto = modelMapper.map(examination, OptometryExaminationDTO.class);

        // Decrypt sensitive fields
        try {
            if (examination.getRightEyeDistanceVision() != null) {
                dto.setRightEyeDistanceVision(encryptionService.decrypt(examination.getRightEyeDistanceVision()));
            }
            if (examination.getLeftEyeDistanceVision() != null) {
                dto.setLeftEyeDistanceVision(encryptionService.decrypt(examination.getLeftEyeDistanceVision()));
            }
            if (examination.getRightEyeNearVision() != null) {
                dto.setRightEyeNearVision(encryptionService.decrypt(examination.getRightEyeNearVision()));
            }
            if (examination.getLeftEyeNearVision() != null) {
                dto.setLeftEyeNearVision(encryptionService.decrypt(examination.getLeftEyeNearVision()));
            }
            if (examination.getRightEyeWithGlasses() != null) {
                dto.setRightEyeWithGlasses(encryptionService.decrypt(examination.getRightEyeWithGlasses()));
            }
            if (examination.getLeftEyeWithGlasses() != null) {
                dto.setLeftEyeWithGlasses(encryptionService.decrypt(examination.getLeftEyeWithGlasses()));
            }

            // Refraction
            if (examination.getRightEyeSphere() != null) {
                dto.setRightEyeSphere(encryptionService.decrypt(examination.getRightEyeSphere()));
            }
            if (examination.getRightEyeCylinder() != null) {
                dto.setRightEyeCylinder(encryptionService.decrypt(examination.getRightEyeCylinder()));
            }
            if (examination.getRightEyeAxis() != null) {
                dto.setRightEyeAxis(encryptionService.decrypt(examination.getRightEyeAxis()));
            }
            if (examination.getLeftEyeSphere() != null) {
                dto.setLeftEyeSphere(encryptionService.decrypt(examination.getLeftEyeSphere()));
            }
            if (examination.getLeftEyeCylinder() != null) {
                dto.setLeftEyeCylinder(encryptionService.decrypt(examination.getLeftEyeCylinder()));
            }
            if (examination.getLeftEyeAxis() != null) {
                dto.setLeftEyeAxis(encryptionService.decrypt(examination.getLeftEyeAxis()));
            }
            if (examination.getRightEyeAdd() != null) {
                dto.setRightEyeAdd(encryptionService.decrypt(examination.getRightEyeAdd()));
            }
            if (examination.getLeftEyeAdd() != null) {
                dto.setLeftEyeAdd(encryptionService.decrypt(examination.getLeftEyeAdd()));
            }
            if (examination.getPupillaryDistance() != null) {
                dto.setPupillaryDistance(encryptionService.decrypt(examination.getPupillaryDistance()));
            }

            // IOP
            if (examination.getRightEyeIOP() != null) {
                dto.setRightEyeIOP(encryptionService.decrypt(examination.getRightEyeIOP()));
            }
            if (examination.getLeftEyeIOP() != null) {
                dto.setLeftEyeIOP(encryptionService.decrypt(examination.getLeftEyeIOP()));
            }

            // Notes
            if (examination.getNotes() != null) {
                dto.setNotes(encryptionService.decrypt(examination.getNotes()));
            }
        } catch (Exception e) {
            log.error("Error decrypting examination data", e);
        }

        return dto;
    }

    private void updateExaminationFields(OptometryExamination examination, OptometryExaminationDTO dto) {
        // Update vision tests
        examination.setRightEyeDistanceVision(dto.getRightEyeDistanceVision());
        examination.setLeftEyeDistanceVision(dto.getLeftEyeDistanceVision());
        examination.setRightEyeNearVision(dto.getRightEyeNearVision());
        examination.setLeftEyeNearVision(dto.getLeftEyeNearVision());
        examination.setRightEyeWithGlasses(dto.getRightEyeWithGlasses());
        examination.setLeftEyeWithGlasses(dto.getLeftEyeWithGlasses());

        // Update refraction
        examination.setRightEyeSphere(dto.getRightEyeSphere());
        examination.setRightEyeCylinder(dto.getRightEyeCylinder());
        examination.setRightEyeAxis(dto.getRightEyeAxis());
        examination.setLeftEyeSphere(dto.getLeftEyeSphere());
        examination.setLeftEyeCylinder(dto.getLeftEyeCylinder());
        examination.setLeftEyeAxis(dto.getLeftEyeAxis());
        examination.setRightEyeAdd(dto.getRightEyeAdd());
        examination.setLeftEyeAdd(dto.getLeftEyeAdd());
        examination.setPupillaryDistance(dto.getPupillaryDistance());

        // Update IOP
        examination.setRightEyeIOP(dto.getRightEyeIOP());
        examination.setLeftEyeIOP(dto.getLeftEyeIOP());
        examination.setIopMethod(dto.getIopMethod());

        // Update dilation
        examination.setDilationRequired(dto.getDilationRequired());
        examination.setDilationDoneAt(dto.getDilationDoneAt());
        examination.setDilationDropUsed(dto.getDilationDropUsed());

        // Update device readings
        examination.setAutoRefractometerReadings(dto.getAutoRefractometerReadings());
        examination.setKeratometryReadings(dto.getKeratometryReadings());

        // Update notes and status
        examination.setNotes(dto.getNotes());
        if (dto.getStatus() != null) {
            examination.setStatus(dto.getStatus());
        }
    }
}
