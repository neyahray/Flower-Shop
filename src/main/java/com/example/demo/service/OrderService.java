package com.example.demo.service;

import com.example.demo.exception.InvalidCartException;
import com.example.demo.exception.InvalidOrderException;
import com.example.demo.exception.OrderNotFoundException;
import com.example.demo.model.*;
import com.example.demo.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final FlowerService flowerService;
    private final CustomerService customerService;
    private final CartService cartService;
    private final EmployeeService employeeService;

    public OrderService(OrderRepository orderRepository, FlowerService flowerService, CustomerService customerService, CartService cartService, EmployeeService employeeService) {
        this.orderRepository = orderRepository;
        this.flowerService = flowerService;
        this.customerService = customerService;
        this.cartService = cartService;
        this.employeeService = employeeService;
    }

    public Order getOrderById(Integer id) {
        Order order = orderRepository.findById(id);
        if (order == null) {
            throw new OrderNotFoundException(id);
        }
        return order;
    }

    @Transactional
    public Integer placeOrder(String name, String phone, Priority priority) {
        List<CartLine> lines = cartService.getLines();
        if (lines.isEmpty()) {
            throw new InvalidCartException("Your bouquet is empty");
        }
        Priority chosen = priority;
        if (chosen == null) {
            chosen = Priority.REGULAR;
        }
        Customer customer = customerService.findOrCreate(name, phone);
        Order order = new Order();
        order.setCustomer(customer);
        order.setPriority(chosen);
        order.setPriorityFee(chosen.getFee());
        order.setStatus(OrderStatus.PENDING);
        for (CartLine line : lines) {
            flowerService.decreaseStock(line.getFlower(), line.getQuantity());
            order.addItem(new OrderItem(line.getFlower(), line.getQuantity(), line.getFlower().getPrice()));
        }
        Integer orderId = orderRepository.save(order);
        for (OrderItem item : order.getItems()) {
            orderRepository.saveItem(orderId, item);
        }
        cartService.clear();
        return orderId;
    }

    @Transactional
    public void pay(Integer orderId) {
        Order order = getOrderById(orderId);
        if (order.getStatus() != OrderStatus.PENDING) {
            throw new InvalidOrderException("Order " + orderId + " can't be paid, current status: " + order.getStatus());
        }
        orderRepository.updateStatus(orderId, OrderStatus.CONFIRMED);
    }

    @Transactional
    public void failPayment(Integer orderId) {
        Order order = getOrderById(orderId);
        if (order.getStatus() != OrderStatus.PENDING) {
            throw new InvalidOrderException("Payment can't fail for order " + orderId + ", current status: " + order.getStatus());
        }
        orderRepository.updateStatus(orderId, OrderStatus.CANCELLED);
        for (OrderItem item : order.getItems()) {
            flowerService.increaseStock(item.getFlower().getFlowerId(), item.getQuantity());
        }
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Transactional
    public void assignEmployee(Integer orderId, Integer employeeId) {
        Order order = getOrderById(orderId);
        Employee employee = employeeService.getEmployeeById(employeeId);
        if (order.getStatus() != OrderStatus.CONFIRMED) {
            throw new InvalidOrderException("Employee can be assigned only to a confirmed order, current status: " + order.getStatus());
        }
        if (employeeId == null) {
            throw new InvalidOrderException("Please choose an employee");
        }
        orderRepository.assignEmployee(orderId, employeeId);
    }

    @Transactional
    public void complete(Integer orderId) {
        Order order = getOrderById(orderId);
        if (order.getStatus() != OrderStatus.CONFIRMED) {
            throw new InvalidOrderException("Order " + orderId + " can't be completed, current status: " + order.getStatus());
        }
        if (order.getEmployee() == null) {
            throw new InvalidOrderException("Assign an employee before completing order " + orderId);
        }
        orderRepository.updateStatus(orderId, OrderStatus.COMPLETED);
    }

    @Transactional
    public void cancel(Integer orderId) {
        Order order = getOrderById(orderId);
        if (order.getStatus().equals(OrderStatus.PENDING) || order.getStatus().equals(OrderStatus.CONFIRMED)) {
            orderRepository.updateStatus(orderId, OrderStatus.CANCELLED);
            for (OrderItem item : order.getItems()) {
                flowerService.increaseStock(item.getFlower().getFlowerId(), item.getQuantity());
            }
        } else {
            throw new InvalidOrderException("Order " + orderId + " can't be cancelled, current status: " + order.getStatus());
        }
    }

}