package com.example.demo.repository;

import com.example.demo.model.Order;
import com.example.demo.model.OrderItem;
import com.example.demo.model.OrderStatus;

import java.util.List;

public interface OrderRepository {
    Integer save(Order order);
    void saveItem(Integer orderId, OrderItem item);
    Order findById(Integer id);
    int updateStatus(Integer orderId, OrderStatus status);
    List<Order> findAll();
    int assignEmployee(Integer orderId, Integer employeeId);
}