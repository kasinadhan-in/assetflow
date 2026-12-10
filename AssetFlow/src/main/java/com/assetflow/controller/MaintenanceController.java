
package com.assetflow.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.assetflow.entity.Maintenance;
import com.assetflow.service.AssetService;
import com.assetflow.service.MaintenanceService;

@Controller
@RequestMapping("/maintenance")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;
    private final AssetService assetService;

    public MaintenanceController(
            MaintenanceService maintenanceService,
            AssetService assetService) {

        this.maintenanceService = maintenanceService;
        this.assetService = assetService;
    }

    @GetMapping
    public String listMaintenance(Model model) {

        model.addAttribute("maintenanceRecords",
                maintenanceService.getAllMaintenanceRecords());

        return "maintenance/list";
    }

    @GetMapping("/new")
    public String showMaintenanceForm(Model model) {

        model.addAttribute("maintenance", new Maintenance());
        model.addAttribute("assets", assetService.getAllAssets());

        return "maintenance/form";
    }

    @PostMapping("/save")
    public String saveMaintenance(Maintenance maintenance) {

        maintenanceService.saveMaintenance(maintenance);

        return "redirect:/maintenance";
    }

    @GetMapping("/update-status")
    public String updateMaintenanceStatus(
            @RequestParam Long id,
            @RequestParam String status) {

        maintenanceService.updateMaintenanceStatus(id, status);

        return "redirect:/maintenance";
    }

    @GetMapping("/delete/{id}")
    public String deleteMaintenance(
            @org.springframework.web.bind.annotation.PathVariable Long id) {

        maintenanceService.deleteMaintenance(id);

        return "redirect:/maintenance";
    }
}
