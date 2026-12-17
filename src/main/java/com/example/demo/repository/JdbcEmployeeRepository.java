package com.example.demo.repository;

import com.example.demo.model.Employee;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcEmployeeRepository implements EmployeeRepository {
    private static final String sql = "SELECT employee_id AS employeeId, employee_name AS name, employee_position AS position FROM employees";

    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Employee> rowMapper = new BeanPropertyRowMapper<>(Employee.class);

    public JdbcEmployeeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Employee> findAll() {
        return jdbcTemplate.query(sql + " ORDER BY employee_id", rowMapper);
    }

    @Override
    public Employee findById(Integer id) {
        List<Employee> employees = jdbcTemplate.query(sql + " WHERE employee_id = ?", rowMapper, id);
        if (employees.isEmpty()) {
            return null;
        }
        return employees.get(0);
    }

    @Override
    public void save(Employee employee) {
        jdbcTemplate.update("INSERT INTO employees (employee_name, employee_position) VALUES (?, ?)", employee.getName(), employee.getPosition());
    }

    @Override
    public int update(Integer id, Employee employee) {
        return jdbcTemplate.update("UPDATE employees SET employee_name = ?, employee_position = ? WHERE employee_id = ?", employee.getName(), employee.getPosition(), id);
    }

    @Override
    public int deleteById(Integer id) {
        return jdbcTemplate.update("DELETE FROM employees WHERE employee_id = ?", id);
    }
}
