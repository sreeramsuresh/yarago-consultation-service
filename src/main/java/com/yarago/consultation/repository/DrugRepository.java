package com.yarago.consultation.repository;

import com.yarago.consultation.entity.Drug;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Drug entity
 */
@Repository
public interface DrugRepository extends JpaRepository<Drug, Long> {

    /**
     * Find drug by drug code
     */
    Optional<Drug> findByDrugCode(String drugCode);

    /**
     * Find all active drugs
     */
    List<Drug> findByIsActiveTrueOrderBySortOrder();

    /**
     * Find drugs by category
     */
    List<Drug> findByCategoryAndIsActiveTrueOrderBySortOrder(String category);

    /**
     * Find drugs by drug type
     */
    List<Drug> findByDrugTypeAndIsActiveTrueOrderBySortOrder(String drugType);

    /**
     * Find drugs by category and drug type
     */
    List<Drug> findByCategoryAndDrugTypeAndIsActiveTrueOrderBySortOrder(String category, String drugType);

    /**
     * Search drugs by name or generic name (case-insensitive)
     */
    @Query("SELECT d FROM Drug d WHERE " +
           "(LOWER(CAST(d.drugName AS string)) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(CAST(d.genericName AS string)) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(CAST(d.brandName AS string)) LIKE LOWER(CONCAT('%', :search, '%'))) " +
           "AND d.isActive = true " +
           "ORDER BY d.sortOrder")
    List<Drug> searchByName(@Param("search") String search);

    /**
     * Search drugs with filters using native SQL to avoid bytea conversion issues
     */
    @Query(value = "SELECT * FROM drugs d WHERE " +
           "(:category IS NULL OR d.category = :category) AND " +
           "(:drugType IS NULL OR d.drug_type = :drugType) AND " +
           "(:search IS NULL OR " +
           "LOWER(CAST(d.drug_name AS VARCHAR)) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(CAST(d.generic_name AS VARCHAR)) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(CAST(d.brand_name AS VARCHAR)) LIKE LOWER(CONCAT('%', :search, '%'))) AND " +
           "(:isActive IS NULL OR d.is_active = :isActive) " +
           "ORDER BY d.sort_order",
           nativeQuery = true)
    List<Drug> searchDrugs(
        @Param("category") String category,
        @Param("drugType") String drugType,
        @Param("search") String search,
        @Param("isActive") Boolean isActive
    );

    /**
     * Find all distinct categories
     */
    @Query("SELECT DISTINCT d.category FROM Drug d WHERE d.isActive = true ORDER BY d.category")
    List<String> findDistinctCategories();

    /**
     * Find all distinct drug types
     */
    @Query("SELECT DISTINCT d.drugType FROM Drug d WHERE d.isActive = true ORDER BY d.drugType")
    List<String> findDistinctDrugTypes();

    /**
     * Check if drug code exists
     */
    boolean existsByDrugCode(String drugCode);

    /**
     * Count active drugs by category
     */
    long countByCategoryAndIsActiveTrue(String category);
}
