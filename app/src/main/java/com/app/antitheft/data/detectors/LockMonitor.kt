package com.app.antitheft.data.detectors

import android.content.*
import android.util.Log

class LockMonitor(
    private val context: Context,
 ) {
    private var onUnlock: (() -> Unit)? = null

    fun setCallback(callback: () -> Unit) {
        this.onUnlock = callback
    }
    private var receiver: BroadcastReceiver? = null
    private var isDeviceLocked = false

    fun start() {
        if (receiver != null) return

        receiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) {

                when (intent?.action) {

                    Intent.ACTION_SCREEN_OFF -> {
                        Log.d("LockMonitor", "Screen OFF → locked")
                        isDeviceLocked = true
                    }

                    Intent.ACTION_USER_PRESENT -> {
                        Log.d("LockMonitor", "User present (unlock)")

                        if (isDeviceLocked) {
                            Log.d("LockMonitor", "Valid unlock → stopping alarm")
                            onUnlock?.invoke()                        }
                    }
                }
            }
        }

        val filter = IntentFilter().apply {
            addAction(Intent.ACTION_SCREEN_OFF)
            addAction(Intent.ACTION_USER_PRESENT)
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
        isDeviceLocked = false
    }
}