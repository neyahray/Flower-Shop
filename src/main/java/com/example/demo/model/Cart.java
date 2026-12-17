package com.example.demo.model;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;
import java.io.Serializable;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

@Component
@SessionScope
public class Cart implements Serializable {
    private final Map<Integer, Integer> items = new LinkedHashMap<>();

    public Map<Integer, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }

    public int getQuantity(Integer flowerId) {
        Integer quantity = items.get(flowerId);
        if (quantity == null) {
            return 0;
        }
        return quantity;
    }

    public void setQuantity(Integer flowerId, int quantity) {
        items.put(flowerId, quantity);
    }

    public void remove(Integer flowerId) {
        items.remove(flowerId);
    }

    public void clear() {
        items.clear();
    }

    public int getTotalCount() {
        int total = 0;
        for (Integer quantity : items.values()) {
            total = total + quantity;
        }
        return total;
    }
}