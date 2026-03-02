package com.company.risk.infrastructure.adapters.inbound.rest;

import com.company.risk.domain.port.inbound.exception.ConcentrationLimitExceededException;
import com.company.risk.infrastructure.adapters.inbound.rest.dto.ErrorResponse;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ConcentrationExceptionMapper implements ExceptionMapper<ConcentrationLimitExceededException> {
    
    @Override
    public Response toResponse(ConcentrationLimitExceededException exception) {
        return Response
            .status(422)
            .entity(new ErrorResponse("CONCENTRATION_LIMIT_EXCEEDED", exception.getMessage()))
            .build();
    }
}
