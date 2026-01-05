package uk.ac.tees.mad.s3518118.utils

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.core.content.ContextCompat
import com.google.android.gms.location.ActivityRecognition
import com.google.android.gms.location.ActivityRecognitionClient
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MotionTracker @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val stepCounterSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)
    private val activityRecognitionClient: ActivityRecognitionClient = ActivityRecognition.getClient(context)

    private val _stepCount = MutableStateFlow(0)
    val stepCount: StateFlow<Int> = _stepCount.asStateFlow()

    private val _currentActivity = MutableStateFlow("UNKNOWN")
    val currentActivity: StateFlow<String> = _currentActivity.asStateFlow()

    private var initialStepCount: Int? = null
    private var sessionStartSteps = 0

    private val stepListener = object : SensorEventListener {
        override fun onSensorChanged(event: SensorEvent?) {
            event?.let {
                if (it.sensor.type == Sensor.TYPE_STEP_COUNTER) {
                    val totalSteps = it.values[0].toInt()

                    if (initialStepCount == null) {
                        initialStepCount = totalSteps
                        sessionStartSteps = totalSteps
                    }

                    val sessionSteps = totalSteps - sessionStartSteps
                    _stepCount.value = sessionSteps
                }
            }
        }

        override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
    }

    fun hasActivityRecognitionPermission(): Boolean {
        return if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACTIVITY_RECOGNITION
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    fun startStepCounting() {
        stepCounterSensor?.let {
            sensorManager.registerListener(
                stepListener,
                it,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        }
    }

    fun stopStepCounting() {
        sensorManager.unregisterListener(stepListener)
    }

    fun resetStepCount() {
        initialStepCount?.let {
            sessionStartSteps = it + _stepCount.value
        }
        _stepCount.value = 0
    }

    fun isStepCounterAvailable(): Boolean {
        return stepCounterSensor != null
    }

    fun calculateDistance(steps: Int): Double {
        val meters = steps * 0.762
        return meters / 1000.0
    }

    fun calculateCalories(steps: Int, weightKg: Double = 70.0): Int {
        return (steps * 0.04 * weightKg).toInt()
    }
}