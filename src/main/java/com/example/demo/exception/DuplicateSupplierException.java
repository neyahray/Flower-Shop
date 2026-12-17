package com.example.demo.exception;

public class DuplicateSupplierException extends ShopException {
    public DuplicateSupplierException(String name) {
        super("Supplier with name '" + name + "' already exists");
    }
}
