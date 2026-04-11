package com.app.antitheft.di

import com.app.antitheft.data.detectors.*
import org.koin.dsl.module

val detectorModule = module {
    factory { ChargerDetector(get()) }
    factory { MotionDetector(get()) }
    factory { PocketDetector(get()) }
    factory { LockMonitor(get()) }
}