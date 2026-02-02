package com.example.cleanarch.domain.order.exception;

import com.example.cleanarch.domain.common.exception.DomainException;

public class OrderDomainException extends DomainException {
    
    public OrderDomainException(String errorCode, String message) {
        super(errorCode, message);
    }
    
    public OrderDomainException(String errorCode, String message, Throwable cause) {
        super(errorCode, message, cause);
    }
}
