package com.app.antitheft.domain.repository

import com.app.antitheft.domain.models.DetectionMode


interface AntiTheftRepository {

    fun startDetection(mode: DetectionMode)

    fun stopDetection(mode: DetectionMode)
}