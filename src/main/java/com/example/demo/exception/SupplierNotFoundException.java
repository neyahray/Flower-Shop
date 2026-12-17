package com.example.demo.exception;

public class SupplierNotFoundException extends ShopException {
    public SupplierNotFoundException(Integer id) {
        super("Supplier with id " + id + " not found");
    }
}
