package com.example.demo.model;

import java.util.Objects;

public class Flower {
    private Integer flowerId;
    private String name;
    private String category;
    private String color;
    private Double stemSize;
    private double price;
    private int stockQuantity;
    private String imageUrl;

    public Flower() {}

    public Flower(Integer flowerId, String name, String category, String color, Double stemSize, double price, int stockQuantity) {
        this.flowerId = flowerId;
        this.name = name;
        this.category = category;
        this.color = color;
        this.stemSize = stemSize;
        setPrice(price);
        setStockQuantity(stockQuantity);
    }

    //getters
    public Integer getFlowerId() { return flowerId; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getColor() { return color; }
    public Double getStemSize() { return stemSize; }
    public double getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }
    public String getImageUrl() { return imageUrl; }

    //setters
    public void setFlowerId(Integer flowerId) { this.flowerId = flowerId; }
    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setColor(String color) { this.color = color; }
    public void setStemSize(Double stemSize) { this.stemSize = stemSize; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price can't be negative");
        }
        this.price = price;
    }

    public void setStockQuantity(int stockQuantity) {
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Stock quantity can't be negative");
        }
        this.stockQuantity = stockQuantity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Flower other)) return false;
        return flowerId != null && flowerId.equals(other.flowerId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(flowerId);
    }

    @Override
    public String toString() {
        return "Flower: id=" + flowerId + ", name='" + name + "', category='" + category + "', price=" + price + ", stock=" + stockQuantity;
    }
}