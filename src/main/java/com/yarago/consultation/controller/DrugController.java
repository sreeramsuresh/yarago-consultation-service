package com.yarago.consultation.controller;

import com.yarago.common.dto.ApiResponse;
import com.yarago.consultation.dto.DrugDTO;
import com.yarago.consultation.service.DrugService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Drug/Medication Master Data Management
 */
@RestController
@RequestMapping("/api/v1/drugs")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Drug Management", description = "APIs for managing drug/medication master data")
public class DrugController {

    private final DrugService drugService;

    @GetMapping
    @Operation(summary = "Get all drugs with optional filters",
               description = "Retrieve drugs with optional filters for category, type, search term, and active status")
    public ResponseEntity<ApiResponse<List<DrugDTO>>> getAllDrugs(
            @Parameter(description = "Drug category (e.g., ANTIBIOTIC, LUBRICANT)")
            @RequestParam(required = false) String category,

            @Parameter(description = "Drug type/form (e.g., EYE_DROPS, TABLET)")
            @RequestParam(required = false) String drugType,

            @Parameter(description = "Search term for drug name, generic name, or brand name")
            @RequestParam(required = false) String search,

            @Parameter(description = "Filter by active status (default: true)")
            @RequestParam(required = false, defaultValue = "true") Boolean isActive) {

        log.info("GET /api/v1/drugs - category: {}, drugType: {}, search: {}, isActive: {}",
                category, drugType, search, isActive);

        List<DrugDTO> drugs = drugService.getAllDrugs(category, drugType, search, isActive);
        return ResponseEntity.ok(
            ApiResponse.success("Drugs retrieved successfully", drugs)
        );
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get drug by ID")
    public ResponseEntity<ApiResponse<DrugDTO>> getDrugById(
            @Parameter(description = "Drug ID")
            @PathVariable Long id) {

        log.info("GET /api/v1/drugs/{}", id);
        DrugDTO drug = drugService.getDrugById(id);
        return ResponseEntity.ok(
            ApiResponse.success("Drug retrieved successfully", drug)
        );
    }

    @GetMapping("/code/{drugCode}")
    @Operation(summary = "Get drug by drug code")
    public ResponseEntity<ApiResponse<DrugDTO>> getDrugByCode(
            @Parameter(description = "Drug code")
            @PathVariable String drugCode) {

        log.info("GET /api/v1/drugs/code/{}", drugCode);
        DrugDTO drug = drugService.getDrugByCode(drugCode);
        return ResponseEntity.ok(
            ApiResponse.success("Drug retrieved successfully", drug)
        );
    }

    @GetMapping("/search")
    @Operation(summary = "Search drugs by name",
               description = "Search drugs by drug name, generic name, or brand name")
    public ResponseEntity<ApiResponse<List<DrugDTO>>> searchDrugsByName(
            @Parameter(description = "Search query", required = true)
            @RequestParam String query,

            @Parameter(description = "Category filter")
            @RequestParam(required = false) String category,

            @Parameter(description = "Maximum number of results (default: 20)")
            @RequestParam(required = false, defaultValue = "20") Integer limit) {

        log.info("GET /api/v1/drugs/search - query: {}, category: {}, limit: {}", query, category, limit);
        List<DrugDTO> drugs = drugService.searchDrugsByName(query);

        // Apply limit
        if (limit != null && limit > 0 && drugs.size() > limit) {
            drugs = drugs.subList(0, limit);
        }

        return ResponseEntity.ok(
            ApiResponse.success("Drugs found", drugs)
        );
    }

    @GetMapping("/categories")
    @Operation(summary = "Get all drug categories")
    public ResponseEntity<ApiResponse<List<String>>> getAllCategories() {
        log.info("GET /api/v1/drugs/categories");
        List<String> categories = drugService.getAllCategories();
        return ResponseEntity.ok(
            ApiResponse.success("Drug categories retrieved successfully", categories)
        );
    }

    @GetMapping("/types")
    @Operation(summary = "Get all drug types")
    public ResponseEntity<ApiResponse<List<String>>> getAllDrugTypes() {
        log.info("GET /api/v1/drugs/types");
        List<String> types = drugService.getAllDrugTypes();
        return ResponseEntity.ok(
            ApiResponse.success("Drug types retrieved successfully", types)
        );
    }

    @PostMapping
    @Operation(summary = "Create new drug")
    public ResponseEntity<ApiResponse<DrugDTO>> createDrug(
            @Valid @RequestBody DrugDTO drugDTO) {

        log.info("POST /api/v1/drugs - Creating drug: {}", drugDTO.getDrugCode());
        DrugDTO createdDrug = drugService.createDrug(drugDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(
            ApiResponse.success("Drug created successfully", createdDrug)
        );
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update existing drug")
    public ResponseEntity<ApiResponse<DrugDTO>> updateDrug(
            @Parameter(description = "Drug ID")
            @PathVariable Long id,

            @Valid @RequestBody DrugDTO drugDTO) {

        log.info("PUT /api/v1/drugs/{} - Updating drug", id);
        DrugDTO updatedDrug = drugService.updateDrug(id, drugDTO);
        return ResponseEntity.ok(
            ApiResponse.success("Drug updated successfully", updatedDrug)
        );
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete drug (soft delete)")
    public ResponseEntity<ApiResponse<Void>> deleteDrug(
            @Parameter(description = "Drug ID")
            @PathVariable Long id) {

        log.info("DELETE /api/v1/drugs/{}", id);
        drugService.deleteDrug(id);
        return ResponseEntity.ok(
            ApiResponse.success("Drug deleted successfully", null)
        );
    }
}
