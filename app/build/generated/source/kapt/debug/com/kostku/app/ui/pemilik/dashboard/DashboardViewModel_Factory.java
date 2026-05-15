package com.kostku.app.ui.pemilik.dashboard;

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
public final class DashboardViewModel_Factory implements Factory<DashboardViewModel> {
  private final Provider<KostKuApi> apiProvider;

  public DashboardViewModel_Factory(Provider<KostKuApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public DashboardViewModel get() {
    return newInstance(apiProvider.get());
  }

  public static DashboardViewModel_Factory create(Provider<KostKuApi> apiProvider) {
    return new DashboardViewModel_Factory(apiProvider);
  }

  public static DashboardViewModel newInstance(KostKuApi api) {
    return new DashboardViewModel(api);
  }
}
