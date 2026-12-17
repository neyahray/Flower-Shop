package com.example.demo.service;

import com.example.demo.exception.CustomerNotFoundException;
import com.example.demo.exception.InvalidCustomerException;
import com.example.demo.model.Customer;
import com.example.demo.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Integer id) {
        Customer customer = customerRepository.findById(id);
        if (customer == null) {
            throw new CustomerNotFoundException(id);
        }
        return customer;
    }

    public Customer findOrCreate(String name, String phone) {
        if (name == null || name.isBlank()) {
            throw new InvalidCustomerException("Name must not be empty");
        }
        if (phone == null || phone.isBlank()) {
            throw new InvalidCustomerException("Phone must not be empty");
        }
        String cleanPhone = phone.replace(" ", "").replace("-", "");
        if (!cleanPhone.matches("\\+?[0-9]{7,15}")) {
            throw new InvalidCustomerException("Phone must contain 7-15 digits");
        }
        Customer existing = customerRepository.findByPhone(cleanPhone);
        if (existing != null) {
            return existing;
        }
        Customer customer = new Customer();
        customer.setName(name.trim());
        customer.setPhone(cleanPhone);
        Integer id = customerRepository.save(customer);
        customer.setCustomerId(id);
        return customer;
    }
}