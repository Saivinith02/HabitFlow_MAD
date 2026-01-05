package uk.ac.tees.mad.s3518118.viewmodel;

import android.content.Context;
import androidx.biometric.BiometricManager;
import androidx.lifecycle.ViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import dagger.hilt.android.qualifiers.ApplicationContext;
import kotlinx.coroutines.flow.StateFlow;
import uk.ac.tees.mad.s3518118.data.notification.ReminderScheduler;
import uk.ac.tees.mad.s3518118.data.repository.AuthRepository;
import uk.ac.tees.mad.s3518118.data.repository.NotificationRepository;
import uk.ac.tees.mad.s3518118.utils.ThemeManager;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\u001a\u001a\u00020\u0018J\u0006\u0010\u001b\u001a\u00020\u0018J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002J\b\u0010!\u001a\u00020\u0018H\u0002J\u001c\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0#2\u0006\u0010$\u001a\u00020\u001dH\u0002J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u001dH\u0002J\u0006\u0010&\u001a\u00020\u0018J\u0006\u0010\'\u001a\u00020\u0018J\u0006\u0010(\u001a\u00020\u0018J\u000e\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020\u00182\u0006\u0010*\u001a\u00020+J\u000e\u0010-\u001a\u00020\u00182\u0006\u0010*\u001a\u00020+J\u0016\u0010.\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\n \u0016*\u0004\u0018\u00010\u00150\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006/"}, d2 = {"Luk/ac/tees/mad/s3518118/viewmodel/SettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "context", "Landroid/content/Context;", "authRepository", "Luk/ac/tees/mad/s3518118/data/repository/AuthRepository;", "notificationRepository", "Luk/ac/tees/mad/s3518118/data/repository/NotificationRepository;", "reminderScheduler", "Luk/ac/tees/mad/s3518118/data/notification/ReminderScheduler;", "themeManager", "Luk/ac/tees/mad/s3518118/utils/ThemeManager;", "(Landroid/content/Context;Luk/ac/tees/mad/s3518118/data/repository/AuthRepository;Luk/ac/tees/mad/s3518118/data/repository/NotificationRepository;Luk/ac/tees/mad/s3518118/data/notification/ReminderScheduler;Luk/ac/tees/mad/s3518118/utils/ThemeManager;)V", "_settingsState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Luk/ac/tees/mad/s3518118/viewmodel/SettingsState;", "settingsState", "Lkotlinx/coroutines/flow/StateFlow;", "getSettingsState", "()Lkotlinx/coroutines/flow/StateFlow;", "sharedPrefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "checkBiometricAvailability", "", "deleteAccount", "dismissDeleteDialog", "dismissTimePicker", "formatTime", "", "hour", "", "minute", "loadSettings", "parseTime", "Lkotlin/Pair;", "timeString", "scheduleReminder", "showDeleteAccountDialog", "showTimePicker", "signOut", "toggleBiometric", "enabled", "", "toggleDarkMode", "toggleNotifications", "updateNotificationTime", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class SettingsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull
    private final uk.ac.tees.mad.s3518118.data.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull
    private final uk.ac.tees.mad.s3518118.data.repository.NotificationRepository notificationRepository = null;
    @org.jetbrains.annotations.NotNull
    private final uk.ac.tees.mad.s3518118.data.notification.ReminderScheduler reminderScheduler = null;
    @org.jetbrains.annotations.NotNull
    private final uk.ac.tees.mad.s3518118.utils.ThemeManager themeManager = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<uk.ac.tees.mad.s3518118.viewmodel.SettingsState> _settingsState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<uk.ac.tees.mad.s3518118.viewmodel.SettingsState> settingsState = null;
    private final android.content.SharedPreferences sharedPrefs = null;
    
    @javax.inject.Inject
    public SettingsViewModel(@dagger.hilt.android.qualifiers.ApplicationContext
    @org.jetbrains.annotations.NotNull
    android.content.Context context, @org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.data.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.data.repository.NotificationRepository notificationRepository, @org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.data.notification.ReminderScheduler reminderScheduler, @org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.utils.ThemeManager themeManager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<uk.ac.tees.mad.s3518118.viewmodel.SettingsState> getSettingsState() {
        return null;
    }
    
    private final void loadSettings() {
    }
    
    private final void checkBiometricAvailability() {
    }
    
    public final void toggleNotifications(boolean enabled) {
    }
    
    public final void toggleDarkMode(boolean enabled) {
    }
    
    public final void toggleBiometric(boolean enabled) {
    }
    
    public final void showTimePicker() {
    }
    
    public final void dismissTimePicker() {
    }
    
    public final void updateNotificationTime(int hour, int minute) {
    }
    
    private final void scheduleReminder(java.lang.String timeString) {
    }
    
    private final java.lang.String formatTime(int hour, int minute) {
        return null;
    }
    
    private final kotlin.Pair<java.lang.Integer, java.lang.Integer> parseTime(java.lang.String timeString) {
        return null;
    }
    
    public final void showDeleteAccountDialog() {
    }
    
    public final void dismissDeleteDialog() {
    }
    
    public final void deleteAccount() {
    }
    
    public final void signOut() {
    }
}