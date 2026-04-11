package com.app.antitheft.data.detectors

import android.content.Context
import android.hardware.*
import android.os.Handler
import android.os.Looper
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

    private var nearStartTime = 0L
    private var farStartTime = 0L

    private val ARMING_DELAY = 1000L   // 1 second
    private val TRIGGER_DELAY = 800L   // 0.8 second
    private val handler = Handler(Looper.getMainLooper())

    private var armRunnable: Runnable? = null
    private var triggerRunnable: Runnable? = null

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

                    // Cancel trigger (if going back to pocket)
                    triggerRunnable?.let { handler.removeCallbacks(it) }

                    // Start arming
                    if (!isArmed) {

                        armRunnable?.let { handler.removeCallbacks(it) }

                        armRunnable = Runnable {
                            Log.d("PocketDetector", "Stable covered → armed")
                            isArmed = true
                        }

                        handler.postDelayed(armRunnable!!, ARMING_DELAY)
                    }

                } else {

                    // Cancel arming
                    armRunnable?.let { handler.removeCallbacks(it) }

                    // Start trigger check
                    if (isArmed) {

                        triggerRunnable?.let { handler.removeCallbacks(it) }

                        triggerRunnable = Runnable {
                            Log.d("PocketDetector", "Stable uncovered → triggering")
                            onTrigger?.invoke("Pocket Removed")
                            isArmed = false
                        }

                        handler.postDelayed(triggerRunnable!!, TRIGGER_DELAY)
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

        armRunnable?.let { handler.removeCallbacks(it) }
        triggerRunnable?.let { handler.removeCallbacks(it) }

        listener = null
        isArmed = false
    }
}