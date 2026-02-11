package com.example.orders;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    @Test
    void concurrentCallsShouldNotCreateMultipleOrdersOrDoubleCharge() throws Exception {
        AtomicInteger chargeCount = new AtomicInteger();

        PaymentClient paymentClient = (userId, amount) -> {
            try { Thread.sleep(50); } catch (InterruptedException ignored) {}
            chargeCount.incrementAndGet();
        };

        OrderRepository repo = order -> {};

        OrderService service = new OrderService(paymentClient, repo);

        int threads = 5;
        CountDownLatch latch = new CountDownLatch(threads);

        for (int i = 0; i < threads; i++) {
            new Thread(() -> {
                service.placeOrder("user1", List.of(new Item("sku", 100)));
                latch.countDown();
            }).start();
        }

        latch.await();

        assertEquals(1, chargeCount.get(), "Should only charge once");
    }
}
