package com.example.orders;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderService {

    private final Map<String, Order> cache = new HashMap<>();
    private final PaymentClient paymentClient;
    private final OrderRepository repository;

    public OrderService(PaymentClient paymentClient, OrderRepository repository) {
        this.paymentClient = paymentClient;
        this.repository = repository;
    }

    public Order placeOrder(String userId, List<Item> items) {
        if (cache.containsKey(userId)) {
            return cache.get(userId);
        }

        Order order = new Order(userId, items, Instant.now());

        try {
            paymentClient.charge(userId, order.total());
        } catch (Exception e) {
            e.printStackTrace(); // swallowed
        }

        repository.save(order);
        cache.put(userId, order);

        return order;
    }
}
