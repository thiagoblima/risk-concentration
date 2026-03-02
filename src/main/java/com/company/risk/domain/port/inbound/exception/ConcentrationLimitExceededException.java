package com.company.risk.domain.port.inbound.exception;

public class ConcentrationLimitExceededException extends RuntimeException {
    
    public ConcentrationLimitExceededException(String message) {
        super(message);
    }
}
