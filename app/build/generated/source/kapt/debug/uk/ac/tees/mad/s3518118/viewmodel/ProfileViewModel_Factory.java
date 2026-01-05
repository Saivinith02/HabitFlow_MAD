package uk.ac.tees.mad.s3518118.viewmodel;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import uk.ac.tees.mad.s3518118.data.repository.AuthRepository;
import uk.ac.tees.mad.s3518118.data.repository.HabitRepository;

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
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<HabitRepository> habitRepositoryProvider;

  public ProfileViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<HabitRepository> habitRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.habitRepositoryProvider = habitRepositoryProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(authRepositoryProvider.get(), habitRepositoryProvider.get());
  }

  public static ProfileViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<HabitRepository> habitRepositoryProvider) {
    return new ProfileViewModel_Factory(authRepositoryProvider, habitRepositoryProvider);
  }

  public static ProfileViewModel newInstance(AuthRepository authRepository,
      HabitRepository habitRepository) {
    return new ProfileViewModel(authRepository, habitRepository);
  }
}
