package com.example.cleanarch.infrastructure.persistence.mapper;

import com.example.cleanarch.domain.common.valueobject.Money;
import com.example.cleanarch.domain.order.entity.Order;
import com.example.cleanarch.domain.order.entity.OrderItem;
import com.example.cleanarch.domain.order.valueobject.CustomerId;
import com.example.cleanarch.domain.order.valueobject.OrderId;
import com.example.cleanarch.infrastructure.persistence.entity.OrderEntity;
import com.example.cleanarch.infrastructure.persistence.entity.OrderItemEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderPersistenceMapper {
    
    public OrderEntity toEntity(Order order) {
        List<OrderItemEntity> items = order.getItems().stream()
                .map(this::toOrderItemEntity)
                .collect(Collectors.toList());
        
        return OrderEntity.builder()
                .id(order.getId().getValue())
                .customerId(order.getCustomerId().getValue())
                .items(items)
                .totalAmount(order.getTotalAmount().getAmount())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .updatedAt(order.getUpdatedAt())
                .build();
    }
    
    private OrderItemEntity toOrderItemEntity(OrderItem item) {
        return OrderItemEntity.builder()
                .id(item.getId())
                .productId(item.getProductId())
                .productName(item.getProductName())
                .price(item.getPrice().getAmount())
                .quantity(item.getQuantity())
                .subtotal(item.getSubtotal().getAmount())
                .build();
    }
    
    public Order toDomain(OrderEntity entity) {
        List<OrderItem> items = entity.getItems().stream()
                .map(this::toOrderItem)
                .collect(Collectors.toList());
        
        Order order = Order.builder()
                .id(new OrderId(entity.getId()))
                .customerId(new CustomerId(entity.getCustomerId()))
                .items(items)
                .build();
        
        // Note: In a real implementation, you might need to use reflection
        // or a builder pattern to set the status and timestamps
        // This is a simplified version
        
        return order;
    }
    
    private OrderItem toOrderItem(OrderItemEntity entity) {
        return OrderItem.builder()
                .id(entity.getId())
                .productId(entity.getProductId())
                .productName(entity.getProductName())
                .price(new Money(entity.getPrice()))
                .quantity(entity.getQuantity())
                .build();
    }
}
