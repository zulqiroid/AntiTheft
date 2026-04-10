package com.app.antitheft.data.detectors

import android.content.*
import android.os.BatteryManager
import android.util.Log
import com.app.antitheft.domain.models.DetectionMode

class ChargerDetector(
    private val context: Context,
 ) {
    private var onTrigger: ((String) -> Unit)? = null

    fun setCallback(callback: (String) -> Unit) {
        this.onTrigger = callback
    }
    private var receiver: BroadcastReceiver? = null
    private var isArmed = false

    fun start(activeModes: Set<DetectionMode>) {
        if (receiver != null) return

        val batteryStatus = context.registerReceiver(
            null,
            IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        )

        val isCharging =
            batteryStatus?.getIntExtra(BatteryManager.EXTRA_PLUGGED, -1) != 0

        isArmed = isCharging == true

        receiver = object : BroadcastReceiver() {
            override fun onReceive(ctx: Context?, intent: Intent?) {

                if (!activeModes.contains(DetectionMode.CHARGER)) return

                when (intent?.action) {

                    Intent.ACTION_POWER_DISCONNECTED -> {
                        if (isArmed) {
                            Log.d("ChargerDetector", "Charger removed")
                            onTrigger?.invoke("Charger Removed")
                        }
                    }

                    Intent.ACTION_POWER_CONNECTED -> {
                        isArmed = true
                    }
                }
            }
        }

        val filter = IntentFilter().apply {
            addAction(Intent.ACTION_POWER_DISCONNECTED)
            addAction(Intent.ACTION_POWER_CONNECTED)
        }

        context.registerReceiver(receiver, filter)
    }

    fun stop() {
        try {
            receiver?.let {
                context.unregisterReceiver(it)
            }
        } catch (_: Exception) {}

        receiver = null
        isArmed = false
    }
}