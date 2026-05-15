package com.kostku.app.ui.pemilik.inbox;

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
public final class InboxPemilikViewModel_Factory implements Factory<InboxPemilikViewModel> {
  private final Provider<KostKuApi> apiProvider;

  public InboxPemilikViewModel_Factory(Provider<KostKuApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public InboxPemilikViewModel get() {
    return newInstance(apiProvider.get());
  }

  public static InboxPemilikViewModel_Factory create(Provider<KostKuApi> apiProvider) {
    return new InboxPemilikViewModel_Factory(apiProvider);
  }

  public static InboxPemilikViewModel newInstance(KostKuApi api) {
    return new InboxPemilikViewModel(api);
  }
}
