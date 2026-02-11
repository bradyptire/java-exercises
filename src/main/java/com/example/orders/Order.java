package com.example.orders;

import java.time.Instant;
import java.util.List;

public class Order {
    private final String userId;
    private final List<Item> items;
    private final Instant createdAt;

    public Order(String userId, List<Item> items, Instant createdAt) {
        this.userId = userId;
        this.items = List.copyOf(items);
        this.createdAt = createdAt;
    }

    public String userId() {
        return userId;
    }

    public long total() {
        long sum = 0;
        for (Item i : items) {
            sum += i.priceCents();
        }
        return sum;
    }
}
