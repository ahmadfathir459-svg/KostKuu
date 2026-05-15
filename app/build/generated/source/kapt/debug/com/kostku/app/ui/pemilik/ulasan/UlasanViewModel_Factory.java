package com.kostku.app.ui.pemilik.ulasan;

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
public final class UlasanViewModel_Factory implements Factory<UlasanViewModel> {
  private final Provider<KostKuApi> apiProvider;

  public UlasanViewModel_Factory(Provider<KostKuApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public UlasanViewModel get() {
    return newInstance(apiProvider.get());
  }

  public static UlasanViewModel_Factory create(Provider<KostKuApi> apiProvider) {
    return new UlasanViewModel_Factory(apiProvider);
  }

  public static UlasanViewModel newInstance(KostKuApi api) {
    return new UlasanViewModel(api);
  }
}
