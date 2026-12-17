package com.example.demo.controller;

import com.example.demo.service.EmployeeService;
import com.example.demo.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/orders")
public class AdminOrderController {
    private final OrderService orderService;
    private final EmployeeService employeeService;

    public AdminOrderController(OrderService orderService, EmployeeService employeeService) {
        this.orderService = orderService;
        this.employeeService = employeeService;
    }

    @GetMapping
    public String showOrderList(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "orders";
    }

    @PostMapping("/{id}/assign")
    public String assignEmployee(@PathVariable("id") Integer orderId, @RequestParam(value = "employeeId", required = false) Integer employeeId) {
        orderService.assignEmployee(orderId, employeeId);
        return "redirect:/admin/orders";
    }

    @PostMapping("/{id}/complete")
    public String complete(@PathVariable("id") Integer orderId) {
        orderService.complete(orderId);
        return "redirect:/admin/orders";
    }

    @PostMapping("/{id}/cancel")
    public String cancel(@PathVariable("id") Integer orderId) {
        orderService.cancel(orderId);
        return "redirect:/admin/orders";
    }
}
