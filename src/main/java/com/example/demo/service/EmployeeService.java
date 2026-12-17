package com.example.demo.service;

import com.example.demo.exception.EmployeeNotFoundException;
import com.example.demo.exception.InvalidEmployeeException;
import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Integer id) {
        Employee employee = employeeRepository.findById(id);
        if (employee == null) {
            throw new EmployeeNotFoundException(id);
        }
        return employee;
    }

    public void addEmployee(Employee employee) {
        validate(employee);
        employeeRepository.save(employee);
    }

    public void updateEmployee(Integer id, Employee employee) {
        validate(employee);
        if (employeeRepository.update(id, employee) == 0) {
            throw new EmployeeNotFoundException(id);
        }
    }

    public void deleteEmployee(Integer id) {
        if (employeeRepository.deleteById(id) == 0) {
            throw new EmployeeNotFoundException(id);
        }
    }

    private void validate(Employee employee) {
        if (employee.getName() == null || employee.getName().isBlank()) {
            throw new InvalidEmployeeException("Name must not be empty");
        }
        if (employee.getPosition() == null || employee.getPosition().isBlank()) {
            throw new InvalidEmployeeException("Position must not be empty");
        }
    }
}
