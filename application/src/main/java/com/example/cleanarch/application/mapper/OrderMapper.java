package com.example.cleanarch.application.mapper;

import com.example.cleanarch.application.dto.CreateOrderCommand;
import com.example.cleanarch.application.dto.OrderResponse;
import com.example.cleanarch.domain.common.valueobject.Money;
import com.example.cleanarch.domain.order.entity.Order;
import com.example.cleanarch.domain.order.entity.OrderItem;
import com.example.cleanarch.domain.order.valueobject.CustomerId;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderMapper {
    
    public Order toEntity(CreateOrderCommand command) {
        List<OrderItem> items = command.items().stream()
                .map(this::toOrderItem)
                .collect(Collectors.toList());
        
        return Order.builder()
                .customerId(new CustomerId(command.customerId()))
                .items(items)
                .build();
    }
    
    private OrderItem toOrderItem(CreateOrderCommand.OrderItemDto dto) {
        return OrderItem.builder()
                .productId(dto.productId())
                .productName(dto.productName())
                .price(new Money(dto.price()))
                .quantity(dto.quantity())
                .build();
    }
    
    public OrderResponse toResponse(Order order) {
        List<OrderResponse.OrderItemResponse> items = order.getItems().stream()
                .map(this::toOrderItemResponse)
                .collect(Collectors.toList());
        
        return new OrderResponse(
                order.getId().getValue().toString(),
                order.getCustomerId().getValue().toString(),
                items,
                order.getTotalAmount().getAmount(),
                order.getStatus(),
                order.getCreatedAt(),
                order.getUpdatedAt()
        );
    }
    
    private OrderResponse.OrderItemResponse toOrderItemResponse(OrderItem item) {
        return new OrderResponse.OrderItemResponse(
                item.getProductId(),
                item.getProductName(),
                item.getPrice().getAmount(),
                item.getQuantity(),
                item.getSubtotal().getAmount()
        );
    }
}
