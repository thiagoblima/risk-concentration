package com.company.risk.infrastructure.adapters.inbound.rest.dto;

import com.company.risk.domain.model.Uf;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record LoanResponse(
    UUID id,
    BigDecimal amount,
    Uf uf,
    LocalDateTime createdAt
) {
}
