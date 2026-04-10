package com.app.antitheft.di

import com.app.antitheft.domain.useCases.*
import org.koin.dsl.module

val useCasesModule = module {
    single { StartDetectionUseCase(get()) }
    single { StopDetectionUseCase(get()) }
    single { ObservePocketUseCase(get()) }
    single { ObserveChargerUseCase(get()) }
    single { ObserveMotionUseCase(get()) }

    single { SetPocketEnabledUseCase(get()) }
    single { SetChargerEnabledUseCase(get()) }
    single { SetMotionEnabledUseCase(get()) }
}