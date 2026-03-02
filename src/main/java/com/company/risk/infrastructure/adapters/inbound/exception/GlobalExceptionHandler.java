package com.company.risk.infrastructure.adapters.inbound.exception;

import jakarta.ws.rs.core.Response;

public abstract class GlobalExceptionHandler {
    
    protected Response buildErrorResponse(int status, String error, String message) {
        return Response
            .status(status)
            .entity(new ErrorResponse(error, message))
            .build();
    }
    
    record ErrorResponse(String error, String message) {}
}
