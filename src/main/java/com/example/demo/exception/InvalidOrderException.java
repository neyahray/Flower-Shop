package com.example.demo.exception;

public class InvalidOrderException extends ShopException {
    public InvalidOrderException(String message) {
        super(message);
    }
}