package com.example.demo.model;

public class CartLine {
    private final Flower flower;
    private final int quantity;

    public CartLine(Flower flower, int quantity) {
        this.flower = flower;
        this.quantity = quantity;
    }

    //getters
    public Flower getFlower() { return flower; }
    public int getQuantity() { return quantity; }

    public double getSubtotal() {
        return flower.getPrice() * quantity;
    }
}