package com.example.cleanarch.domain.order.valueobject;

import com.example.cleanarch.domain.common.valueobject.ValueObject;

import java.util.Objects;
import java.util.UUID;

public class CustomerId extends ValueObject {
    
    private final UUID value;
    
    public CustomerId(UUID value) {
        this.value = value;
        validate();
    }
    
    public CustomerId(String value) {
        this(UUID.fromString(value));
    }
    
    @Override
    protected void validate() {
        if (value == null) {
            throw new IllegalArgumentException("CustomerId cannot be null");
        }
    }
    
    public UUID getValue() {
        return value;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CustomerId that = (CustomerId) o;
        return Objects.equals(value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
    
    @Override
    public String toString() {
        return value.toString();
    }
}
