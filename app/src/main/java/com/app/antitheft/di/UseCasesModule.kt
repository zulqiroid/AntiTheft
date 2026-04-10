package com.app.antitheft.di

import com.app.antitheft.domain.useCases.StartDetectionUseCase
import com.app.antitheft.domain.useCases.StopDetectionUseCase
import org.koin.dsl.module

val useCasesModule = module {
    single { StartDetectionUseCase(get()) }
    single { StopDetectionUseCase(get()) }
}