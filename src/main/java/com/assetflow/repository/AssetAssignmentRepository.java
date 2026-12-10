
package com.assetflow.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.assetflow.entity.AssetAssignment;
import com.assetflow.entity.Employee;

@Repository
public interface AssetAssignmentRepository
        extends JpaRepository<AssetAssignment, Long> {

    long countByAssignmentStatus(String assignmentStatus);

    List<AssetAssignment> findByAssetId(Long assetId);

    List<AssetAssignment> findByEmployee(Employee employee);
}
