package com.kostku.app.ui.favorite;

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
public final class FavoriteViewModel_Factory implements Factory<FavoriteViewModel> {
  private final Provider<KostKuApi> apiProvider;

  public FavoriteViewModel_Factory(Provider<KostKuApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public FavoriteViewModel get() {
    return newInstance(apiProvider.get());
  }

  public static FavoriteViewModel_Factory create(Provider<KostKuApi> apiProvider) {
    return new FavoriteViewModel_Factory(apiProvider);
  }

  public static FavoriteViewModel newInstance(KostKuApi api) {
    return new FavoriteViewModel(api);
  }
}
