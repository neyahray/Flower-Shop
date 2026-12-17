package com.example.demo.exception;

public class FlowerNotFoundException extends ShopException {
    public FlowerNotFoundException(Integer id) {
        super("Flower with id " + id + " not found");
    }
}