package com.example.demo.exception;

public class OrderNotFoundException extends ShopException {
    public OrderNotFoundException(Integer id) {
        super("Order with id " + id + " not found");
    }
}