package uk.ac.tees.mad.s3518118;

import androidx.hilt.work.HiltWorkerFactory;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class HabitFlowApplication_MembersInjector implements MembersInjector<HabitFlowApplication> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public HabitFlowApplication_MembersInjector(Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<HabitFlowApplication> create(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new HabitFlowApplication_MembersInjector(workerFactoryProvider);
  }

  @Override
  public void injectMembers(HabitFlowApplication instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("uk.ac.tees.mad.s3518118.HabitFlowApplication.workerFactory")
  public static void injectWorkerFactory(HabitFlowApplication instance,
      HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}
