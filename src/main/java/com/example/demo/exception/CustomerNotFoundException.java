package com.example.demo.exception;

public class CustomerNotFoundException extends ShopException {
    public CustomerNotFoundException(Integer id) {
        super("Customer with id " + id + " not found");
    }
}