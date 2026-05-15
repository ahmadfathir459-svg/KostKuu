package com.kostku.app.ui.pemilik.kelola;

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
public final class KamarFormViewModel_Factory implements Factory<KamarFormViewModel> {
  private final Provider<KostKuApi> apiProvider;

  public KamarFormViewModel_Factory(Provider<KostKuApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public KamarFormViewModel get() {
    return newInstance(apiProvider.get());
  }

  public static KamarFormViewModel_Factory create(Provider<KostKuApi> apiProvider) {
    return new KamarFormViewModel_Factory(apiProvider);
  }

  public static KamarFormViewModel newInstance(KostKuApi api) {
    return new KamarFormViewModel(api);
  }
}
