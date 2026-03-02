package com.company.risk.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Loan {
    
    private final UUID id;
    private final Money amount;
    private final Uf uf;
    private final LocalDateTime createdAt;
    
    public Loan(UUID id, Money amount, Uf uf, LocalDateTime createdAt) {
        this.id = id;
        this.amount = amount;
        this.uf = uf;
        this.createdAt = createdAt;
    }
    
    public static Loan create(Money amount, Uf uf) {
        return new Loan(UUID.randomUUID(), amount, uf, LocalDateTime.now());
    }
    
    public UUID getId() {
        return id;
    }
    
    public Money getAmount() {
        return amount;
    }
    
    public Uf getUf() {
        return uf;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
