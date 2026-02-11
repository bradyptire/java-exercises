package com.example.orders;

public interface PaymentClient {
    void charge(String userId, long amountCents);
}
