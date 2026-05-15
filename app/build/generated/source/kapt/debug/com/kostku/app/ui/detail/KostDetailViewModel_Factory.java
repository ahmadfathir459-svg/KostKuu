package com.kostku.app.ui.detail;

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
public final class KostDetailViewModel_Factory implements Factory<KostDetailViewModel> {
  private final Provider<KostKuApi> apiProvider;

  public KostDetailViewModel_Factory(Provider<KostKuApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public KostDetailViewModel get() {
    return newInstance(apiProvider.get());
  }

  public static KostDetailViewModel_Factory create(Provider<KostKuApi> apiProvider) {
    return new KostDetailViewModel_Factory(apiProvider);
  }

  public static KostDetailViewModel newInstance(KostKuApi api) {
    return new KostDetailViewModel(api);
  }
}
