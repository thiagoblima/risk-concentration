package com.company.risk.infrastructure.adapters.outbound.persistence.mapper;

import com.company.risk.domain.model.Loan;
import com.company.risk.domain.model.LoanEntity;
import com.company.risk.domain.model.Money;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;
import java.math.BigDecimal;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA_CDI)
public interface LoanEntityMapper {
    
    @Mapping(source = "amount.value", target = "amount")
    LoanEntity toEntity(Loan loan);
    
    @Mapping(source = "amount", target = "amount", qualifiedByName = "bigDecimalToMoney")
    Loan toDomain(LoanEntity entity);
    
    @Named("bigDecimalToMoney")
    default Money bigDecimalToMoney(BigDecimal value) {
        return new Money(value);
    }
}
