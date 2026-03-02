package com.company.risk.application.service;

import com.company.risk.domain.model.Money;
import com.company.risk.domain.model.PortfolioSnapshot;
import com.company.risk.domain.model.Uf;
import com.company.risk.domain.policy.ConcentrationPolicy;
import jakarta.enterprise.context.ApplicationScoped;
import java.math.BigDecimal;

@ApplicationScoped
public class ConcentrationValidator {
    
    private final ConcentrationPolicy policy;
    
    public ConcentrationValidator(ConcentrationPolicy policy) {
        this.policy = policy;
    }
    
    public ValidationResult validate(PortfolioSnapshot snapshot, Money newAmount, Uf uf) {
        // Bootstrap rule: permite primeiro empréstimo
        if (snapshot.isEmpty()) {
            return ValidationResult.valid();
        }
        
        Money totalAfter = snapshot.totalAmount().add(newAmount);
        Money ufTotalAfter = snapshot.getAmountFor(uf).add(newAmount);
        
        BigDecimal ratio = ufTotalAfter.divideBy(totalAfter);
        BigDecimal limit = policy.getLimitFor(uf);
        
        if (ratio.compareTo(limit) > 0) {
            return ValidationResult.invalid(
                String.format("State %s would exceed concentration limit of %.0f%%. Current ratio would be %.2f%%",
                    uf, limit.multiply(new BigDecimal("100")), ratio.multiply(new BigDecimal("100")))
            );
        }
        
        return ValidationResult.valid();
    }
    
    public record ValidationResult(boolean isValid, String message) {
        public static ValidationResult valid() {
            return new ValidationResult(true, null);
        }
        
        public static ValidationResult invalid(String message) {
            return new ValidationResult(false, message);
        }
    }
}
