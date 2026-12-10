
package com.assetflow.controller;

import java.util.NoSuchElementException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.assetflow.repository.AssetRepository;
import com.assetflow.repository.EmployeeRepository;
import com.assetflow.service.AssetAssignmentService;

import com.assetflow.entity.AssetAssignment;

@Controller
public class AssetAssignmentController {

    private final AssetAssignmentService assignmentService;
    private final AssetRepository assetRepository;
    private final EmployeeRepository employeeRepository;

    public AssetAssignmentController(
            AssetAssignmentService assignmentService,
            AssetRepository assetRepository,
            EmployeeRepository employeeRepository) {

        this.assignmentService = assignmentService;
        this.assetRepository = assetRepository;
        this.employeeRepository = employeeRepository;
    }

    // Display assignment list
    @GetMapping("/assignments")
    public String showAssignments(Model model) {

        model.addAttribute("assignments",
                assignmentService.getAllAssignments());

        return "assignments/list";
    }

    // Display assignment form
    @GetMapping("/assignments/new")
    public String showAssignmentForm(Model model) {

        model.addAttribute("assets", assetRepository.findAll());
        model.addAttribute("employees", employeeRepository.findAll());

        return "assignments/form";
    }

    // Process asset assignment
    @PostMapping("/assignments/save")
    public String saveAssignment(
            @RequestParam Long assetId,
            @RequestParam Long employeeId,
            RedirectAttributes redirectAttributes) {

        try {
            assignmentService.assignAsset(assetId, employeeId);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Asset assigned successfully!");

        } catch (IllegalStateException |
                 IllegalArgumentException |
                 NoSuchElementException e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage", e.getMessage());
        }

        return "redirect:/assignments";
    }

    // Display asset return form
    @GetMapping("/assignments/return/{id}")
    public String showReturnForm(
            @PathVariable Long id,
            Model model,
            RedirectAttributes redirectAttributes) {

        AssetAssignment assignment = assignmentService.getAllAssignments()
                .stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (assignment == null) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage", "Assignment not found!");

            return "redirect:/assignments";
        }

        if (!"Assigned".equalsIgnoreCase(
                assignment.getAssignmentStatus())) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage", "This asset has already been returned!");

            return "redirect:/assignments";
        }

        model.addAttribute("assignment", assignment);

        return "assignments/return-form";
    }

    // Process asset return
    @PostMapping("/assignments/return/{id}")
    public String returnAsset(
            @PathVariable Long id,
            @RequestParam String returnCondition,
            @RequestParam(required = false) String accessoriesReceived,
            @RequestParam(required = false) String returnRemarks,
            RedirectAttributes redirectAttributes) {

        try {
            assignmentService.returnAsset(
                    id,
                    returnCondition,
                    accessoriesReceived,
                    returnRemarks);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Asset returned successfully!");

        } catch (IllegalArgumentException |
                 IllegalStateException |
                 NoSuchElementException e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage", e.getMessage());
        }

        return "redirect:/assignments";
    }
}
