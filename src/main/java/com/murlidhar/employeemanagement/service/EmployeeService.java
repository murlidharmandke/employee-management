package com.murlidhar.employeemanagement.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.murlidhar.employeemanagement.model.Employee;

@Service
public class EmployeeService {
    private final List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
        employees.add(new Employee(1L, "John Doe", "john.doe@example.com", 50000.0));
        employees.add(new Employee(2L, "Jane Smith", "jane.smith@example.com", 60000.0));
        employees.add(new Employee(3L, "Alice Johnson", "alice.johnson@example.com", 55000.0));
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public Employee getEmployeeById(Long id) {
        return employees.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee Not found"));
    }

    public Employee addEmployee(Employee employee) {
        employees.add(employee);
        return employee;
    }

    public Employee updateEmployee(Long id, Employee employee) {
        Employee existingEmployee = getEmployeeById(id);
        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setSalary(employee.getSalary());
        return existingEmployee;
    }

    public Employee patchEmployee(Long id, Map<String, Object> updates) {
        Employee employee = getEmployeeById(id);

        if (updates.containsKey("name") && updates.get("name") != null) {
            employee.setName(updates.get("name").toString());
        }
        if (updates.containsKey("email") && updates.get("email") != null) {
            employee.setEmail(updates.get("email").toString());
        }
        if (updates.containsKey("salary") && updates.get("salary") instanceof Number salary) {
            employee.setSalary(salary.doubleValue());
        }
        return employee;
    }

    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        employees.remove(employee);
    }
}
