package com.app.antitheft.di

import com.app.antitheft.presentation.screens.main.viewModels.MainViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelsModule = module {
    viewModel {
        MainViewModel(
            get(),
            get()
        )
    }
}