package com.company.risk.infrastructure.adapters.inbound.rest.dto;

import com.company.risk.domain.model.Uf;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record CreateLoanRequest(
    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than zero")
    BigDecimal amount,
    
    @NotNull(message = "UF is required")
    Uf uf
) {
}
