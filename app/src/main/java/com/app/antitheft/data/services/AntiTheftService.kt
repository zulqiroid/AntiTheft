package com.app.antitheft.data.services

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat
import com.app.antitheft.MainActivity
import com.app.antitheft.data.alarm.AlarmPlayer
import com.app.antitheft.data.detectors.*
import com.app.antitheft.domain.models.DetectionMode
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject
import com.app.antitheft.data.local.DetectionPreferences
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel

class AntiTheftService : Service() {

    private val serviceScope = CoroutineScope(
         SupervisorJob() + Dispatchers.IO
    )

    private val prefs: DetectionPreferences by inject()
    private val alarmPlayer: AlarmPlayer by inject()
    private val chargerDetector: ChargerDetector by inject()
    private val motionDetector: MotionDetector by inject()
    private val pocketDetector: PocketDetector by inject()
    private val lockMonitor: LockMonitor by inject()

    private var isAlarmRunning = false
    private val activeModes = mutableSetOf<DetectionMode>()

    override fun onCreate() {
        super.onCreate()

        createNotificationChannel()

        chargerDetector.setCallback { reason ->
            triggerAlarm(reason)
        }

        motionDetector.setCallback { reason ->
            triggerAlarm(reason)
        }

        pocketDetector.setCallback { reason ->
            triggerAlarm(reason)
        }

        lockMonitor.setCallback {
            stopAlarm()
        }

        restoreModesFromPrefs()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

        startForeground(
            AntiTheftServiceContract.NOTIFICATION_ID,
            createNotification()
        )

        when (intent?.action) {

            AntiTheftServiceContract.ACTION_START_MODE -> {
                val mode = getMode(intent)
                mode?.let { startMode(it) }
            }

            AntiTheftServiceContract.ACTION_STOP_MODE -> {
                val mode = getMode(intent)
                mode?.let { stopMode(it) }
            }

            AntiTheftServiceContract.ACTION_STOP_ALL -> {
                stopAllModes()
            }
        }

        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun startMode(mode: DetectionMode) {
        if (activeModes.contains(mode)) return

        activeModes.add(mode)

        when (mode) {
            DetectionMode.POCKET -> {
                pocketDetector.start(
                    activeModes = activeModes,
                    isAlarmRunning = { isAlarmRunning }
                )
            }
            DetectionMode.CHARGER -> {
                chargerDetector.start(activeModes)
            }
            DetectionMode.MOTION -> {
                motionDetector.start(
                    activeModes = activeModes,
                    isAlarmRunning = { isAlarmRunning }
                )
            }
        }

        updateNotification()
    }

    private fun stopMode(mode: DetectionMode) {
        if (!activeModes.contains(mode)) return

        activeModes.remove(mode)

        when (mode) {
            DetectionMode.POCKET -> {
                pocketDetector.stop()
                stopAlarm()
            }
            DetectionMode.CHARGER -> {
                chargerDetector.stop()
                stopAlarm()
            }
            DetectionMode.MOTION -> {
                motionDetector.stop()
                stopAlarm()
            }
        }

        if (activeModes.isEmpty()) {
            stopSelf()
        } else {
            updateNotification()
        }
    }

    private fun stopAllModes() {
        activeModes.clear()
        stopSelf()
    }

    private fun getMode(intent: Intent): DetectionMode? {
        val modeName = intent.getStringExtra(AntiTheftServiceContract.EXTRA_MODE)
        return try {
            DetectionMode.valueOf(modeName ?: return null)
        } catch (e: Exception) {
            null
        }
    }

    private fun updateNotification() {
        val notification = createNotification()
        val manager = getSystemService(NotificationManager::class.java)
        manager.notify(
            AntiTheftServiceContract.NOTIFICATION_ID,
            notification
        )
    }

    private fun createNotification(): Notification {
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        val modesText = if (activeModes.isEmpty()) {
            "No active protection"
        } else {
            buildString {
                append("Active: ")

                activeModes.forEachIndexed { index, mode ->
                    append(
                        when (mode) {
                            DetectionMode.POCKET -> "Pocket"
                            DetectionMode.CHARGER -> "Charger"
                            DetectionMode.MOTION -> "Motion"
                        }
                    )
                    if (index != activeModes.size - 1) append(" • ")
                }
            }
        }

        val statusText = if (isAlarmRunning) {
            "🚨 Alarm Active — Unlock device to stop"
        } else {
            modesText
        }

        return NotificationCompat.Builder(this, AntiTheftServiceContract.NOTIFICATION_CHANNEL_ID)
            .setContentTitle("Anti-Theft Protection")
            .setContentText(statusText)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentIntent(pendingIntent)
            .setOngoing(true)
            .build()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                AntiTheftServiceContract.NOTIFICATION_CHANNEL_ID,
                AntiTheftServiceContract.NOTIFICATION_CHANNEL_NAME,
                NotificationManager.IMPORTANCE_LOW
            )

            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }

    private fun restoreModesFromPrefs() {

        serviceScope.launch {
            prefs.pocketEnabled.collect { enabled ->
                if (enabled) startMode(DetectionMode.POCKET)
            }
        }

        serviceScope.launch {
            prefs.chargerEnabled.collect { enabled ->
                if (enabled) startMode(DetectionMode.CHARGER)
            }
        }

        serviceScope.launch {
            prefs.motionEnabled.collect { enabled ->
                if (enabled) startMode(DetectionMode.MOTION)
            }
        }
    }

    private fun triggerAlarm(reason: String) {
        if (isAlarmRunning) return

        isAlarmRunning = true
        alarmPlayer.start()

        lockMonitor.start()

        Log.d("AntiTheftService", "Alarm triggered بسبب: $reason")

        updateNotification()
    }

    private fun stopAlarm() {
        if (!isAlarmRunning) return

        isAlarmRunning = false
        alarmPlayer.stop()

        lockMonitor.stop()

        Log.d("AntiTheftService", "Alarm stopped")

        updateNotification()
    }

    override fun onDestroy() {
        super.onDestroy()
        serviceScope.cancel()
        stopAlarm()
    }
}