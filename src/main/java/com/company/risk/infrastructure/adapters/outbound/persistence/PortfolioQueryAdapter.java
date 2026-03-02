package com.company.risk.infrastructure.adapters.outbound.persistence;

import com.company.risk.domain.port.outbound.PortfolioQuery;
import com.company.risk.domain.model.Money;
import com.company.risk.domain.model.PortfolioSnapshot;
import com.company.risk.domain.model.Uf;
import io.quarkus.hibernate.reactive.panache.Panache;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ApplicationScoped
public class PortfolioQueryAdapter implements PortfolioQuery {
    
    @Override
    public Uni<PortfolioSnapshot> getSnapshot() {
        return Panache.withSession(() -> 
            Panache.getSession()
                .flatMap(session -> session.createQuery(
                    "SELECT l.uf, SUM(l.amount) FROM LoanEntity l GROUP BY l.uf",
                    Object[].class
                ).getResultList())
        ).map(this::buildSnapshot);
    }
    
    private PortfolioSnapshot buildSnapshot(List<Object[]> results) {
        if (results.isEmpty()) {
            return new PortfolioSnapshot(
                new Money(BigDecimal.ZERO),
                Map.of()
            );
        }
        
        Map<Uf, Money> amountByUf = new HashMap<>();
        BigDecimal total = BigDecimal.ZERO;
        
        for (Object[] row : results) {
            Uf uf = (Uf) row[0];
            BigDecimal amount = (BigDecimal) row[1];
            amountByUf.put(uf, new Money(amount));
            total = total.add(amount);
        }
        
        return new PortfolioSnapshot(new Money(total), amountByUf);
    }
}
