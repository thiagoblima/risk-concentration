package com.company.risk.infrastructure.inbound.rest;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
class LoanResourceTest {
    
    @Test
    void shouldCreateLoanSuccessfully() {
        given()
            .contentType(ContentType.JSON)
            .body("""
                {
                    "amount": 1000.00,
                    "uf": "SP"
                }
                """)
        .when()
            .post("/loans")
        .then()
            .statusCode(201)
            .body("id", notNullValue())
            .body("amount", equalTo(1000.00f))
            .body("uf", equalTo("SP"))
            .body("createdAt", notNullValue());
    }
    
    @Test
    void shouldRejectLoanWhenConcentrationLimitExceeded() {
        // Primeiro empréstimo - SP com 10000
        given()
            .contentType(ContentType.JSON)
            .body("""
                {
                    "amount": 10000.00,
                    "uf": "SP"
                }
                """)
        .when()
            .post("/loans");
        
        // Segundo empréstimo - RJ com 5000 (total = 15000, RJ = 5000 = 33%)
        given()
            .contentType(ContentType.JSON)
            .body("""
                {
                    "amount": 5000.00,
                    "uf": "RJ"
                }
                """)
        .when()
            .post("/loans")
        .then()
            .statusCode(422)
            .body("error", equalTo("CONCENTRATION_LIMIT_EXCEEDED"))
            .body("message", containsString("RJ"))
            .body("message", containsString("10%"));
    }
    
    @Test
    void shouldRejectInvalidAmount() {
        given()
            .contentType(ContentType.JSON)
            .body("""
                {
                    "amount": -100.00,
                    "uf": "SP"
                }
                """)
        .when()
            .post("/loans")
        .then()
            .statusCode(400);
    }
    
    @Test
    void shouldRejectMissingUf() {
        given()
            .contentType(ContentType.JSON)
            .body("""
                {
                    "amount": 1000.00
                }
                """)
        .when()
            .post("/loans")
        .then()
            .statusCode(400);
    }
}
