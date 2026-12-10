
package com.assetflow.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.assetflow.entity.Asset;

public interface AssetRepository extends JpaRepository<Asset, Long> {

    // Count assets by status (used in Dashboard)
    long countByStatus(String status);

    // Find the asset with the highest ID
    Asset findTopByOrderByIdDesc();

    // Search and filter assets
    @Query("""
            SELECT a FROM Asset a
            WHERE
                (:keyword IS NULL OR :keyword = ''
                OR LOWER(a.assetCode) LIKE LOWER(CONCAT('%', :keyword, '%'))
                OR LOWER(a.assetName) LIKE LOWER(CONCAT('%', :keyword, '%'))
                OR LOWER(a.category) LIKE LOWER(CONCAT('%', :keyword, '%')))
            AND
                (:category IS NULL OR :category = ''
                OR a.category = :category)
            AND
                (:status IS NULL OR :status = ''
                OR a.status = :status)
            ORDER BY a.id DESC
            """)
    List<Asset> searchAssets(
            @Param("keyword") String keyword,
            @Param("category") String category,
            @Param("status") String status
    );
}
