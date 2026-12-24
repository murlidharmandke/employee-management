package com.murlidhar.employeemanagement.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.murlidhar.employeemanagement.model.Employee;

@Service
public class EmployeeService {
    public List<Employee> getEmployees() {
        return List.of(new Employee(1L, "John Doe", "john.doe@example.com", 50000.0));
    }
}
