package com.example.cleanarch.domain.order.entity;

import com.example.cleanarch.domain.common.valueobject.Money;

import java.util.Objects;
import java.util.UUID;

public class OrderItem {
    
    private final UUID id;
    private final String productId;
    private final String productName;
    private final Money price;
    private final int quantity;
    private final Money subtotal;
    
    private OrderItem(Builder builder) {
        this.id = builder.id != null ? builder.id : UUID.randomUUID();
        this.productId = builder.productId;
        this.productName = builder.productName;
        this.price = builder.price;
        this.quantity = builder.quantity;
        this.subtotal = builder.price.multiply(builder.quantity);
        validate();
    }
    
    private void validate() {
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("Product ID is required");
        }
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product name is required");
        }
        if (price == null) {
            throw new IllegalArgumentException("Price is required");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
    }
    
    public UUID getId() {
        return id;
    }
    
    public String getProductId() {
        return productId;
    }
    
    public String getProductName() {
        return productName;
    }
    
    public Money getPrice() {
        return price;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public Money getSubtotal() {
        return subtotal;
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static class Builder {
        private UUID id;
        private String productId;
        private String productName;
        private Money price;
        private int quantity;
        
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }
        
        public Builder productId(String productId) {
            this.productId = productId;
            return this;
        }
        
        public Builder productName(String productName) {
            this.productName = productName;
            return this;
        }
        
        public Builder price(Money price) {
            this.price = price;
            return this;
        }
        
        public Builder quantity(int quantity) {
            this.quantity = quantity;
            return this;
        }
        
        public OrderItem build() {
            return new OrderItem(this);
        }
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderItem orderItem = (OrderItem) o;
        return Objects.equals(id, orderItem.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
