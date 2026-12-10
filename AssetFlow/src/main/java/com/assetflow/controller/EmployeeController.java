
package com.assetflow.controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import com.assetflow.entity.Employee;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.assetflow.service.EmployeeService;

@Controller
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Display employee list
    @GetMapping("/employees")
    public String listEmployees(Model model) {

        model.addAttribute("employees",
                employeeService.getAllEmployees());

        return "employees/list";
    }
    
 // Display add employee form
    @GetMapping("/employees/new")
    public String showEmployeeForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "employees/form";
    }

    // Save employee
    @PostMapping("/employees/save")
    public String saveEmployee(@ModelAttribute Employee employee, Model model) {
        try {
            employeeService.saveEmployee(employee);
            return "redirect:/employees";
        } catch (IllegalArgumentException e) {
            model.addAttribute("employee", employee);
            model.addAttribute("error", e.getMessage());
            return "employees/form";
        }
    }

	@GetMapping("/employees/edit/{id}")
	public String editEmployee(@PathVariable Long id, Model model) {
	
	    Employee employee = employeeService.getEmployeeById(id);
	
	    if (employee == null) {
	        return "redirect:/employees";
	    }
	
	    model.addAttribute("employee", employee);
	
	    return "employees/form";
	}

	@PostMapping("/employees/update")
	public String updateEmployee(@ModelAttribute Employee employee, Model model) {
	    try {
	        employeeService.saveEmployee(employee);
	        return "redirect:/employees";
	    } catch (IllegalArgumentException e) {
	        model.addAttribute("employee", employee);
	        model.addAttribute("error", e.getMessage());
	        return "employees/form";
	    }
	}
	@GetMapping("/employees/delete/{id}")
	public String deleteEmployee(@PathVariable Long id) {
	    employeeService.deleteEmployee(id);
	    return "redirect:/employees";
	}


}
