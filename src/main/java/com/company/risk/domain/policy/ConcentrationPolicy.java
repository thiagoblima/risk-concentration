package com.company.risk.domain.policy;

import com.company.risk.domain.model.Uf;
import java.math.BigDecimal;

public interface ConcentrationPolicy {
    
    BigDecimal getLimitFor(Uf uf);
    
    default BigDecimal getDefaultLimit() {
        return new BigDecimal("0.10"); // 10%
    }
    
    default BigDecimal getSaoPauloLimit() {
        return new BigDecimal("0.20"); // 20%
    }
}
