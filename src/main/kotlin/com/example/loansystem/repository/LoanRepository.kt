package com.example.loansystem.repository

import com.example.loansystem.model.Loan
import org.springframework.data.jpa.repository.JpaRepository

interface LoanRepository : JpaRepository<Loan, Long>
