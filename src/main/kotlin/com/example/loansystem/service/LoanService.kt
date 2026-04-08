package com.example.loansystem.service

import com.example.loansystem.model.Loan
import com.example.loansystem.repository.LoanRepository
import org.springframework.stereotype.Service

@Service
class LoanService(private val repo: LoanRepository) {

    fun getAll(): List<Loan> = repo.findAll()

    fun getOne(id: Long): Loan = repo.findById(id).orElseThrow {
        RuntimeException("Loan with id $id not found")
    }

    fun create(loan: Loan): Loan = repo.save(loan)

    fun update(id: Long, updated: Loan): Loan {
        val loan = getOne(id)
        loan.borrowerName = updated.borrowerName
        loan.email = updated.email
        loan.amount = updated.amount
        loan.interestRate = updated.interestRate
        loan.startDate = updated.startDate
        loan.endDate = updated.endDate
        loan.status = updated.status
        return repo.save(loan)
    }

    fun delete(id: Long) {
        repo.deleteById(id)
    }
}
