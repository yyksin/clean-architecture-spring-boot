package com.example.cleanarch.application.port.output;

import com.example.cleanarch.domain.order.entity.Order;
import com.example.cleanarch.domain.order.valueobject.OrderId;

import java.util.Optional;

/**
 * Output port for Order repository
 * This interface defines the contract that the infrastructure layer must implement
 */
public interface OrderRepository {
    
    Order save(Order order);
    
    Optional<Order> findById(OrderId orderId);
    
    void delete(OrderId orderId);
}
