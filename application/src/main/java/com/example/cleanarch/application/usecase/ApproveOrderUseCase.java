package com.example.cleanarch.application.usecase;

import com.example.cleanarch.application.dto.OrderResponse;
import com.example.cleanarch.application.exception.OrderNotFoundException;
import com.example.cleanarch.application.mapper.OrderMapper;
import com.example.cleanarch.application.port.output.EventPublisher;
import com.example.cleanarch.application.port.output.OrderRepository;
import com.example.cleanarch.domain.order.entity.Order;
import com.example.cleanarch.domain.order.valueobject.OrderId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Use case for approving an order
 */
@Service
public class ApproveOrderUseCase {
    
    private static final Logger log = LoggerFactory.getLogger(ApproveOrderUseCase.class);
    
    private final OrderRepository orderRepository;
    private final EventPublisher eventPublisher;
    private final OrderMapper orderMapper;
    
    public ApproveOrderUseCase(OrderRepository orderRepository,
                              EventPublisher eventPublisher,
                              OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.eventPublisher = eventPublisher;
        this.orderMapper = orderMapper;
    }
    
    @Transactional
    public OrderResponse execute(String orderId) {
        log.info("Approving order: {}", orderId);
        
        Order order = orderRepository.findById(new OrderId(orderId))
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + orderId));
        
        order.approve();
        
        Order savedOrder = orderRepository.save(order);
        
        savedOrder.getDomainEvents().forEach(event -> {
            log.info("Publishing event: {}", event.getClass().getSimpleName());
            eventPublisher.publish(event);
        });
        savedOrder.clearDomainEvents();
        
        log.info("Order approved successfully: {}", orderId);
        
        return orderMapper.toResponse(savedOrder);
    }
}
