
package com.assetflow.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.assetflow.entity.Asset;
import com.assetflow.service.AssetService;
import com.assetflow.service.AssetAssignmentService;
import com.assetflow.service.MaintenanceService;

@Controller
@RequestMapping("/assets")
public class AssetController {

    private final AssetService assetService;
    private final AssetAssignmentService assetAssignmentService;
    private final MaintenanceService maintenanceService;

    public AssetController(
            AssetService assetService,
            AssetAssignmentService assetAssignmentService,
            MaintenanceService maintenanceService) {

        this.assetService = assetService;
        this.assetAssignmentService = assetAssignmentService;
        this.maintenanceService = maintenanceService;
    }

    // Display all assets with search and filters
    @GetMapping
    public String listAssets(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String status,
            Model model) {

        model.addAttribute("assets",
                assetService.searchAssets(keyword, category, status));

        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedStatus", status);

        return "assets/list";
    }

    // Show add asset form
    @GetMapping("/new")
    public String showAssetForm(Model model) {

        model.addAttribute("asset", new Asset());

        return "assets/form";
    }

    // Save new asset
    @PostMapping("/save")
    public String saveAsset(Asset asset) {

        assetService.saveAsset(asset);

        return "redirect:/assets";
    }

    // Show edit asset form
    @GetMapping("/edit/{id}")
    public String editAsset(
            @PathVariable Long id,
            Model model) {

        Asset asset = assetService.getAssetById(id);

        if (asset == null) {
            return "redirect:/assets";
        }

        model.addAttribute("asset", asset);

        return "assets/form";
    }

    // Update existing asset
    @PostMapping("/update")
    public String updateAsset(Asset asset) {

        assetService.saveAsset(asset);

        return "redirect:/assets";
    }

    // Delete asset
    @GetMapping("/delete/{id}")
    public String deleteAsset(@PathVariable Long id) {

        assetService.deleteAsset(id);

        return "redirect:/assets";
    }

    // View individual asset details and history
    @GetMapping("/details/{id}")
    public String viewAssetDetails(
            @PathVariable Long id,
            Model model) {

        Asset asset = assetService.getAssetById(id);

        if (asset == null) {
            return "redirect:/assets";
        }

        model.addAttribute("asset", asset);

        model.addAttribute("assignments",
                assetAssignmentService.getAssignmentsByAsset(id));

        model.addAttribute("maintenanceRecords",
                maintenanceService.getMaintenanceByAsset(id));

        return "assets/details";
    }
}
