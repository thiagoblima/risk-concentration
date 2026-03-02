package com.company.risk.application.model;

import com.company.risk.domain.model.Uf;
import java.math.BigDecimal;

public record CreateLoanCommand(BigDecimal amount, Uf uf) {
}
