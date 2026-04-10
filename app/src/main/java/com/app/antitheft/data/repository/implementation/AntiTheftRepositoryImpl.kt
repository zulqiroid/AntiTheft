package com.app.antitheft.data.repository.implementation

import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat
import com.app.antitheft.data.services.AntiTheftService
import com.app.antitheft.domain.models.DetectionMode
import com.app.antitheft.domain.repository.AntiTheftRepository

class AntiTheftRepositoryImpl(
    private val context: Context
) : AntiTheftRepository {

    override fun startDetection(mode: DetectionMode) {
        val intent = Intent(context, AntiTheftService::class.java)
        intent.putExtra("MODE", mode.name)

        ContextCompat.startForegroundService(context, intent)
    }

    override fun stopDetection(mode: DetectionMode) {
        val intent = Intent(context, AntiTheftService::class.java)
        context.stopService(intent)
    }
}