package com.example.demo.repository;

import com.example.demo.model.Customer;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class JdbcCustomerRepository implements CustomerRepository {
    private static final String sql = "SELECT customer_id AS customerId, customer_name AS name, phone FROM customers";

    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Customer> rowMapper = new BeanPropertyRowMapper<>(Customer.class);

    public JdbcCustomerRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Customer> findAll() {
        return jdbcTemplate.query(sql + " ORDER BY customer_id", rowMapper);
    }

    @Override
    public Customer findById(Integer id) {
        List<Customer> customers = jdbcTemplate.query(sql + " WHERE customer_id = ?", rowMapper, id);
        if (customers.isEmpty()) {
            return null;
        }
        return customers.get(0);
    }

    @Override
    public Customer findByPhone(String phone) {
        List<Customer> customers = jdbcTemplate.query(sql + " WHERE phone = ?", rowMapper, phone);
        if (customers.isEmpty()) {
            return null;
        }
        return customers.get(0);
    }

    @Override
    public Integer save(Customer customer) {
        return jdbcTemplate.queryForObject("INSERT INTO customers (customer_name, phone) VALUES (?, ?) RETURNING customer_id", Integer.class, customer.getName(), customer.getPhone());
    }
}