package com.example.demo.controller;

import com.example.demo.model.CartLine;
import com.example.demo.model.Order;
import com.example.demo.model.OrderStatus;
import com.example.demo.model.Priority;
import com.example.demo.service.CartService;
import com.example.demo.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
@RequestMapping("/order")
public class OrderController {
    private final OrderService orderService;
    private final CartService cartService;

    public OrderController(OrderService orderService, CartService cartService) {
        this.orderService = orderService;
        this.cartService = cartService;
    }

    @GetMapping("/checkout")
    public String showCheckout(Model model) {
        List<CartLine> lines = cartService.getLines();
        if (lines.isEmpty()) {
            return "redirect:/cart";
        }
        model.addAttribute("lines", lines);
        model.addAttribute("total", cartService.calculateTotal(lines));
        model.addAttribute("urgentFee", Priority.URGENT.getFee());
        return "checkout";
    }

    @PostMapping("/checkout")
    public String placeOrder(@RequestParam("name") String name,
                             @RequestParam("phone") String phone,
                             @RequestParam("priority") Priority priority) {
        Integer orderId = orderService.placeOrder(name, phone, priority);
        return "redirect:/order/" + orderId + "/payment";
    }

    @GetMapping("/{id}/payment")
    public String showPayment(@PathVariable("id") Integer id, Model model) {
        Order order = orderService.getOrderById(id);
        if (order.getStatus() != OrderStatus.PENDING) {
            return "redirect:/order/" + id;
        }
        model.addAttribute("order", order);
        return "payment";
    }

    @PostMapping("/{id}/pay")
    public String pay(@PathVariable("id") Integer id) {
        orderService.pay(id);
        return "redirect:/order/" + id;
    }

    @PostMapping("/{id}/fail")
    public String fail(@PathVariable("id") Integer id) {
        orderService.failPayment(id);
        return "redirect:/order/" + id;
    }

    @GetMapping("/{id}")
    public String showResult(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("order", orderService.getOrderById(id));
        return "order-result";
    }
}