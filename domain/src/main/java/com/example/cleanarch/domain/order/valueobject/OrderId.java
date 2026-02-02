package com.example.cleanarch.domain.order.valueobject;

import com.example.cleanarch.domain.common.valueobject.ValueObject;

import java.util.Objects;
import java.util.UUID;

public class OrderId extends ValueObject {
    
    private final UUID value;
    
    public OrderId(UUID value) {
        this.value = value;
        validate();
    }
    
    public OrderId(String value) {
        this(UUID.fromString(value));
    }
    
    public static OrderId generate() {
        return new OrderId(UUID.randomUUID());
    }
    
    @Override
    protected void validate() {
        if (value == null) {
            throw new IllegalArgumentException("OrderId cannot be null");
        }
    }
    
    public UUID getValue() {
        return value;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderId orderId = (OrderId) o;
        return Objects.equals(value, orderId.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
    
    @Override
    public String toString() {
        return value.toString();
    }
}
