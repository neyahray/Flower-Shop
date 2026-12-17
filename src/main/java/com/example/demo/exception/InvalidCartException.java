package com.example.demo.exception;

public class InvalidCartException extends ShopException {
    public InvalidCartException(String message) {
        super(message);
    }
}