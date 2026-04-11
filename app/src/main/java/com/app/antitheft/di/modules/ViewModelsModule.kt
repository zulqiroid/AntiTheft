package com.app.antitheft.di

import com.app.antitheft.presentation.screens.main.viewModels.MainViewModel
import com.app.antitheft.presentation.screens.splash.viewModel.SplashViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelsModule = module {

    viewModel {
        SplashViewModel()
    }

    viewModel {
        MainViewModel(
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
        )
    }

}