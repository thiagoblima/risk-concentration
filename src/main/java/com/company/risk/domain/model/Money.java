package com.company.risk.domain.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Money(BigDecimal value) {
    
    public Money {
        if (value == null || value.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Money value cannot be null or negative");
        }
        value = value.setScale(2, RoundingMode.HALF_UP);
    }
    
    public Money add(Money other) {
        return new Money(this.value.add(other.value));
    }
    
    public BigDecimal divideBy(Money other) {
        if (other.value.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return this.value.divide(other.value, 4, RoundingMode.HALF_UP);
    }
    
    public boolean isGreaterThan(BigDecimal ratio) {
        return this.value.compareTo(ratio) > 0;
    }
}
