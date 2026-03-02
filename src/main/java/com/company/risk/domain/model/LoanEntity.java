package com.company.risk.domain.model;

import com.company.risk.domain.model.Uf;
import io.quarkus.hibernate.reactive.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "loans")
public class LoanEntity extends PanacheEntityBase {
    
    @Id
    @Column(columnDefinition = "uuid")
    public UUID id;
    
    @Column(nullable = false, precision = 19, scale = 2)
    public BigDecimal amount;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 2)
    public Uf uf;
    
    @Column(name = "created_at", nullable = false)
    public LocalDateTime createdAt;
}
