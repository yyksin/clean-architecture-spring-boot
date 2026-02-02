package com.example.cleanarch.infrastructure.messaging;

import com.example.cleanarch.domain.order.event.OrderApprovedEvent;
import com.example.cleanarch.domain.order.event.OrderCancelledEvent;
import com.example.cleanarch.domain.order.event.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * Event listener for domain events
 * In production, this could trigger external integrations, notifications, etc.
 */
@Component
public class OrderEventListener {
    
    private static final Logger log = LoggerFactory.getLogger(OrderEventListener.class);
    
    @Async
    @EventListener
    public void handleOrderCreated(OrderCreatedEvent event) {
        log.info("Handling OrderCreatedEvent for order: {}", event.order().getId());
        // Send notification, update analytics, etc.
    }
    
    @Async
    @EventListener
    public void handleOrderApproved(OrderApprovedEvent event) {
        log.info("Handling OrderApprovedEvent for order: {}", event.order().getId());
        // Trigger payment process, send confirmation email, etc.
    }
    
    @Async
    @EventListener
    public void handleOrderCancelled(OrderCancelledEvent event) {
        log.info("Handling OrderCancelledEvent for order: {} with reason: {}", 
                event.order().getId(), event.reason());
        // Refund payment, send cancellation email, etc.
    }
}
