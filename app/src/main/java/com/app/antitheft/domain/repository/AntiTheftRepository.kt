package com.app.antitheft.domain.repository

import com.app.antitheft.domain.models.DetectionMode
import kotlinx.coroutines.flow.Flow


interface AntiTheftRepository {

    fun startDetection(mode: DetectionMode)

    fun stopDetection(mode: DetectionMode)


    // ✅ NEW (for persistence)
    fun observePocket(): Flow<Boolean>
    fun observeCharger(): Flow<Boolean>
    fun observeMotion(): Flow<Boolean>

    suspend fun setPocketEnabled(value: Boolean)
    suspend fun setChargerEnabled(value: Boolean)
    suspend fun setMotionEnabled(value: Boolean)
}