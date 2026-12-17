package com.example.demo.model;

import java.util.Objects;

public class Customer {
    private Integer customerId;
    private String name;
    private String phone;

    public Customer() {}

    public Customer(Integer customerId, String name, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
    }

    //getters
    public Integer getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    //setters
    public void setCustomerId(Integer customerId) { this.customerId = customerId; }
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer other)) return false;
        return customerId != null && customerId.equals(other.customerId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(customerId);
    }

    @Override
    public String toString() {
        return "Customer: id=" + customerId + ", name='" + name + "', phone='" + phone;
    }
}