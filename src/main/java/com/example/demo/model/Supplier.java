package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Supplier {
    private Integer supplierId;
    private String companyName;
    private List<Flower> flowers = new ArrayList<>();

    public Supplier() {}

    public Supplier(Integer supplierId, String companyName) {
        this.supplierId = supplierId;
        this.companyName = companyName;
    }

    //getters
    public Integer getSupplierId() { return supplierId; }
    public String getCompanyName() { return companyName; }
    public List<Flower> getFlowers() { return flowers; }

    //setters
    public void setSupplierId(Integer supplierId) { this.supplierId = supplierId; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public void setFlowers(List<Flower> flowers) { this.flowers = flowers; }

    public void addFlower(Flower flower) {
        if (flower != null && !flowers.contains(flower)) {
            flowers.add(flower);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Supplier other)) return false;
        return supplierId != null && supplierId.equals(other.supplierId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(supplierId);
    }

    @Override
    public String toString() {
        return "Supplier: id=" + supplierId + ", company='" + companyName;
    }
}