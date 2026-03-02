package com.company.risk.domain.port.outbound;

import com.company.risk.domain.model.Loan;
import io.smallrye.mutiny.Uni;

public interface LoanRepository {
    
    Uni<Loan> save(Loan loan);
}
