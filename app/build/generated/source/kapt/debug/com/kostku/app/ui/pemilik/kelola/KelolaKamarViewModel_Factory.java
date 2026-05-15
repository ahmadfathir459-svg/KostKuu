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
public final class KelolaKamarViewModel_Factory implements Factory<KelolaKamarViewModel> {
  private final Provider<KostKuApi> apiProvider;

  public KelolaKamarViewModel_Factory(Provider<KostKuApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public KelolaKamarViewModel get() {
    return newInstance(apiProvider.get());
  }

  public static KelolaKamarViewModel_Factory create(Provider<KostKuApi> apiProvider) {
    return new KelolaKamarViewModel_Factory(apiProvider);
  }

  public static KelolaKamarViewModel newInstance(KostKuApi api) {
    return new KelolaKamarViewModel(api);
  }
}
