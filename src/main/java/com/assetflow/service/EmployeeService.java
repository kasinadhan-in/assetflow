package com.assetflow.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.assetflow.entity.Employee;
import com.assetflow.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Save employee with duplicate code validation
    public Employee saveEmployee(Employee employee) {

        String code = employee.getEmployeeCode().trim();

        boolean duplicate;

        if (employee.getId() == null) {
            duplicate = employeeRepository.existsByEmployeeCodeIgnoreCase(code);
        } else {
            duplicate = employeeRepository
                    .existsByEmployeeCodeIgnoreCaseAndIdNot(code, employee.getId());
        }

        if (duplicate) {
            throw new IllegalArgumentException("Employee Code already exists!");
        }

        employee.setEmployeeCode(code);

        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}