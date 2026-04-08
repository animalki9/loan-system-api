package com.example.loansystem.controller

import com.example.loansystem.model.Loan
import com.example.loansystem.service.LoanService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.ExampleObject
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/loans")
@Tag(name = "Loan API", description = "CRUD operations for loans")
class LoanController(private val service: LoanService) {

    @GetMapping
    @Operation(summary = "Get all loans", description = "Returns a list of all loans")
    fun getAll(): List<Loan> = service.getAll()

    @GetMapping("/{id}")
    @Operation(summary = "Get one loan", description = "Returns one loan by ID")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Loan found"),
            ApiResponse(responseCode = "404", description = "Loan not found")
        ]
    )
    fun getOne(
        @Parameter(description = "Loan ID", example = "1")
        @PathVariable id: Long
    ): Loan = service.getOne(id)

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Register a loan", description = "Creates a new loan")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
        description = "Loan payload",
        required = true,
        content = [Content(
            schema = Schema(implementation = Loan::class),
            examples = [ExampleObject(
                name = "Loan example",
                value = "{\"borrowerName\":\"Ani Malki\",\"email\":\"ani@example.com\",\"amount\":15000.00,\"interestRate\":5.5,\"startDate\":\"2026-04-04\",\"endDate\":\"2027-04-04\",\"status\":\"ACTIVE\"}"
            )]
        )]
    )
    fun create(@RequestBody loan: Loan): Loan = service.create(loan)

    @PutMapping("/{id}")
    @Operation(summary = "Update a loan", description = "Updates an existing loan")
    fun update(
        @Parameter(description = "Loan ID", example = "1")
        @PathVariable id: Long,
        @RequestBody loan: Loan
    ): Loan = service.update(id, loan)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a loan", description = "Deletes a loan by ID")
    fun delete(
        @Parameter(description = "Loan ID", example = "1")
        @PathVariable id: Long
    ) = service.delete(id)
}
