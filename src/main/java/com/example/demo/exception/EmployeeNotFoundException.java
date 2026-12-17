package com.example.demo.exception;

public class EmployeeNotFoundException extends ShopException {
    public EmployeeNotFoundException(Integer id) {
        super("Employee with id " + id + " bot found");
    }
}
