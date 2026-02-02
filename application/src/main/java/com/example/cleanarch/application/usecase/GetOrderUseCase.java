package com.example.cleanarch.application.usecase;

import com.example.cleanarch.application.dto.OrderResponse;
import com.example.cleanarch.application.exception.OrderNotFoundException;
import com.example.cleanarch.application.mapper.OrderMapper;
import com.example.cleanarch.application.port.output.OrderRepository;
import com.example.cleanarch.domain.order.entity.Order;
import com.example.cleanarch.domain.order.valueobject.OrderId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Use case for retrieving an order by ID
 */
@Service
public class GetOrderUseCase {
    
    private static final Logger log = LoggerFactory.getLogger(GetOrderUseCase.class);
    
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    
    public GetOrderUseCase(OrderRepository orderRepository, OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
    }
    
    @Transactional(readOnly = true)
    public OrderResponse execute(String orderId) {
        log.info("Retrieving order: {}", orderId);
        
        Order order = orderRepository.findById(new OrderId(orderId))
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + orderId));
        
        return orderMapper.toResponse(order);
    }
}
