package com.company.risk.application.service;

import com.company.risk.application.model.CreateLoanCommand;
import com.company.risk.application.model.LoanResult;
import com.company.risk.application.mapper.LoanApplicationMapper;
import com.company.risk.domain.port.inbound.exception.ConcentrationLimitExceededException;
import com.company.risk.domain.port.inbound.CreateLoanUseCase;
import com.company.risk.domain.port.outbound.LoanRepository;
import com.company.risk.domain.port.outbound.PortfolioQuery;
import com.company.risk.domain.model.Loan;
import com.company.risk.domain.model.Money;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CreateLoanService implements CreateLoanUseCase {
    
    private final LoanRepository loanRepository;
    private final PortfolioQuery portfolioQuery;
    private final ConcentrationValidator validator;
    private final LoanApplicationMapper mapper;
    
    public CreateLoanService(
            LoanRepository loanRepository,
            PortfolioQuery portfolioQuery,
            ConcentrationValidator validator,
            LoanApplicationMapper mapper) {
        this.loanRepository = loanRepository;
        this.portfolioQuery = portfolioQuery;
        this.validator = validator;
        this.mapper = mapper;
    }
    
    @Override
    public Uni<LoanResult> execute(CreateLoanCommand command) {
        Money amount = new Money(command.amount());
        
        return portfolioQuery.getSnapshot()
            .map(snapshot -> {
                var validation = validator.validate(snapshot, amount, command.uf());
                if (!validation.isValid()) {
                    throw new ConcentrationLimitExceededException(validation.message());
                }
                return mapper.toDomain(command);
            })
            .flatMap(loanRepository::save)
            .map(mapper::toResult);
    }
}
