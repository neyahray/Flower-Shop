package com.example.demo.model;

import java.util.Objects;

public class OrderItem {
    private Integer orderItemId;
    private Flower flower;
    private int quantity;
    private double unitPrice;

    public OrderItem() {}

    public OrderItem(Flower flower, int quantity, double unitPrice) {
        this.flower = flower;
        setQuantity(quantity);
        this.unitPrice = unitPrice;
    }

    //getters
    public Integer getOrderItemId() { return orderItemId; }
    public Flower getFlower() { return flower; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }

    //setters
    public void setOrderItemId(Integer orderItemId) { this.orderItemId = orderItemId; }
    public void setFlower(Flower flower) {
        if (flower == null) {
            throw new IllegalArgumentException("Flower must not be null");
        }
        this.flower = flower;
    }

    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return unitPrice * quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrderItem other)) return false;
        return orderItemId != null && orderItemId.equals(other.orderItemId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(orderItemId);
    }

    @Override
    public String toString() {
        String flowerName = flower.getName();
        if (flowerName == null) {
            flowerName = "unknown";
        }
        return "OrderItem: flower=" + flowerName + ", quantity=" + quantity + ", unitPrice=" + unitPrice;
    }
}