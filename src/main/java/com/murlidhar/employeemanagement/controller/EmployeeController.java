package com.murlidhar.employeemanagement.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.murlidhar.employeemanagement.common.ApiResponse;
import com.murlidhar.employeemanagement.dto.CreateEmployeeRequest;
import com.murlidhar.employeemanagement.model.Employee;
import com.murlidhar.employeemanagement.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ApiResponse<List<Employee>> getEmployees() {
        return new ApiResponse<>(employeeService.getEmployees(), "Employees retrieved successfully");
    }

    @GetMapping("/{id}")
    public ApiResponse<Employee> getEmployee(@PathVariable Long id) {
        return new ApiResponse<>(employeeService.getEmployeeById(id), "Employee retrieved successfully");
    }

    @PostMapping
    public ApiResponse<Employee> addEmployee(@Valid @RequestBody CreateEmployeeRequest request) {
        Employee employee = new Employee();
        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setSalary(request.getSalary());
        return new ApiResponse<>(
                employeeService.addEmployee(employee),
                "Employee added successfully");
    }

    @PutMapping("/{id}")
    public ApiResponse<Employee> updateEmployee(@PathVariable Long id,
            @Valid @RequestBody CreateEmployeeRequest request) {
        Employee employee = new Employee();
        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setSalary(request.getSalary());
        return new ApiResponse<>(
                employeeService.updateEmployee(id, employee),
                "Employee updated successfully");
    }

    @PatchMapping("/{id}")
    public ApiResponse<Employee> patchEmployee(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        return new ApiResponse<>(employeeService.patchEmployee(id, updates), "Employee updated successfully");
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return new ApiResponse<>(null, "Employee deleted successfully");
    }
}
