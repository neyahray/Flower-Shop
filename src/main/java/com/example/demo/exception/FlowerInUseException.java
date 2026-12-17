package com.example.demo.exception;

public class FlowerInUseException extends ShopException {
    public FlowerInUseException(Integer id) {
        super("Flower with id " + id + " is used in orders and can't be deleted");
    }
}