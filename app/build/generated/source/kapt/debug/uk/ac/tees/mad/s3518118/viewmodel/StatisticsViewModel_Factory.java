package uk.ac.tees.mad.s3518118.viewmodel;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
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
public final class StatisticsViewModel_Factory implements Factory<StatisticsViewModel> {
  private final Provider<HabitRepository> habitRepositoryProvider;

  public StatisticsViewModel_Factory(Provider<HabitRepository> habitRepositoryProvider) {
    this.habitRepositoryProvider = habitRepositoryProvider;
  }

  @Override
  public StatisticsViewModel get() {
    return newInstance(habitRepositoryProvider.get());
  }

  public static StatisticsViewModel_Factory create(
      Provider<HabitRepository> habitRepositoryProvider) {
    return new StatisticsViewModel_Factory(habitRepositoryProvider);
  }

  public static StatisticsViewModel newInstance(HabitRepository habitRepository) {
    return new StatisticsViewModel(habitRepository);
  }
}
