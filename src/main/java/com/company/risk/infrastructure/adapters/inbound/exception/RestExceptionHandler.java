package com.company.risk.infrastructure.adapters.inbound.exception;

import com.company.risk.domain.port.inbound.exception.ConcentrationLimitExceededException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class RestExceptionHandler extends GlobalExceptionHandler implements ExceptionMapper<ConcentrationLimitExceededException> {
    
    @Override
    public Response toResponse(ConcentrationLimitExceededException exception) {
        return buildErrorResponse(422, "CONCENTRATION_LIMIT_EXCEEDED", exception.getMessage());
    }
}
