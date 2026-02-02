package com.example.cleanarch.domain.order.entity;

import com.example.cleanarch.domain.common.valueobject.Money;
import com.example.cleanarch.domain.order.event.OrderCreatedEvent;
import com.example.cleanarch.domain.order.event.OrderApprovedEvent;
import com.example.cleanarch.domain.order.event.OrderCancelledEvent;
import com.example.cleanarch.domain.order.exception.OrderDomainException;
import com.example.cleanarch.domain.order.valueobject.CustomerId;
import com.example.cleanarch.domain.order.valueobject.OrderId;
import com.example.cleanarch.domain.order.valueobject.OrderStatus;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Order {
    
    private final OrderId id;
    private final CustomerId customerId;
    private final List<OrderItem> items;
    private Money totalAmount;
    private OrderStatus status;
    private final Instant createdAt;
    private Instant updatedAt;
    
    private final List<Object> domainEvents = new ArrayList<>();
    
    private Order(Builder builder) {
        this.id = builder.id != null ? builder.id : OrderId.generate();
        this.customerId = builder.customerId;
        this.items = builder.items != null ? new ArrayList<>(builder.items) : new ArrayList<>();
        this.status = OrderStatus.PENDING;
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
        calculateTotalAmount();
        validate();
    }
    
    private void validate() {
        if (customerId == null) {
            throw new IllegalArgumentException("Customer ID is required");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must have at least one item");
        }
    }
    
    private void calculateTotalAmount() {
        this.totalAmount = items.stream()
                .map(OrderItem::getSubtotal)
                .reduce(Money.ZERO, Money::add);
    }
    
    public void initializeOrder() {
        validateInitialOrder();
        domainEvents.add(new OrderCreatedEvent(this));
    }
    
    private void validateInitialOrder() {
        if (totalAmount.getAmount().signum() <= 0) {
            throw new OrderDomainException("ORDER_001", "Total amount must be greater than zero");
        }
    }
    
    public void approve() {
        if (status != OrderStatus.PENDING) {
            throw new OrderDomainException("ORDER_002", "Only pending orders can be approved");
        }
        this.status = OrderStatus.APPROVED;
        this.updatedAt = Instant.now();
        domainEvents.add(new OrderApprovedEvent(this));
    }
    
    public void cancel(String reason) {
        if (status == OrderStatus.CANCELLED) {
            throw new OrderDomainException("ORDER_003", "Order is already cancelled");
        }
        if (status == OrderStatus.PAID) {
            throw new OrderDomainException("ORDER_004", "Paid orders cannot be cancelled");
        }
        this.status = OrderStatus.CANCELLED;
        this.updatedAt = Instant.now();
        domainEvents.add(new OrderCancelledEvent(this, reason));
    }
    
    public void pay() {
        if (status != OrderStatus.APPROVED) {
            throw new OrderDomainException("ORDER_005", "Only approved orders can be paid");
        }
        this.status = OrderStatus.PAID;
        this.updatedAt = Instant.now();
    }
    
    public OrderId getId() {
        return id;
    }
    
    public CustomerId getCustomerId() {
        return customerId;
    }
    
    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }
    
    public Money getTotalAmount() {
        return totalAmount;
    }
    
    public OrderStatus getStatus() {
        return status;
    }
    
    public Instant getCreatedAt() {
        return createdAt;
    }
    
    public Instant getUpdatedAt() {
        return updatedAt;
    }
    
    public List<Object> getDomainEvents() {
        return Collections.unmodifiableList(domainEvents);
    }
    
    public void clearDomainEvents() {
        domainEvents.clear();
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static class Builder {
        private OrderId id;
        private CustomerId customerId;
        private List<OrderItem> items;
        
        public Builder id(OrderId id) {
            this.id = id;
            return this;
        }
        
        public Builder customerId(CustomerId customerId) {
            this.customerId = customerId;
            return this;
        }
        
        public Builder items(List<OrderItem> items) {
            this.items = items;
            return this;
        }
        
        public Order build() {
            return new Order(this);
        }
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(id, order.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
