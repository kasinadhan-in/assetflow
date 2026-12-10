
package com.assetflow.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.assetflow.entity.Asset;
import com.assetflow.repository.AssetRepository;

@Service
public class AssetService {

    private final AssetRepository assetRepository;

    // Constructor injection
    public AssetService(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    // Save asset with automatic asset code generation
    public Asset saveAsset(Asset asset) {

        // Generate code only for new assets
        if (asset.getId() == null) {

            Asset lastAsset = assetRepository.findTopByOrderByIdDesc();

            int nextNumber = 1;

            if (lastAsset != null) {
                nextNumber = Integer.parseInt(
                        lastAsset.getAssetCode().substring(3)) + 1;
            }

            String newCode = String.format("AST%03d", nextNumber);

            asset.setAssetCode(newCode);
        }

        return assetRepository.save(asset);
    }

    // Get all assets
    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    // Get asset by ID
    public Asset getAssetById(Long id) {
        return assetRepository.findById(id).orElse(null);
    }

    // Delete asset
    public void deleteAsset(Long id) {
        assetRepository.deleteById(id);
    }

    // Search and filter assets
    public List<Asset> searchAssets(
            String keyword, String category, String status) {

        return assetRepository.searchAssets(keyword, category, status);
    }
}
