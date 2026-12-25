package com.murlidhar.employeemanagement.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

import com.murlidhar.employeemanagement.model.Employee;
import com.murlidhar.employeemanagement.repository.EmployeeRepository;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee Not found"));
    }

    public Employee addEmployee(Employee employee) {
        employee.setId(null);
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee employee) {
        Employee existingEmployee = getEmployeeById(id);
        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setSalary(employee.getSalary());
        return employeeRepository.save(existingEmployee);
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
        return employeeRepository.save(employee);
    }

    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        employeeRepository.delete(employee);
    }
}
