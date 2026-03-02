package com.company.risk.infrastructure.adapters.inbound.rest.dto;

public record ErrorResponse(
    String error,
    String message
) {
}
