package com.example.fragmentapp.domain.usecase

import com.example.fragmentapp.domain.repository.CalculatorRepository

class EvaluateExpressionUseCase(private val repository: CalculatorRepository) {
    operator fun invoke(expression: String): Double {
        return repository.evaluate(expression)
    }
}
