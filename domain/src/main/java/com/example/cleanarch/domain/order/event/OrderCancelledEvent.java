package com.example.cleanarch.domain.order.event;

import com.example.cleanarch.domain.order.entity.Order;

import java.time.Instant;

public record OrderCancelledEvent(
        Order order,
        String reason,
        Instant occurredAt
) {
    public OrderCancelledEvent(Order order, String reason) {
        this(order, reason, Instant.now());
    }
}
