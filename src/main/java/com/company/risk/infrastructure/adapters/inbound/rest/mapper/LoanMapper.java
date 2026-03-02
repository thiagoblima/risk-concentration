package com.company.risk.infrastructure.adapters.inbound.rest.mapper;

import com.company.risk.application.model.CreateLoanCommand;
import com.company.risk.application.model.LoanResult;
import com.company.risk.infrastructure.adapters.inbound.rest.dto.CreateLoanRequest;
import com.company.risk.infrastructure.adapters.inbound.rest.dto.LoanResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA_CDI)
public interface LoanMapper {
    
    CreateLoanCommand toCommand(CreateLoanRequest request);
    
    LoanResponse toResponse(LoanResult result);
}
