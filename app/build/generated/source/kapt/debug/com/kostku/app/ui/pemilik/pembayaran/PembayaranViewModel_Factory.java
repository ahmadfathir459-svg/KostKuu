package com.kostku.app.ui.pemilik.pembayaran;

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
public final class PembayaranViewModel_Factory implements Factory<PembayaranViewModel> {
  private final Provider<KostKuApi> apiProvider;

  public PembayaranViewModel_Factory(Provider<KostKuApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public PembayaranViewModel get() {
    return newInstance(apiProvider.get());
  }

  public static PembayaranViewModel_Factory create(Provider<KostKuApi> apiProvider) {
    return new PembayaranViewModel_Factory(apiProvider);
  }

  public static PembayaranViewModel newInstance(KostKuApi api) {
    return new PembayaranViewModel(api);
  }
}
