
package com.assetflow.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.assetflow.repository.AssetAssignmentRepository;
import com.assetflow.repository.AssetRepository;
import com.assetflow.repository.EmployeeRepository;

@Controller
public class DashboardController {

    private final EmployeeRepository employeeRepository;
    private final AssetRepository assetRepository;
    private final AssetAssignmentRepository assignmentRepository;

    public DashboardController(
            EmployeeRepository employeeRepository,
            AssetRepository assetRepository,
            AssetAssignmentRepository assignmentRepository) {

        this.employeeRepository = employeeRepository;
        this.assetRepository = assetRepository;
        this.assignmentRepository = assignmentRepository;
    }

    @GetMapping("/")
    public String showDashboard(Model model) {

        model.addAttribute("totalEmployees",
                employeeRepository.count());

        model.addAttribute("totalAssets",
                assetRepository.count());

        model.addAttribute("availableAssets",
                assetRepository.countByStatus("Available"));

        model.addAttribute("assignedAssets",
                assetRepository.countByStatus("Assigned"));

        model.addAttribute("maintenanceAssets",
                assetRepository.countByStatus("Under Maintenance"));

        model.addAttribute("activeAssignments",
                assignmentRepository.countByAssignmentStatus("Assigned"));

        return "dashboard";
    }
}
