package com.kostku.app.ui.profile;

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
public final class UbahPasswordViewModel_Factory implements Factory<UbahPasswordViewModel> {
  private final Provider<KostKuApi> apiProvider;

  public UbahPasswordViewModel_Factory(Provider<KostKuApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public UbahPasswordViewModel get() {
    return newInstance(apiProvider.get());
  }

  public static UbahPasswordViewModel_Factory create(Provider<KostKuApi> apiProvider) {
    return new UbahPasswordViewModel_Factory(apiProvider);
  }

  public static UbahPasswordViewModel newInstance(KostKuApi api) {
    return new UbahPasswordViewModel(api);
  }
}
