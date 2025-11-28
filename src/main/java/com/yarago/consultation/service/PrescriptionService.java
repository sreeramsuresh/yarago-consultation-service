package com.yarago.consultation.service;

import com.yarago.common.encryption.DataEncryptionService;
import com.yarago.common.exception.ResourceNotFoundException;
import com.yarago.common.exception.ValidationException;
import com.yarago.consultation.dto.PrescriptionDTO;
import com.yarago.consultation.dto.PrescriptionMedicationDTO;
import com.yarago.consultation.entity.Prescription;
import com.yarago.consultation.entity.PrescriptionMedication;
import com.yarago.consultation.repository.PrescriptionRepository;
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
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final NumberGeneratorService numberGeneratorService;
    private final DataEncryptionService encryptionService;
    private final ModelMapper modelMapper;

    @Transactional
    public PrescriptionDTO createPrescription(PrescriptionDTO dto) {
        log.info("Creating new prescription for consultation: {}", dto.getConsultationId());

        Prescription prescription = modelMapper.map(dto, Prescription.class);
        prescription.setPrescriptionNumber(numberGeneratorService.generatePrescriptionNumber());

        if (prescription.getStatus() == null) {
            prescription.setStatus(Prescription.PrescriptionStatus.ACTIVE);
        }

        if (prescription.getPrescribedAt() == null) {
            prescription.setPrescribedAt(LocalDateTime.now());
        }

        // Map medications
        if (dto.getMedications() != null && !dto.getMedications().isEmpty()) {
            List<PrescriptionMedication> medications = dto.getMedications().stream()
                .map(medDto -> {
                    PrescriptionMedication medication = modelMapper.map(medDto, PrescriptionMedication.class);
                    medication.setPrescription(prescription);
                    return medication;
                })
                .collect(Collectors.toList());
            prescription.setMedications(medications);
        }

        encryptPrescriptionData(prescription);
        Prescription saved = prescriptionRepository.save(prescription);
        log.info("Created prescription: {}", saved.getPrescriptionNumber());

        return mapToDTO(saved);
    }

    @Transactional(readOnly = true)
    public PrescriptionDTO getPrescriptionById(Long id) {
        Prescription prescription = prescriptionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Prescription not found with id: " + id));
        return mapToDTO(prescription);
    }

    @Transactional(readOnly = true)
    public PrescriptionDTO getPrescriptionByConsultationId(Long consultationId) {
        Prescription prescription = prescriptionRepository.findByConsultationId(consultationId)
            .orElseThrow(() -> new ResourceNotFoundException("Prescription not found for consultation: " + consultationId));
        return mapToDTO(prescription);
    }

    @Transactional(readOnly = true)
    public List<PrescriptionDTO> getPatientPrescriptions(Long patientId) {
        return prescriptionRepository.findByPatientIdOrderByPrescribedAtDesc(patientId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }

    @Transactional
    public PrescriptionDTO addMedication(Long prescriptionId, PrescriptionMedicationDTO medicationDTO) {
        log.info("Adding medication to prescription: {}", prescriptionId);

        Prescription prescription = prescriptionRepository.findById(prescriptionId)
            .orElseThrow(() -> new ResourceNotFoundException("Prescription not found with id: " + prescriptionId));

        PrescriptionMedication medication = modelMapper.map(medicationDTO, PrescriptionMedication.class);
        prescription.addMedication(medication);

        // Encrypt medication data
        if (medication.getDosage() != null) {
            try {
                medication.setDosage(encryptionService.encrypt(medication.getDosage()));
            } catch (Exception e) {
                log.error("Error encrypting medication dosage", e);
            }
        }
        if (medication.getFrequency() != null) {
            try {
                medication.setFrequency(encryptionService.encrypt(medication.getFrequency()));
            } catch (Exception e) {
                log.error("Error encrypting medication frequency", e);
            }
        }
        if (medication.getInstructions() != null) {
            try {
                medication.setInstructions(encryptionService.encrypt(medication.getInstructions()));
            } catch (Exception e) {
                log.error("Error encrypting medication instructions", e);
            }
        }

        Prescription updated = prescriptionRepository.save(prescription);
        return mapToDTO(updated);
    }

    @Transactional(readOnly = true)
    public PrescriptionDTO getPrintReadyPrescription(Long id) {
        // Same as get, but formatted for printing
        return getPrescriptionById(id);
    }

    private void encryptPrescriptionData(Prescription prescription) {
        try {
            // Encrypt glasses prescription
            if (prescription.getRightEyeSphere() != null) {
                prescription.setRightEyeSphere(encryptionService.encrypt(prescription.getRightEyeSphere()));
            }
            if (prescription.getRightEyeCylinder() != null) {
                prescription.setRightEyeCylinder(encryptionService.encrypt(prescription.getRightEyeCylinder()));
            }
            if (prescription.getRightEyeAxis() != null) {
                prescription.setRightEyeAxis(encryptionService.encrypt(prescription.getRightEyeAxis()));
            }
            if (prescription.getRightEyeAdd() != null) {
                prescription.setRightEyeAdd(encryptionService.encrypt(prescription.getRightEyeAdd()));
            }
            if (prescription.getLeftEyeSphere() != null) {
                prescription.setLeftEyeSphere(encryptionService.encrypt(prescription.getLeftEyeSphere()));
            }
            if (prescription.getLeftEyeCylinder() != null) {
                prescription.setLeftEyeCylinder(encryptionService.encrypt(prescription.getLeftEyeCylinder()));
            }
            if (prescription.getLeftEyeAxis() != null) {
                prescription.setLeftEyeAxis(encryptionService.encrypt(prescription.getLeftEyeAxis()));
            }
            if (prescription.getLeftEyeAdd() != null) {
                prescription.setLeftEyeAdd(encryptionService.encrypt(prescription.getLeftEyeAdd()));
            }
            if (prescription.getPupillaryDistance() != null) {
                prescription.setPupillaryDistance(encryptionService.encrypt(prescription.getPupillaryDistance()));
            }
            if (prescription.getFrameAdvice() != null) {
                prescription.setFrameAdvice(encryptionService.encrypt(prescription.getFrameAdvice()));
            }
            if (prescription.getNotes() != null) {
                prescription.setNotes(encryptionService.encrypt(prescription.getNotes()));
            }

            // Encrypt medications
            if (prescription.getMedications() != null) {
                for (PrescriptionMedication medication : prescription.getMedications()) {
                    if (medication.getDosage() != null) {
                        medication.setDosage(encryptionService.encrypt(medication.getDosage()));
                    }
                    if (medication.getFrequency() != null) {
                        medication.setFrequency(encryptionService.encrypt(medication.getFrequency()));
                    }
                    if (medication.getInstructions() != null) {
                        medication.setInstructions(encryptionService.encrypt(medication.getInstructions()));
                    }
                }
            }
        } catch (Exception e) {
            log.error("Error encrypting prescription data", e);
            throw new RuntimeException("Failed to encrypt prescription data", e);
        }
    }

    private PrescriptionDTO mapToDTO(Prescription prescription) {
        PrescriptionDTO dto = modelMapper.map(prescription, PrescriptionDTO.class);

        try {
            // Decrypt glasses prescription
            if (prescription.getRightEyeSphere() != null) {
                dto.setRightEyeSphere(encryptionService.decrypt(prescription.getRightEyeSphere()));
            }
            if (prescription.getRightEyeCylinder() != null) {
                dto.setRightEyeCylinder(encryptionService.decrypt(prescription.getRightEyeCylinder()));
            }
            if (prescription.getRightEyeAxis() != null) {
                dto.setRightEyeAxis(encryptionService.decrypt(prescription.getRightEyeAxis()));
            }
            if (prescription.getRightEyeAdd() != null) {
                dto.setRightEyeAdd(encryptionService.decrypt(prescription.getRightEyeAdd()));
            }
            if (prescription.getLeftEyeSphere() != null) {
                dto.setLeftEyeSphere(encryptionService.decrypt(prescription.getLeftEyeSphere()));
            }
            if (prescription.getLeftEyeCylinder() != null) {
                dto.setLeftEyeCylinder(encryptionService.decrypt(prescription.getLeftEyeCylinder()));
            }
            if (prescription.getLeftEyeAxis() != null) {
                dto.setLeftEyeAxis(encryptionService.decrypt(prescription.getLeftEyeAxis()));
            }
            if (prescription.getLeftEyeAdd() != null) {
                dto.setLeftEyeAdd(encryptionService.decrypt(prescription.getLeftEyeAdd()));
            }
            if (prescription.getPupillaryDistance() != null) {
                dto.setPupillaryDistance(encryptionService.decrypt(prescription.getPupillaryDistance()));
            }
            if (prescription.getFrameAdvice() != null) {
                dto.setFrameAdvice(encryptionService.decrypt(prescription.getFrameAdvice()));
            }
            if (prescription.getNotes() != null) {
                dto.setNotes(encryptionService.decrypt(prescription.getNotes()));
            }

            // Decrypt medications
            if (prescription.getMedications() != null) {
                dto.setMedications(prescription.getMedications().stream()
                    .map(medication -> {
                        PrescriptionMedicationDTO medDto = modelMapper.map(medication, PrescriptionMedicationDTO.class);
                        try {
                            if (medication.getDosage() != null) {
                                medDto.setDosage(encryptionService.decrypt(medication.getDosage()));
                            }
                            if (medication.getFrequency() != null) {
                                medDto.setFrequency(encryptionService.decrypt(medication.getFrequency()));
                            }
                            if (medication.getInstructions() != null) {
                                medDto.setInstructions(encryptionService.decrypt(medication.getInstructions()));
                            }
                        } catch (Exception e) {
                            log.error("Error decrypting medication data", e);
                        }
                        return medDto;
                    })
                    .collect(Collectors.toList()));
            }
        } catch (Exception e) {
            log.error("Error decrypting prescription data", e);
        }

        return dto;
    }
}
