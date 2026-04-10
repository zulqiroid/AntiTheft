package com.app.antitheft.data.detectors

import android.content.Context
import android.hardware.*
import android.util.Log
import com.app.antitheft.domain.models.DetectionMode
import kotlin.math.sqrt

class MotionDetector(
    private val context: Context,
 ) {
    private var onTrigger: ((String) -> Unit)? = null

    fun setCallback(callback: (String) -> Unit) {
        this.onTrigger = callback
    }
    private var sensorManager: SensorManager? = null
    private var accelerometer: Sensor? = null
    private var listener: SensorEventListener? = null

    private var lastMovementTime = 0L

    private val MOTION_THRESHOLD = 15
    private val MOTION_DURATION = 500L

    fun start(activeModes: Set<DetectionMode>, isAlarmRunning: () -> Boolean) {

        if (listener != null) return

        sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        accelerometer = sensorManager?.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

        if (accelerometer == null) {
            Log.d("MotionDetector", "No accelerometer found")
            return
        }

        listener = object : SensorEventListener {

            override fun onSensorChanged(event: SensorEvent?) {

                if (!activeModes.contains(DetectionMode.MOTION)) return
                if (isAlarmRunning()) return

                val x = event?.values?.get(0) ?: 0f
                val y = event?.values?.get(1) ?: 0f
                val z = event?.values?.get(2) ?: 0f

                val movement = sqrt((x * x + y * y + z * z).toDouble())
                val currentTime = System.currentTimeMillis()

                if (movement > MOTION_THRESHOLD) {

                    if (lastMovementTime == 0L) {
                        lastMovementTime = currentTime
                    }

                    val duration = currentTime - lastMovementTime

                    if (duration > MOTION_DURATION) {
                        Log.d("MotionDetector", "Sustained motion detected")
                        onTrigger?.invoke("Motion Detected")
                    }

                } else {
                    lastMovementTime = 0L
                }
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }

        sensorManager?.registerListener(
            listener,
            accelerometer,
            SensorManager.SENSOR_DELAY_NORMAL
        )
    }

    fun stop() {
        try {
            listener?.let {
                sensorManager?.unregisterListener(it)
            }
        } catch (_: Exception) {}

        listener = null
        lastMovementTime = 0L
    }
}