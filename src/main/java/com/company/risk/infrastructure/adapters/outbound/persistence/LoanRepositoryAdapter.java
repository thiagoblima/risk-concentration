package com.company.risk.infrastructure.adapters.outbound.persistence;

import com.company.risk.domain.port.outbound.LoanRepository;
import com.company.risk.domain.model.Loan;
import com.company.risk.domain.model.LoanEntity;
import com.company.risk.infrastructure.adapters.outbound.persistence.mapper.LoanEntityMapper;
import io.quarkus.hibernate.reactive.panache.Panache;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class LoanRepositoryAdapter implements LoanRepository {
    
    private final LoanEntityMapper mapper;
    
    public LoanRepositoryAdapter(LoanEntityMapper mapper) {
        this.mapper = mapper;
    }
    
    @Override
    public Uni<Loan> save(Loan loan) {
        LoanEntity entity = mapper.toEntity(loan);
        return Panache.withTransaction(entity::persist)
            .map(e -> loan);
    }
}
