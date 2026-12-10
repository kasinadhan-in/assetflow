
package com.assetflow.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.assetflow.entity.User;
import com.assetflow.entity.AssetAssignment;
import com.assetflow.repository.AssetAssignmentRepository;
import com.assetflow.repository.UserRepository;

@Controller
public class EmployeeDashboardController {

    private final UserRepository userRepository;
    private final AssetAssignmentRepository assignmentRepository;

    public EmployeeDashboardController(
            UserRepository userRepository,
            AssetAssignmentRepository assignmentRepository) {
        this.userRepository = userRepository;
        this.assignmentRepository = assignmentRepository;
    }

    @GetMapping("/employee/dashboard")
    public String employeeDashboard(Authentication authentication, Model model) {

        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (user.getEmployee() == null) {
            throw new IllegalStateException(
                    "No employee profile is linked to this account.");
        }

        List<AssetAssignment> assignments =
                assignmentRepository.findByEmployee(user.getEmployee());

        model.addAttribute("employee", user.getEmployee());
        model.addAttribute("assignments", assignments);

        return "employee/dashboard";
    }
}
