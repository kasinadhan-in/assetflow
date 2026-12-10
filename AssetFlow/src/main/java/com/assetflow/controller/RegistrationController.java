
package com.assetflow.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.assetflow.entity.Employee;
import com.assetflow.entity.User;
import com.assetflow.repository.EmployeeRepository;
import com.assetflow.repository.UserRepository;

@Controller
public class RegistrationController {

    private final UserRepository userRepository;
    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationController(
            UserRepository userRepository,
            EmployeeRepository employeeRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/register")
    public String showRegistrationPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerEmployee(
            @RequestParam String employeeCode,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            Model model,
            RedirectAttributes redirectAttributes) {

        Employee employee = employeeRepository.findAll().stream()
                .filter(e -> e.getEmployeeCode().equalsIgnoreCase(employeeCode.trim()))
                .findFirst()
                .orElse(null);

        if (employee == null) {
            model.addAttribute("error", "Employee Code not found.");
            return "register";
        }

        if (userRepository.findByEmployee_Id(employee.getId()).isPresent()
                || userRepository.existsByUsername(employee.getEmployeeCode())) {

            model.addAttribute("error",
                    "An account already exists for this Employee Code.");

            return "register";
        }

        if (password == null || password.length() < 8) {
            model.addAttribute("error", "Password must contain at least 8 characters.");
            return "register";
        }

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Passwords do not match.");
            return "register";
        }

        User user = new User();
        user.setUsername(employee.getEmployeeCode());
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("EMPLOYEE");
        user.setEnabled(true);
        user.setEmployee(employee);

        userRepository.save(user);

        redirectAttributes.addFlashAttribute(
                "success", "Account created successfully. Please log in.");

        return "redirect:/login";
    }
}
