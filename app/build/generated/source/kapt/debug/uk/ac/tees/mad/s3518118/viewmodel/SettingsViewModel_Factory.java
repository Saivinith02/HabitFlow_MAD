package uk.ac.tees.mad.s3518118.viewmodel;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import uk.ac.tees.mad.s3518118.data.notification.ReminderScheduler;
import uk.ac.tees.mad.s3518118.data.repository.AuthRepository;
import uk.ac.tees.mad.s3518118.data.repository.NotificationRepository;
import uk.ac.tees.mad.s3518118.utils.ThemeManager;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<Context> contextProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<NotificationRepository> notificationRepositoryProvider;

  private final Provider<ReminderScheduler> reminderSchedulerProvider;

  private final Provider<ThemeManager> themeManagerProvider;

  public SettingsViewModel_Factory(Provider<Context> contextProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<NotificationRepository> notificationRepositoryProvider,
      Provider<ReminderScheduler> reminderSchedulerProvider,
      Provider<ThemeManager> themeManagerProvider) {
    this.contextProvider = contextProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.notificationRepositoryProvider = notificationRepositoryProvider;
    this.reminderSchedulerProvider = reminderSchedulerProvider;
    this.themeManagerProvider = themeManagerProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(contextProvider.get(), authRepositoryProvider.get(), notificationRepositoryProvider.get(), reminderSchedulerProvider.get(), themeManagerProvider.get());
  }

  public static SettingsViewModel_Factory create(Provider<Context> contextProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<NotificationRepository> notificationRepositoryProvider,
      Provider<ReminderScheduler> reminderSchedulerProvider,
      Provider<ThemeManager> themeManagerProvider) {
    return new SettingsViewModel_Factory(contextProvider, authRepositoryProvider, notificationRepositoryProvider, reminderSchedulerProvider, themeManagerProvider);
  }

  public static SettingsViewModel newInstance(Context context, AuthRepository authRepository,
      NotificationRepository notificationRepository, ReminderScheduler reminderScheduler,
      ThemeManager themeManager) {
    return new SettingsViewModel(context, authRepository, notificationRepository, reminderScheduler, themeManager);
  }
}
