package com.company.risk.domain.port.outbound;

import com.company.risk.domain.model.PortfolioSnapshot;
import io.smallrye.mutiny.Uni;

public interface PortfolioQuery {
    
    Uni<PortfolioSnapshot> getSnapshot();
}
