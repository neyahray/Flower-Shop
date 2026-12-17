package com.example.demo.repository;

import com.example.demo.model.Customer;
import java.util.List;

public interface CustomerRepository {
    List<Customer> findAll();
    Customer findById(Integer id);
    Customer findByPhone(String phone);
    Integer save(Customer customer);
}