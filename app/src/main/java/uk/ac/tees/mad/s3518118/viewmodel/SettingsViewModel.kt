package uk.ac.tees.mad.s3518118.viewmodel

import android.content.Context
import androidx.biometric.BiometricManager
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import uk.ac.tees.mad.s3518118.data.notification.ReminderScheduler
import uk.ac.tees.mad.s3518118.data.repository.AuthRepository
import uk.ac.tees.mad.s3518118.data.repository.NotificationRepository
import uk.ac.tees.mad.s3518118.utils.ThemeManager
import javax.inject.Inject

data class SettingsState(
    val notificationsEnabled: Boolean = true,
    val notificationTime: String = "09:00 AM",
    val darkModeEnabled: Boolean = false,
    val biometricEnabled: Boolean = false,
    val biometricAvailable: Boolean = false,
    val showDeleteDialog: Boolean = false,
    val showTimePicker: Boolean = false
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val authRepository: AuthRepository,
    private val notificationRepository: NotificationRepository,
    private val reminderScheduler: ReminderScheduler,
    private val themeManager: ThemeManager
) : ViewModel() {

    private val _settingsState = MutableStateFlow(SettingsState())
    val settingsState: StateFlow<SettingsState> = _settingsState.asStateFlow()

    private val sharedPrefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    init {
        loadSettings()
        checkBiometricAvailability()
    }

    private fun loadSettings() {
        val notificationTime = sharedPrefs.getString("notification_time", "09:00 AM") ?: "09:00 AM"
        val notificationsEnabled = sharedPrefs.getBoolean("notifications_enabled", true)
        val darkModeEnabled = themeManager.getCurrentTheme()

        _settingsState.value = _settingsState.value.copy(
            notificationsEnabled = notificationsEnabled,
            notificationTime = notificationTime,
            darkModeEnabled = darkModeEnabled,
            biometricEnabled = sharedPrefs.getBoolean("biometric_enabled", false)
        )

        if (notificationsEnabled) {
            scheduleReminder(notificationTime)
        }
    }

    private fun checkBiometricAvailability() {
        val biometricManager = BiometricManager.from(context)
        val canAuthenticate = biometricManager.canAuthenticate(
            BiometricManager.Authenticators.BIOMETRIC_STRONG or
                    BiometricManager.Authenticators.DEVICE_CREDENTIAL
        )

        _settingsState.value = _settingsState.value.copy(
            biometricAvailable = canAuthenticate == BiometricManager.BIOMETRIC_SUCCESS
        )
    }

    fun toggleNotifications(enabled: Boolean) {
        sharedPrefs.edit().putBoolean("notifications_enabled", enabled).apply()
        _settingsState.value = _settingsState.value.copy(notificationsEnabled = enabled)

        if (enabled) {
            viewModelScope.launch {
                notificationRepository.subscribeToTopic("daily_reminders")
                scheduleReminder(_settingsState.value.notificationTime)
            }
        } else {
            reminderScheduler.cancelDailyReminder()
        }
    }

    fun toggleDarkMode(enabled: Boolean) {
        themeManager.toggleTheme(enabled)
        _settingsState.value = _settingsState.value.copy(darkModeEnabled = enabled)
    }

    fun toggleBiometric(enabled: Boolean) {
        sharedPrefs.edit().putBoolean("biometric_enabled", enabled).apply()
        _settingsState.value = _settingsState.value.copy(biometricEnabled = enabled)
    }

    fun showTimePicker() {
        _settingsState.value = _settingsState.value.copy(showTimePicker = true)
    }

    fun dismissTimePicker() {
        _settingsState.value = _settingsState.value.copy(showTimePicker = false)
    }

    fun updateNotificationTime(hour: Int, minute: Int) {
        val timeString = formatTime(hour, minute)
        sharedPrefs.edit().putString("notification_time", timeString).apply()
        _settingsState.value = _settingsState.value.copy(
            notificationTime = timeString,
            showTimePicker = false
        )

        if (_settingsState.value.notificationsEnabled) {
            scheduleReminder(timeString)
        }
    }

    private fun scheduleReminder(timeString: String) {
        val (hour, minute) = parseTime(timeString)
        reminderScheduler.scheduleDailyReminder(hour, minute)
    }

    private fun formatTime(hour: Int, minute: Int): String {
        val amPm = if (hour >= 12) "PM" else "AM"
        val displayHour = when {
            hour == 0 -> 12
            hour > 12 -> hour - 12
            else -> hour
        }
        return String.format("%02d:%02d %s", displayHour, minute, amPm)
    }

    private fun parseTime(timeString: String): Pair<Int, Int> {
        // Parse "09:00 AM" format
        val parts = timeString.split(" ")
        val timeParts = parts[0].split(":")
        var hour = timeParts[0].toInt()
        val minute = timeParts[1].toInt()
        val amPm = parts[1]

        if (amPm == "PM" && hour != 12) {
            hour += 12
        } else if (amPm == "AM" && hour == 12) {
            hour = 0
        }

        return Pair(hour, minute)
    }

    fun showDeleteAccountDialog() {
        _settingsState.value = _settingsState.value.copy(showDeleteDialog = true)
    }

    fun dismissDeleteDialog() {
        _settingsState.value = _settingsState.value.copy(showDeleteDialog = false)
    }

    fun deleteAccount() {
        viewModelScope.launch {
            val userId = authRepository.currentUser?.uid
            if (userId != null) {
                authRepository.deleteUserAccount(userId)
            }
            reminderScheduler.cancelDailyReminder()
            authRepository.signOut()
        }
    }

    fun signOut() {
        reminderScheduler.cancelDailyReminder()
        authRepository.signOut()
    }
}