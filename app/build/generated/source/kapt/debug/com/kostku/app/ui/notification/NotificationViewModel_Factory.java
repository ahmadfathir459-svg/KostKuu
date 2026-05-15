package com.kostku.app.ui.notification;

import com.kostku.app.data.repository.KostKuApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "KotlinInternalInJava",
    "cast"
})
public final class NotificationViewModel_Factory implements Factory<NotificationViewModel> {
  private final Provider<KostKuApi> apiProvider;

  public NotificationViewModel_Factory(Provider<KostKuApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public NotificationViewModel get() {
    return newInstance(apiProvider.get());
  }

  public static NotificationViewModel_Factory create(Provider<KostKuApi> apiProvider) {
    return new NotificationViewModel_Factory(apiProvider);
  }

  public static NotificationViewModel newInstance(KostKuApi api) {
    return new NotificationViewModel(api);
  }
}
