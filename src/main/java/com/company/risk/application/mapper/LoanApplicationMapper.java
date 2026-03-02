package com.company.risk.application.mapper;

import com.company.risk.application.model.CreateLoanCommand;
import com.company.risk.application.model.LoanResult;
import com.company.risk.domain.model.Loan;
import com.company.risk.domain.model.Money;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;
import java.math.BigDecimal;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA_CDI)
public interface LoanApplicationMapper {
    
    @Mapping(target = "id", expression = "java(java.util.UUID.randomUUID())")
    @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
    @Mapping(source = "amount", target = "amount", qualifiedByName = "bigDecimalToMoney")
    Loan toDomain(CreateLoanCommand command);
    
    @Mapping(source = "amount.value", target = "amount")
    LoanResult toResult(Loan loan);
    
    @Named("bigDecimalToMoney")
    default Money bigDecimalToMoney(BigDecimal value) {
        return new Money(value);
    }
}
