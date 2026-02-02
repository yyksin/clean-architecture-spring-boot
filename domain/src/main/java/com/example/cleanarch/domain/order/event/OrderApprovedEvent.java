package com.example.cleanarch.domain.order.event;

import com.example.cleanarch.domain.order.entity.Order;

import java.time.Instant;

public record OrderApprovedEvent(
        Order order,
        Instant occurredAt
) {
    public OrderApprovedEvent(Order order) {
        this(order, Instant.now());
    }
}
