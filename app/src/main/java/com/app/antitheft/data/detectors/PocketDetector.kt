package com.app.antitheft.data.detectors

import android.content.Context
import android.hardware.*
import android.util.Log
import com.app.antitheft.domain.models.DetectionMode

class PocketDetector(
    private val context: Context,
 ) {
    private var onTrigger: ((String) -> Unit)? = null

    fun setCallback(callback: (String) -> Unit) {
        this.onTrigger = callback
    }
    private var sensorManager: SensorManager? = null
    private var proximitySensor: Sensor? = null
    private var listener: SensorEventListener? = null

    private var isArmed = false

    fun start(
        activeModes: Set<DetectionMode>,
        isAlarmRunning: () -> Boolean
    ) {

        if (listener != null) return

        sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        proximitySensor = sensorManager?.getDefaultSensor(Sensor.TYPE_PROXIMITY)

        if (proximitySensor == null) {
            Log.d("PocketDetector", "No proximity sensor found")
            return
        }

        listener = object : SensorEventListener {

            override fun onSensorChanged(event: SensorEvent?) {

                if (!activeModes.contains(DetectionMode.POCKET)) return
                if (isAlarmRunning()) return

                val distance = event?.values?.get(0) ?: return
                val isNear = distance < (proximitySensor?.maximumRange ?: 0f)

                if (isNear) {
                    if (!isArmed) {
                        Log.d("PocketDetector", "Covered → armed")
                        isArmed = true
                    }
                } else {
                    if (isArmed) {
                        Log.d("PocketDetector", "Uncovered → triggering")
                        onTrigger?.invoke("Pocket Removed")
                    }
                }
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }

        sensorManager?.registerListener(
            listener,
            proximitySensor,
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
        isArmed = false
    }
}