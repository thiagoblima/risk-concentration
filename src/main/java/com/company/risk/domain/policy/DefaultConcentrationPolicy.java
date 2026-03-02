package com.company.risk.domain.policy;

import com.company.risk.domain.model.Uf;
import jakarta.enterprise.context.ApplicationScoped;
import java.math.BigDecimal;

@ApplicationScoped
public class DefaultConcentrationPolicy implements ConcentrationPolicy {
    
    @Override
    public BigDecimal getLimitFor(Uf uf) {
        return uf == Uf.SP ? getSaoPauloLimit() : getDefaultLimit();
    }
}
