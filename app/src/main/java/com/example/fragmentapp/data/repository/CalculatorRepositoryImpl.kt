package com.example.fragmentapp.data.repository

import com.example.fragmentapp.domain.repository.CalculatorRepository
import net.objecthunter.exp4j.ExpressionBuilder

class CalculatorRepositoryImpl : CalculatorRepository {
    override fun evaluate(expression: String): Double {
        return try {
            val expr = ExpressionBuilder(expression).build()
            expr.evaluate()
        } catch (e: Exception) {
            throw IllegalArgumentException("Ошибка в выражении: ${e.message}")
        }
    }
}
