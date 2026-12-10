
package com.assetflow.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.assetflow.entity.Asset;
import com.assetflow.entity.Maintenance;
import com.assetflow.repository.AssetRepository;
import com.assetflow.repository.MaintenanceRepository;

@Service
public class MaintenanceService {

    private final MaintenanceRepository maintenanceRepository;
    private final AssetRepository assetRepository;

    public MaintenanceService(
            MaintenanceRepository maintenanceRepository,
            AssetRepository assetRepository) {

        this.maintenanceRepository = maintenanceRepository;
        this.assetRepository = assetRepository;
    }

    public List<Maintenance> getAllMaintenanceRecords() {
        return maintenanceRepository.findAll();
    }

    public Maintenance getMaintenanceById(Long id) {
        return maintenanceRepository.findById(id).orElse(null);
    }

    public List<Maintenance> getMaintenanceByAsset(Long assetId) {
        return maintenanceRepository.findByAssetId(assetId);
    }

    @Transactional
    public Maintenance saveMaintenance(Maintenance maintenance) {

        if (maintenance.getId() == null) {

            Asset asset = assetRepository.findById(
                    maintenance.getAsset().getId()
            ).orElseThrow(() ->
                    new IllegalArgumentException("Asset not found"));

            if ("Assigned".equalsIgnoreCase(asset.getStatus())) {
                throw new IllegalStateException(
                        "Return the asset before sending it for maintenance.");
            }

            if ("Under Maintenance".equalsIgnoreCase(asset.getStatus())) {
                throw new IllegalStateException(
                        "This asset is already under maintenance.");
            }

            maintenance.setAsset(asset);
            maintenance.setMaintenanceDate(LocalDate.now());
            maintenance.setMaintenanceStatus("Pending");

            asset.setStatus("Under Maintenance");
            assetRepository.save(asset);
        }

        return maintenanceRepository.save(maintenance);
    }

    @Transactional
    public Maintenance updateMaintenanceStatus(Long id, String status) {

        Maintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Maintenance record not found"));

        if ("Completed".equalsIgnoreCase(status)) {
            maintenance.setMaintenanceStatus("Completed");
            maintenance.setCompletionDate(LocalDate.now());

            Asset asset = maintenance.getAsset();
            asset.setStatus("Available");
            assetRepository.save(asset);

        } else if ("In Progress".equalsIgnoreCase(status)) {
            maintenance.setMaintenanceStatus("In Progress");

        } else if ("Pending".equalsIgnoreCase(status)) {
            maintenance.setMaintenanceStatus("Pending");

        } else {
            throw new IllegalArgumentException("Invalid maintenance status");
        }

        return maintenanceRepository.save(maintenance);
    }

    public void deleteMaintenance(Long id) {
        maintenanceRepository.deleteById(id);
    }
}
