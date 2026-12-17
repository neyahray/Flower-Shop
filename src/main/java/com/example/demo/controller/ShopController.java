package com.example.demo.controller;

import com.example.demo.service.CartService;
import com.example.demo.service.FlowerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/shop")
public class ShopController {
    private final FlowerService flowerService;
    private final CartService cartService;

    public ShopController(FlowerService flowerService, CartService cartService) {
        this.flowerService = flowerService;
        this.cartService = cartService;
    }

    @GetMapping
    public String showCatalog(@RequestParam(value = "category", required = false) String category,
                              @RequestParam(value = "color", required = false) String color,
                              Model model) {
        model.addAttribute("flowers", flowerService.searchFlowers(category, color));
        model.addAttribute("categories", flowerService.getAllCategories());
        model.addAttribute("colors", flowerService.getAllColors());
        model.addAttribute("category", category);
        model.addAttribute("color", color);
        model.addAttribute("cartItems", cartService.getQuantities());
        return "shop";
    }
}