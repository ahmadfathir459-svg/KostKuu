package com.kostku.app.ui.pemilik.penyewa;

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
public final class PenyewaViewModel_Factory implements Factory<PenyewaViewModel> {
  private final Provider<KostKuApi> apiProvider;

  public PenyewaViewModel_Factory(Provider<KostKuApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public PenyewaViewModel get() {
    return newInstance(apiProvider.get());
  }

  public static PenyewaViewModel_Factory create(Provider<KostKuApi> apiProvider) {
    return new PenyewaViewModel_Factory(apiProvider);
  }

  public static PenyewaViewModel newInstance(KostKuApi api) {
    return new PenyewaViewModel(api);
  }
}
