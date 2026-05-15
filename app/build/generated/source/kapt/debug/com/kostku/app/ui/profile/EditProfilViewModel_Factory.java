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
public final class EditProfilViewModel_Factory implements Factory<EditProfilViewModel> {
  private final Provider<KostKuApi> apiProvider;

  public EditProfilViewModel_Factory(Provider<KostKuApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public EditProfilViewModel get() {
    return newInstance(apiProvider.get());
  }

  public static EditProfilViewModel_Factory create(Provider<KostKuApi> apiProvider) {
    return new EditProfilViewModel_Factory(apiProvider);
  }

  public static EditProfilViewModel newInstance(KostKuApi api) {
    return new EditProfilViewModel(api);
  }
}
