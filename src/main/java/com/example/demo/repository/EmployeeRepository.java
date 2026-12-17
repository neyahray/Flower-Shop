package com.example.demo.repository;
import com.example.demo.model.Employee;
import java.util.List;

public interface EmployeeRepository {
    List<Employee> findAll();
    Employee findById(Integer id);
    void save(Employee employee);
    int update(Integer id, Employee employee);
    int deleteById(Integer id);
}
