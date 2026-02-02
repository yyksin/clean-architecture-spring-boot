package com.example.cleanarch.application.port.output;

/**
 * Output port for publishing domain events
 */
public interface EventPublisher {
    
    void publish(Object event);
}
