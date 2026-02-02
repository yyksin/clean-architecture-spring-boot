package com.example.cleanarch.infrastructure.messaging;

import com.example.cleanarch.application.port.output.EventPublisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

/**
 * Adapter that publishes domain events using Spring's event mechanism
 * In production, this could be replaced with Kafka, RabbitMQ, etc.
 */
@Component
public class SpringEventPublisher implements EventPublisher {
    
    private static final Logger log = LoggerFactory.getLogger(SpringEventPublisher.class);
    
    private final ApplicationEventPublisher applicationEventPublisher;
    
    public SpringEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }
    
    @Override
    public void publish(Object event) {
        log.info("Publishing domain event: {}", event.getClass().getSimpleName());
        applicationEventPublisher.publishEvent(event);
    }
}
