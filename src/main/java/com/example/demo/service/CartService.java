package com.example.demo.service;

import com.example.demo.exception.FlowerNotFoundException;
import com.example.demo.exception.InsufficientStockException;
import com.example.demo.exception.InvalidCartException;
import com.example.demo.model.Cart;
import com.example.demo.model.CartLine;
import com.example.demo.model.Flower;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class CartService {
    private final Cart cart;
    private final FlowerService flowerService;

    public CartService(Cart cart, FlowerService flowerService) {
        this.cart = cart;
        this.flowerService = flowerService;
    }

    public void addToCart(Integer flowerId, int quantity) {
        if (quantity <= 0) {
            throw new InvalidCartException("Quantity must be greater than 0");
        }
        Flower flower = flowerService.getFlowerById(flowerId);
        int newQuantity = cart.getQuantity(flowerId) + quantity;
        checkStock(flower, newQuantity);
        cart.setQuantity(flowerId, newQuantity);
    }

    public void updateQuantity(Integer flowerId, int quantity) {
        if (quantity <= 0) {
            cart.remove(flowerId);
            return;
        }
        Flower flower = flowerService.getFlowerById(flowerId);
        checkStock(flower, quantity);
        cart.setQuantity(flowerId, quantity);
    }

    public void removeFromCart(Integer flowerId) {
        cart.remove(flowerId);
    }

    public List<CartLine> getLines() {
        List<CartLine> lines = new ArrayList<>();
        List<Integer> ids = new ArrayList<>(cart.getItems().keySet());
        for (Integer id : ids) {
            try {
                Flower flower = flowerService.getFlowerById(id);
                lines.add(new CartLine(flower, cart.getQuantity(id)));
            } catch (FlowerNotFoundException e) {
                cart.remove(id);
            }
        }
        return lines;
    }

    public double calculateTotal(List<CartLine> lines) {
        double total = 0;
        for (CartLine line : lines) {
            total = total + line.getSubtotal();
        }
        return total;
    }

    public int getTotalCount() {
        return cart.getTotalCount();
    }

    public void clear() {
        cart.clear();
    }

    private void checkStock(Flower flower, int wanted) {
        if (wanted > flower.getStockQuantity()) {
            throw new InsufficientStockException(flower.getName(), flower.getStockQuantity());
        }
    }

    public void decreaseQuantity(Integer flowerId) {
        int current = cart.getQuantity(flowerId);
        if (current <= 1) {
            cart.remove(flowerId);
        } else {
            cart.setQuantity(flowerId, current - 1);
        }
    }

    public Map<Integer, Integer> getQuantities() {
        return cart.getItems();
    }
}