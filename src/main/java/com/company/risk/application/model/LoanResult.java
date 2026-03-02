package com.company.risk.application.model;

import com.company.risk.domain.model.Uf;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record LoanResult(
    UUID id,
    BigDecimal amount,
    Uf uf,
    LocalDateTime createdAt
) {
}
