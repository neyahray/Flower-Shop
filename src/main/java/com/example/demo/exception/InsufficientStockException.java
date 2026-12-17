package com.example.demo.exception;

public class InsufficientStockException extends ShopException {
    public InsufficientStockException(String flowerName, int available) {
        super("Not enough " + flowerName + " in stock, available: " + available);
    }
}