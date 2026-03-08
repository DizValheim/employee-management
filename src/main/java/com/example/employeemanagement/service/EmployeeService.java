package com.example.employeemanagement.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employeemanagement.exception.EmployeeNotFound;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepo;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepo employeeRepo;

    public Employee createEmployee(Employee employee) {
        return employeeRepo.save(employee);
    }

    public Page<Employee> getAllEmployees(Pageable pageable) {
        return employeeRepo.findAll(pageable);
    }

    public Employee getEmployeeById(Long id) {
        return employeeRepo.findById(id).orElseThrow(() -> new EmployeeNotFound("Employee not found with id: " + id));
    }

    public Employee updateEmployee(Long id, Employee employeeDetails) {
        Employee employee = employeeRepo.findById(id).orElseThrow(() -> new EmployeeNotFound("Employee not found with id: " + id));
        if (employee != null) {
            employee.setName(employeeDetails.getName());
            employee.setEmail(employeeDetails.getEmail());
            employee.setDepartment(employeeDetails.getDepartment());
            employee.setSalary(employeeDetails.getSalary());
            employee.setDesignation(employeeDetails.getDesignation());
            return employeeRepo.save(employee);
        }
        return null;
    }

    public void deleteEmployee(Long id) {
        Employee employee = employeeRepo.findById(id).orElseThrow(() -> new EmployeeNotFound("Employee not found with id: " + id));
        employeeRepo.delete(employee);
    }

}
