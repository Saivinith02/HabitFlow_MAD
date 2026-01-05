package uk.ac.tees.mad.s3518118.utils;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.core.content.ContextCompat;
import com.google.android.gms.location.ActivityRecognition;
import com.google.android.gms.location.ActivityRecognitionClient;
import dagger.hilt.android.qualifiers.ApplicationContext;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\b\b\u0002\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\tJ\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020!J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020$J\u0006\u0010&\u001a\u00020$R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\'"}, d2 = {"Luk/ac/tees/mad/s3518118/utils/MotionTracker;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "_currentActivity", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_stepCount", "", "activityRecognitionClient", "Lcom/google/android/gms/location/ActivityRecognitionClient;", "currentActivity", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentActivity", "()Lkotlinx/coroutines/flow/StateFlow;", "initialStepCount", "Ljava/lang/Integer;", "sensorManager", "Landroid/hardware/SensorManager;", "sessionStartSteps", "stepCount", "getStepCount", "stepCounterSensor", "Landroid/hardware/Sensor;", "stepListener", "Landroid/hardware/SensorEventListener;", "calculateCalories", "steps", "weightKg", "", "calculateDistance", "hasActivityRecognitionPermission", "", "isStepCounterAvailable", "resetStepCount", "", "startStepCounting", "stopStepCounting", "app_debug"})
public final class MotionTracker {
    @org.jetbrains.annotations.NotNull
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull
    private final android.hardware.SensorManager sensorManager = null;
    @org.jetbrains.annotations.Nullable
    private final android.hardware.Sensor stepCounterSensor = null;
    @org.jetbrains.annotations.NotNull
    private final com.google.android.gms.location.ActivityRecognitionClient activityRecognitionClient = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Integer> _stepCount = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> stepCount = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _currentActivity = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> currentActivity = null;
    @org.jetbrains.annotations.Nullable
    private java.lang.Integer initialStepCount;
    private int sessionStartSteps = 0;
    @org.jetbrains.annotations.NotNull
    private final android.hardware.SensorEventListener stepListener = null;
    
    @javax.inject.Inject
    public MotionTracker(@dagger.hilt.android.qualifiers.ApplicationContext
    @org.jetbrains.annotations.NotNull
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> getStepCount() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getCurrentActivity() {
        return null;
    }
    
    public final boolean hasActivityRecognitionPermission() {
        return false;
    }
    
    public final void startStepCounting() {
    }
    
    public final void stopStepCounting() {
    }
    
    public final void resetStepCount() {
    }
    
    public final boolean isStepCounterAvailable() {
        return false;
    }
    
    public final double calculateDistance(int steps) {
        return 0.0;
    }
    
    public final int calculateCalories(int steps, double weightKg) {
        return 0;
    }
}