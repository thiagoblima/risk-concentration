package com.company.risk.domain.model;

import java.math.BigDecimal;
import java.util.Map;

public record PortfolioSnapshot(
    Money totalAmount,
    Map<Uf, Money> amountByUf
) {
    
    public Money getAmountFor(Uf uf) {
        return amountByUf.getOrDefault(uf, new Money(BigDecimal.ZERO));
    }
    
    public boolean isEmpty() {
        return totalAmount.value().compareTo(BigDecimal.ZERO) == 0;
    }
}
