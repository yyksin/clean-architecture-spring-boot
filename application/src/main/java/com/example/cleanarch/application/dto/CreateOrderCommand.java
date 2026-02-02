package com.example.cleanarch.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.List;

public record CreateOrderCommand(
        @NotBlank(message = "Customer ID is required")
        String customerId,
        
        @NotEmpty(message = "Order items cannot be empty")
        List<OrderItemDto> items
) {
    public record OrderItemDto(
            @NotBlank(message = "Product ID is required")
            String productId,
            
            @NotBlank(message = "Product name is required")
            String productName,
            
            @Positive(message = "Price must be positive")
            BigDecimal price,
            
            @Positive(message = "Quantity must be positive")
            Integer quantity
    ) {}
}
