package com.example.loansystem.model

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDate

@Entity
@Table(name = "loans")
@Schema(description = "Loan entity")
data class Loan(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Loan ID", example = "1")
    val id: Long = 0,

    @Schema(description = "Borrower full name", example = "Ani Malki")
    var borrowerName: String,

    @Schema(description = "Borrower email", example = "ani@example.com")
    var email: String,

    @Schema(description = "Loan amount", example = "15000.00")
    var amount: BigDecimal,

    @Schema(description = "Interest rate", example = "5.5")
    var interestRate: Double,

    @Schema(description = "Loan start date", example = "2026-04-04")
    var startDate: LocalDate,

    @Schema(description = "Loan end date", example = "2027-04-04")
    var endDate: LocalDate,

    @Schema(description = "Loan status", example = "ACTIVE")
    var status: String
)
