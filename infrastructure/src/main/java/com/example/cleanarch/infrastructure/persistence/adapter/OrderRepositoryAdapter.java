package com.example.cleanarch.infrastructure.persistence.adapter;

import com.example.cleanarch.application.port.output.OrderRepository;
import com.example.cleanarch.domain.order.entity.Order;
import com.example.cleanarch.domain.order.valueobject.OrderId;
import com.example.cleanarch.infrastructure.persistence.entity.OrderEntity;
import com.example.cleanarch.infrastructure.persistence.mapper.OrderPersistenceMapper;
import com.example.cleanarch.infrastructure.persistence.repository.JpaOrderRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Adapter that implements the OrderRepository port
 * Translates between domain objects and persistence entities
 */
@Component
public class OrderRepositoryAdapter implements OrderRepository {
    
    private final JpaOrderRepository jpaOrderRepository;
    private final OrderPersistenceMapper mapper;
    
    public OrderRepositoryAdapter(JpaOrderRepository jpaOrderRepository,
                                 OrderPersistenceMapper mapper) {
        this.jpaOrderRepository = jpaOrderRepository;
        this.mapper = mapper;
    }
    
    @Override
    public Order save(Order order) {
        OrderEntity entity = mapper.toEntity(order);
        OrderEntity savedEntity = jpaOrderRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Order> findById(OrderId orderId) {
        return jpaOrderRepository.findById(orderId.getValue())
                .map(mapper::toDomain);
    }
    
    @Override
    public void delete(OrderId orderId) {
        jpaOrderRepository.deleteById(orderId.getValue());
    }
}
