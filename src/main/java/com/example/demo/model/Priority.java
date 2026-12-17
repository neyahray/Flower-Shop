package com.example.demo.model;

public enum Priority {
    REGULAR(0.0),
    URGENT(5.0);

    private final double fee;

    Priority(double fee) {
        this.fee = fee;
    }

    public double getFee() {
        return fee;
    }
}
