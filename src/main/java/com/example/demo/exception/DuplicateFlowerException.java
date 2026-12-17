package com.example.demo.exception;

public class DuplicateFlowerException extends ShopException {
    public DuplicateFlowerException(String name) {
        super("Flower with name '" + name + "' already exists");
    }
}