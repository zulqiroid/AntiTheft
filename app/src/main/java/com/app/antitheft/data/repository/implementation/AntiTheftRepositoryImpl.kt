package com.app.antitheft.data.repository.implementation

import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat
import com.app.antitheft.data.local.DetectionPreferences
import com.app.antitheft.data.services.AntiTheftService
import com.app.antitheft.data.services.AntiTheftServiceContract
import com.app.antitheft.domain.models.DetectionMode
import com.app.antitheft.domain.repository.AntiTheftRepository

class AntiTheftRepositoryImpl(
    private val context: Context,
    private val prefs: DetectionPreferences
) : AntiTheftRepository {

    override fun startDetection(mode: DetectionMode) {
        val intent = Intent(context, AntiTheftService::class.java).apply {
            action = AntiTheftServiceContract.ACTION_START_MODE
            putExtra(AntiTheftServiceContract.EXTRA_MODE, mode.name)
        }

        ContextCompat.startForegroundService(context, intent)
    }

    override fun stopDetection(mode: DetectionMode) {
        val intent = Intent(context, AntiTheftService::class.java).apply {
            action = AntiTheftServiceContract.ACTION_STOP_MODE
            putExtra(AntiTheftServiceContract.EXTRA_MODE, mode.name)
        }

        ContextCompat.startForegroundService(context, intent)
    }


    override fun observePocket() = prefs.pocketEnabled
    override fun observeCharger() = prefs.chargerEnabled
    override fun observeMotion() = prefs.motionEnabled

    // -----------------------------
    // DataStore Setters
    // -----------------------------

    override suspend fun setPocketEnabled(value: Boolean) {
        prefs.setPocketEnabled(value)
    }

    override suspend fun setChargerEnabled(value: Boolean) {
        prefs.setChargerEnabled(value)
    }

    override suspend fun setMotionEnabled(value: Boolean) {
        prefs.setMotionEnabled(value)
    }
}