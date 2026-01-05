package uk.ac.tees.mad.s3518118.data.notification;

import android.content.Context;
import androidx.work.*;
import dagger.hilt.android.qualifiers.ApplicationContext;
import uk.ac.tees.mad.s3518118.data.repository.NotificationRepository;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Luk/ac/tees/mad/s3518118/data/notification/ReminderScheduler;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "cancelDailyReminder", "", "scheduleDailyReminder", "hour", "", "minute", "app_debug"})
public final class ReminderScheduler {
    @org.jetbrains.annotations.NotNull
    private final android.content.Context context = null;
    
    @javax.inject.Inject
    public ReminderScheduler(@dagger.hilt.android.qualifiers.ApplicationContext
    @org.jetbrains.annotations.NotNull
    android.content.Context context) {
        super();
    }
    
    public final void scheduleDailyReminder(int hour, int minute) {
    }
    
    public final void cancelDailyReminder() {
    }
}