package com.example.demo.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Order {
    private Integer orderId;
    private Customer customer;
    private Employee employee;
    private OrderStatus status = OrderStatus.PENDING;
    private Priority priority = Priority.REGULAR;
    private double priorityFee;
    private LocalDateTime createdAt;
    private List<OrderItem> items = new ArrayList<>();

    public Order() {}

    //getters
    public Integer getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public Employee getEmployee() { return employee; }
    public OrderStatus getStatus() { return status; }
    public Priority getPriority() { return priority; }
    public double getPriorityFee() { return priorityFee; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<OrderItem> getItems() { return items; }

    //setters
    public void setOrderId(Integer orderId) { this.orderId = orderId; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public void setEmployee(Employee employee) { this.employee = employee; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public void setPriority(Priority priority) { this.priority = priority; }
    public void setPriorityFee(double priorityFee) { this.priorityFee = priorityFee; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setItems(List<OrderItem> items) { this.items = items; }

    public void addItem(OrderItem item) {
        if (item != null) {
            items.add(item);
        }
    }

    public double getItemsTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total = total + item.getSubtotal();
        }
        return total;
    }

    public double getTotal() {
        return getItemsTotal() + priorityFee;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Order other)) return false;
        return orderId != null && orderId.equals(other.orderId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(orderId);
    }

    @Override
    public String toString() {
        return "Order: id=" + orderId + ", status=" + status + ", priority=" + priority + ", total=" + getTotal();
    }
}