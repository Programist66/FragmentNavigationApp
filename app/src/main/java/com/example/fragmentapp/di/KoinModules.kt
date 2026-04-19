package com.example.fragmentapp.di

import com.example.fragmentapp.data.repository.CalculatorRepositoryImpl
import com.example.fragmentapp.domain.repository.CalculatorRepository
import com.example.fragmentapp.domain.usecase.EvaluateExpressionUseCase
import com.example.fragmentapp.presentation.viewmodel.CalculatorViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val dataModule = module {
    single<CalculatorRepository> { CalculatorRepositoryImpl() }
}

val domainModule = module {
    factory { EvaluateExpressionUseCase(get()) }
}

val presentationModule = module {
    viewModel { CalculatorViewModel(get()) }
}
