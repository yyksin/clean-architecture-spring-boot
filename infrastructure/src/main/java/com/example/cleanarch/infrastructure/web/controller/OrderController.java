package com.example.cleanarch.infrastructure.web.controller;

import com.example.cleanarch.application.dto.CreateOrderCommand;
import com.example.cleanarch.application.dto.OrderResponse;
import com.example.cleanarch.application.usecase.ApproveOrderUseCase;
import com.example.cleanarch.application.usecase.CreateOrderUseCase;
import com.example.cleanarch.application.usecase.GetOrderUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST API Controller for Order management
 * This is an adapter that translates HTTP requests to use case calls
 */
@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    
    private final CreateOrderUseCase createOrderUseCase;
    private final GetOrderUseCase getOrderUseCase;
    private final ApproveOrderUseCase approveOrderUseCase;
    
    public OrderController(CreateOrderUseCase createOrderUseCase,
                          GetOrderUseCase getOrderUseCase,
                          ApproveOrderUseCase approveOrderUseCase) {
        this.createOrderUseCase = createOrderUseCase;
        this.getOrderUseCase = getOrderUseCase;
        this.approveOrderUseCase = approveOrderUseCase;
    }
    
    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody CreateOrderCommand command) {
        OrderResponse response = createOrderUseCase.execute(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable String orderId) {
        OrderResponse response = getOrderUseCase.execute(orderId);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/{orderId}/approve")
    public ResponseEntity<OrderResponse> approveOrder(@PathVariable String orderId) {
        OrderResponse response = approveOrderUseCase.execute(orderId);
        return ResponseEntity.ok(response);
    }
}
