package com.kostku.app.ui.search;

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
public final class SearchViewModel_Factory implements Factory<SearchViewModel> {
  private final Provider<KostKuApi> apiProvider;

  public SearchViewModel_Factory(Provider<KostKuApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public SearchViewModel get() {
    return newInstance(apiProvider.get());
  }

  public static SearchViewModel_Factory create(Provider<KostKuApi> apiProvider) {
    return new SearchViewModel_Factory(apiProvider);
  }

  public static SearchViewModel newInstance(KostKuApi api) {
    return new SearchViewModel(api);
  }
}
