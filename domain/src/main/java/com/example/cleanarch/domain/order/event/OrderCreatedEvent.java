package com.example.cleanarch.domain.order.event;

import com.example.cleanarch.domain.order.entity.Order;

import java.time.Instant;

public record OrderCreatedEvent(
        Order order,
        Instant occurredAt
) {
    public OrderCreatedEvent(Order order) {
        this(order, Instant.now());
    }
}
