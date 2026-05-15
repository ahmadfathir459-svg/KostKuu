package com.kostku.app.ui.chat;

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
public final class ChatListViewModel_Factory implements Factory<ChatListViewModel> {
  private final Provider<KostKuApi> apiProvider;

  public ChatListViewModel_Factory(Provider<KostKuApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public ChatListViewModel get() {
    return newInstance(apiProvider.get());
  }

  public static ChatListViewModel_Factory create(Provider<KostKuApi> apiProvider) {
    return new ChatListViewModel_Factory(apiProvider);
  }

  public static ChatListViewModel newInstance(KostKuApi api) {
    return new ChatListViewModel(api);
  }
}
