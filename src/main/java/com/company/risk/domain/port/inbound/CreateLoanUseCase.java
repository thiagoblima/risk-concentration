package com.company.risk.domain.port.inbound;

import com.company.risk.application.model.CreateLoanCommand;
import com.company.risk.application.model.LoanResult;
import io.smallrye.mutiny.Uni;

public interface CreateLoanUseCase {
    
    Uni<LoanResult> execute(CreateLoanCommand command);
}
