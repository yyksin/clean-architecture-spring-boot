package com.example.cleanarch.application.usecase;

import com.example.cleanarch.application.dto.CreateOrderCommand;
import com.example.cleanarch.application.dto.OrderResponse;
import com.example.cleanarch.application.mapper.OrderMapper;
import com.example.cleanarch.application.port.output.EventPublisher;
import com.example.cleanarch.application.port.output.OrderRepository;
import com.example.cleanarch.domain.order.entity.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Use case for creating a new order
 * Implements the business flow: validate -> create -> save -> publish events
 */
@Service
public class CreateOrderUseCase {
    
    private static final Logger log = LoggerFactory.getLogger(CreateOrderUseCase.class);
    
    private final OrderRepository orderRepository;
    private final EventPublisher eventPublisher;
    private final OrderMapper orderMapper;
    
    public CreateOrderUseCase(OrderRepository orderRepository,
                             EventPublisher eventPublisher,
                             OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.eventPublisher = eventPublisher;
        this.orderMapper = orderMapper;
    }
    
    @Transactional
    public OrderResponse execute(CreateOrderCommand command) {
        log.info("Creating order for customer: {}", command.customerId());
        
        // Map DTO to domain entity
        Order order = orderMapper.toEntity(command);
        
        // Execute domain logic
        order.initializeOrder();
        
        // Save to repository
        Order savedOrder = orderRepository.save(order);
        
        // Publish domain events
        savedOrder.getDomainEvents().forEach(event -> {
            log.info("Publishing event: {}", event.getClass().getSimpleName());
            eventPublisher.publish(event);
        });
        savedOrder.clearDomainEvents();
        
        log.info("Order created successfully: {}", savedOrder.getId());
        
        // Map entity to response DTO
        return orderMapper.toResponse(savedOrder);
    }
}
