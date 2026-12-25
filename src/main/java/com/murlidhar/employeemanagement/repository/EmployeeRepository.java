package com.murlidhar.employeemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.murlidhar.employeemanagement.model.Employee;

/**
 * EmployeeRepository
 */
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    
}
