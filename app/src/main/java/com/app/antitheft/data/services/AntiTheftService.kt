package com.app.antitheft.data.services

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat

class AntiTheftService : Service() {

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

        val notification = createNotification()
        startForeground(1, notification)

        val mode = intent?.getStringExtra("MODE")

        when (mode) {
            "POCKET" -> {
                Log.d("AntiTheftService", "Pocket mode started")
                // will implement
            }
            "CHARGER" -> {
                Log.d("AntiTheftService", "Camera mode started")
                // will implement
            }
            "MOTION" -> {
                Log.d("AntiTheftService", "Motion mode started")
                // will implement
            }
        }

        return START_STICKY
    }
    override fun onBind(intent: Intent?): IBinder? = null

    private fun createNotification(): Notification {
        return NotificationCompat.Builder(this, "anti_theft_channel")
            .setContentTitle("Anti-Theft Active")
            .setContentText("Monitoring your device...")
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .build()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "anti_theft_channel",
                "Anti-Theft Service",
                NotificationManager.IMPORTANCE_LOW
            )

            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }
}