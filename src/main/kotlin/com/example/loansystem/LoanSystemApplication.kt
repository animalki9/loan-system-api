package com.example.loansystem

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class LoanSystemApplication

fun main(args: Array<String>) {
    runApplication<LoanSystemApplication>(*args)
}
