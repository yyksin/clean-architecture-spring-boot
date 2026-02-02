package com.example.cleanarch.domain.common.valueobject;

import java.util.Objects;

public abstract class ValueObject {
    
    protected void validate() {
        // Template method for validation
    }
    
    @Override
    public abstract boolean equals(Object o);
    
    @Override
    public abstract int hashCode();
}
