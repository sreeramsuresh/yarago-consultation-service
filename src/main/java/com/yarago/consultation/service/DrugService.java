package com.yarago.consultation.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yarago.common.exception.ResourceNotFoundException;
import com.yarago.common.exception.ValidationException;
import com.yarago.consultation.dto.DrugDTO;
import com.yarago.consultation.entity.Drug;
import com.yarago.consultation.repository.DrugRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for managing Drug master data
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class DrugService {

    private final DrugRepository drugRepository;
    private final ObjectMapper objectMapper;

    /**
     * Get all drugs with optional filters
     */
    @Transactional(readOnly = true)
    public List<DrugDTO> getAllDrugs(String category, String drugType, String search, Boolean isActive) {
        log.info("Fetching drugs with filters - category: {}, drugType: {}, search: {}, isActive: {}",
                category, drugType, search, isActive);

        List<Drug> drugs = drugRepository.searchDrugs(category, drugType, search, isActive);
        return drugs.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get drug by ID
     */
    @Transactional(readOnly = true)
    public DrugDTO getDrugById(Long id) {
        log.info("Fetching drug by ID: {}", id);
        Drug drug = drugRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Drug not found with ID: " + id));
        return convertToDTO(drug);
    }

    /**
     * Get drug by code
     */
    @Transactional(readOnly = true)
    public DrugDTO getDrugByCode(String drugCode) {
        log.info("Fetching drug by code: {}", drugCode);
        Drug drug = drugRepository.findByDrugCode(drugCode)
                .orElseThrow(() -> new ResourceNotFoundException("Drug not found with code: " + drugCode));
        return convertToDTO(drug);
    }

    /**
     * Search drugs by name
     */
    @Transactional(readOnly = true)
    public List<DrugDTO> searchDrugsByName(String search) {
        log.info("Searching drugs by name: {}", search);
        List<Drug> drugs = drugRepository.searchByName(search);
        return drugs.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get all drug categories
     */
    @Transactional(readOnly = true)
    public List<String> getAllCategories() {
        log.info("Fetching all drug categories");
        return drugRepository.findDistinctCategories();
    }

    /**
     * Get all drug types
     */
    @Transactional(readOnly = true)
    public List<String> getAllDrugTypes() {
        log.info("Fetching all drug types");
        return drugRepository.findDistinctDrugTypes();
    }

    /**
     * Create new drug
     */
    @Transactional
    public DrugDTO createDrug(DrugDTO drugDTO) {
        log.info("Creating new drug: {}", drugDTO.getDrugCode());

        // Validate drug code uniqueness
        if (drugRepository.existsByDrugCode(drugDTO.getDrugCode())) {
            throw new ValidationException("Drug with code " + drugDTO.getDrugCode() + " already exists");
        }

        Drug drug = convertToEntity(drugDTO);
        Drug savedDrug = drugRepository.save(drug);
        log.info("Drug created successfully with ID: {}", savedDrug.getId());
        return convertToDTO(savedDrug);
    }

    /**
     * Update existing drug
     */
    @Transactional
    public DrugDTO updateDrug(Long id, DrugDTO drugDTO) {
        log.info("Updating drug with ID: {}", id);

        Drug existingDrug = drugRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Drug not found with ID: " + id));

        // Check if drug code is being changed and if new code already exists
        if (!existingDrug.getDrugCode().equals(drugDTO.getDrugCode()) &&
            drugRepository.existsByDrugCode(drugDTO.getDrugCode())) {
            throw new ValidationException("Drug with code " + drugDTO.getDrugCode() + " already exists");
        }

        updateEntityFromDTO(existingDrug, drugDTO);
        Drug updatedDrug = drugRepository.save(existingDrug);
        log.info("Drug updated successfully with ID: {}", updatedDrug.getId());
        return convertToDTO(updatedDrug);
    }

    /**
     * Delete drug (soft delete by setting isActive to false)
     */
    @Transactional
    public void deleteDrug(Long id) {
        log.info("Deleting drug with ID: {}", id);
        Drug drug = drugRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Drug not found with ID: " + id));
        drug.setIsActive(false);
        drugRepository.save(drug);
        log.info("Drug soft-deleted successfully with ID: {}", id);
    }

    /**
     * Convert Entity to DTO
     */
    private DrugDTO convertToDTO(Drug drug) {
        return DrugDTO.builder()
                .id(drug.getId())
                .drugCode(drug.getDrugCode())
                .drugName(drug.getDrugName())
                .genericName(drug.getGenericName())
                .brandName(drug.getBrandName())
                .manufacturer(drug.getManufacturer())
                .category(drug.getCategory())
                .drugType(drug.getDrugType())
                .strength(drug.getStrength())
                .unit(drug.getUnit())
                .packaging(drug.getPackaging())
                .administration(drug.getAdministration())
                .commonDosages(parseJsonArray(drug.getCommonDosages()))
                .commonFrequencies(parseJsonArray(drug.getCommonFrequencies()))
                .commonDurations(parseJsonArray(drug.getCommonDurations()))
                .defaultInstructions(drug.getDefaultInstructions())
                .precautions(parseJsonArray(drug.getPrecautions()))
                .sideEffects(parseJsonArray(drug.getSideEffects()))
                .contraindications(parseJsonArray(drug.getContraindications()))
                .pricePerUnit(drug.getPricePerUnit())
                .requiresPrescription(drug.getRequiresPrescription())
                .isControlled(drug.getIsControlled())
                .isActive(drug.getIsActive())
                .sortOrder(drug.getSortOrder())
                .createdAt(drug.getCreatedAt())
                .updatedAt(drug.getUpdatedAt())
                .build();
    }

    /**
     * Convert DTO to Entity
     */
    private Drug convertToEntity(DrugDTO dto) {
        return Drug.builder()
                .drugCode(dto.getDrugCode())
                .drugName(dto.getDrugName())
                .genericName(dto.getGenericName())
                .brandName(dto.getBrandName())
                .manufacturer(dto.getManufacturer())
                .category(dto.getCategory())
                .drugType(dto.getDrugType())
                .strength(dto.getStrength())
                .unit(dto.getUnit())
                .packaging(dto.getPackaging())
                .administration(dto.getAdministration())
                .commonDosages(toJsonArray(dto.getCommonDosages()))
                .commonFrequencies(toJsonArray(dto.getCommonFrequencies()))
                .commonDurations(toJsonArray(dto.getCommonDurations()))
                .defaultInstructions(dto.getDefaultInstructions())
                .precautions(toJsonArray(dto.getPrecautions()))
                .sideEffects(toJsonArray(dto.getSideEffects()))
                .contraindications(toJsonArray(dto.getContraindications()))
                .pricePerUnit(dto.getPricePerUnit())
                .requiresPrescription(dto.getRequiresPrescription())
                .isControlled(dto.getIsControlled())
                .isActive(dto.getIsActive())
                .sortOrder(dto.getSortOrder() != null ? dto.getSortOrder() : 0)
                .build();
    }

    /**
     * Update entity from DTO
     */
    private void updateEntityFromDTO(Drug drug, DrugDTO dto) {
        drug.setDrugCode(dto.getDrugCode());
        drug.setDrugName(dto.getDrugName());
        drug.setGenericName(dto.getGenericName());
        drug.setBrandName(dto.getBrandName());
        drug.setManufacturer(dto.getManufacturer());
        drug.setCategory(dto.getCategory());
        drug.setDrugType(dto.getDrugType());
        drug.setStrength(dto.getStrength());
        drug.setUnit(dto.getUnit());
        drug.setPackaging(dto.getPackaging());
        drug.setAdministration(dto.getAdministration());
        drug.setCommonDosages(toJsonArray(dto.getCommonDosages()));
        drug.setCommonFrequencies(toJsonArray(dto.getCommonFrequencies()));
        drug.setCommonDurations(toJsonArray(dto.getCommonDurations()));
        drug.setDefaultInstructions(dto.getDefaultInstructions());
        drug.setPrecautions(toJsonArray(dto.getPrecautions()));
        drug.setSideEffects(toJsonArray(dto.getSideEffects()));
        drug.setContraindications(toJsonArray(dto.getContraindications()));
        drug.setPricePerUnit(dto.getPricePerUnit());
        drug.setRequiresPrescription(dto.getRequiresPrescription());
        drug.setIsControlled(dto.getIsControlled());
        drug.setIsActive(dto.getIsActive());
        drug.setSortOrder(dto.getSortOrder());
    }

    /**
     * Parse JSON array string to List
     */
    private List<String> parseJsonArray(String jsonArray) {
        if (jsonArray == null || jsonArray.trim().isEmpty()) {
            return List.of();
        }
        try {
            return objectMapper.readValue(jsonArray,
                objectMapper.getTypeFactory().constructCollectionType(List.class, String.class));
        } catch (JsonProcessingException e) {
            log.warn("Failed to parse JSON array: {}", jsonArray, e);
            return List.of();
        }
    }

    /**
     * Convert List to JSON array string
     */
    private String toJsonArray(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(list);
        } catch (JsonProcessingException e) {
            log.warn("Failed to convert list to JSON: {}", list, e);
            return null;
        }
    }
}
