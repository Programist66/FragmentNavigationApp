package com.example.fragmentapp.domain.repository

interface CalculatorRepository {
    fun evaluate(expression: String): Double
}
