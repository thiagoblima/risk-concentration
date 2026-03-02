package com.company.risk.infrastructure.adapters.inbound.rest;

import com.company.risk.domain.port.inbound.CreateLoanUseCase;
import com.company.risk.infrastructure.adapters.inbound.rest.dto.CreateLoanRequest;
import com.company.risk.infrastructure.adapters.inbound.rest.mapper.LoanMapper;
import io.smallrye.mutiny.Uni;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/loans")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class LoanResource {
    
    private final CreateLoanUseCase createLoanUseCase;
    private final LoanMapper mapper;
    
    public LoanResource(CreateLoanUseCase createLoanUseCase, LoanMapper mapper) {
        this.createLoanUseCase = createLoanUseCase;
        this.mapper = mapper;
    }
    
    @POST
    public Uni<Response> createLoan(@Valid CreateLoanRequest request) {
        return createLoanUseCase
            .execute(mapper.toCommand(request))
            .map(mapper::toResponse)
            .map(response -> Response.status(201).entity(response).build());
    }
}
