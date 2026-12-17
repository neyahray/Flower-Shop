package com.example.demo.controller;

import com.example.demo.model.CartLine;
import com.example.demo.service.CartService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public String showCart(Model model) {
        List<CartLine> lines = cartService.getLines();
        model.addAttribute("lines", lines);
        model.addAttribute("total", cartService.calculateTotal(lines));
        return "cart";
    }

    @PostMapping("/add")
    public String add(@RequestParam("flowerId") Integer flowerId,
                      @RequestParam(value = "quantity", defaultValue = "1") int quantity) {
        cartService.addToCart(flowerId, quantity);
        return "redirect:/shop";
    }

    @PostMapping("/update")
    public String update(@RequestParam("flowerId") Integer flowerId,
                         @RequestParam("quantity") int quantity) {
        cartService.updateQuantity(flowerId, quantity);
        return "redirect:/cart";
    }

    @PostMapping("/remove")
    public String remove(@RequestParam("flowerId") Integer flowerId) {
        cartService.removeFromCart(flowerId);
        return "redirect:/cart";
    }

    @PostMapping("/decrease")
    public String decrease(@RequestParam("flowerId") Integer flowerId) {
        cartService.decreaseQuantity(flowerId);
        return "redirect:/shop";
    }
}