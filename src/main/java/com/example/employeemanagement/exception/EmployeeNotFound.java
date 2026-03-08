package com.example.employeemanagement.exception;

public class EmployeeNotFound  extends RuntimeException {
    public EmployeeNotFound(String message) {
        super(message);
    }
}
