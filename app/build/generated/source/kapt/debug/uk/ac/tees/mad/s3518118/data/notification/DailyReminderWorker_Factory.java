package uk.ac.tees.mad.s3518118.data.notification;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import uk.ac.tees.mad.s3518118.data.repository.HabitRepository;
import uk.ac.tees.mad.s3518118.data.repository.NotificationRepository;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class DailyReminderWorker_Factory {
  private final Provider<HabitRepository> habitRepositoryProvider;

  private final Provider<NotificationRepository> notificationRepositoryProvider;

  public DailyReminderWorker_Factory(Provider<HabitRepository> habitRepositoryProvider,
      Provider<NotificationRepository> notificationRepositoryProvider) {
    this.habitRepositoryProvider = habitRepositoryProvider;
    this.notificationRepositoryProvider = notificationRepositoryProvider;
  }

  public DailyReminderWorker get(Context appContext, WorkerParameters workerParams) {
    return newInstance(appContext, workerParams, habitRepositoryProvider.get(), notificationRepositoryProvider.get());
  }

  public static DailyReminderWorker_Factory create(
      Provider<HabitRepository> habitRepositoryProvider,
      Provider<NotificationRepository> notificationRepositoryProvider) {
    return new DailyReminderWorker_Factory(habitRepositoryProvider, notificationRepositoryProvider);
  }

  public static DailyReminderWorker newInstance(Context appContext, WorkerParameters workerParams,
      HabitRepository habitRepository, NotificationRepository notificationRepository) {
    return new DailyReminderWorker(appContext, workerParams, habitRepository, notificationRepository);
  }
}
