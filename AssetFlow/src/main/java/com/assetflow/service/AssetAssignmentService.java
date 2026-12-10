
package com.assetflow.service;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.assetflow.entity.Asset;
import com.assetflow.entity.AssetAssignment;
import com.assetflow.entity.Employee;
import com.assetflow.repository.AssetAssignmentRepository;
import com.assetflow.repository.AssetRepository;
import com.assetflow.repository.EmployeeRepository;

@Service
public class AssetAssignmentService {

    private final AssetAssignmentRepository assignmentRepository;
    private final AssetRepository assetRepository;
    private final EmployeeRepository employeeRepository;

    public AssetAssignmentService(
            AssetAssignmentRepository assignmentRepository,
            AssetRepository assetRepository,
            EmployeeRepository employeeRepository) {

        this.assignmentRepository = assignmentRepository;
        this.assetRepository = assetRepository;
        this.employeeRepository = employeeRepository;
    }

    // Get all assignment records
    public List<AssetAssignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    // Get assignment history for a specific asset
    public List<AssetAssignment> getAssignmentsByAsset(Long assetId) {
        return assignmentRepository.findByAssetId(assetId);
    }

    // Assign an asset to an employee
    @Transactional
    public void assignAsset(Long assetId, Long employeeId) {

        Asset asset = assetRepository.findById(assetId)
                .orElseThrow(() -> new NoSuchElementException("Asset not found"));

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new NoSuchElementException("Employee not found"));

        if (!"Available".equalsIgnoreCase(asset.getStatus())) {
            throw new IllegalStateException("Asset is not available");
        }

        AssetAssignment assignment = new AssetAssignment();
        assignment.setAsset(asset);
        assignment.setEmployee(employee);
        assignment.setAssignedDate(LocalDate.now());
        assignment.setAssignmentStatus("Assigned");

        assignmentRepository.save(assignment);

        asset.setStatus("Assigned");
        assetRepository.save(asset);
    }

    // Return an assigned asset with return details
    @Transactional
    public void returnAsset(
            Long assignmentId,
            String returnCondition,
            String accessoriesReceived,
            String returnRemarks) {

        AssetAssignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() ->
                        new NoSuchElementException("Assignment not found"));

        if (!"Assigned".equalsIgnoreCase(assignment.getAssignmentStatus())) {
            throw new IllegalStateException(
                    "This asset has already been returned");
        }

        if (returnCondition == null ||
                !List.of("Good", "Damaged", "Needs Repair").contains(returnCondition)) {
            throw new IllegalArgumentException(
                    "Please select a valid return condition");
        }

        assignment.setReturnDate(LocalDate.now());
        assignment.setAssignmentStatus("Returned");
        assignment.setReturnCondition(returnCondition);
        assignment.setAccessoriesReceived(accessoriesReceived);
        assignment.setReturnRemarks(returnRemarks);

        assignmentRepository.save(assignment);

        Asset asset = assignment.getAsset();

        if ("Good".equals(returnCondition)) {
            asset.setStatus("Available");
        } else {
            asset.setStatus("Under Maintenance");
        }

        assetRepository.save(asset);
    }

    // Backward-compatible method for existing calls
    @Transactional
    public void returnAsset(Long assignmentId) {
        returnAsset(assignmentId, "Good", "", "");
    }
}
