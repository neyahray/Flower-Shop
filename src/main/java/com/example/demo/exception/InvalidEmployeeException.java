package com.example.demo.exception;

public class InvalidEmployeeException extends ShopException{
    public InvalidEmployeeException(String message) {
        super(message);
    }
}
