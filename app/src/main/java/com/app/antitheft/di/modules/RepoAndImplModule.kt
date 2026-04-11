package com.app.antitheft.di

import com.app.antitheft.data.alarm.AlarmPlayer
import com.app.antitheft.data.local.DetectionPreferences
import com.app.antitheft.data.repository.implementation.AntiTheftRepositoryImpl
import com.app.antitheft.domain.repository.AntiTheftRepository
import org.koin.dsl.module

val repoAndImplModule = module {
    single { AlarmPlayer(get()) }

    single { DetectionPreferences(get()) }

    single<AntiTheftRepository> { AntiTheftRepositoryImpl(get(), get()) }
}