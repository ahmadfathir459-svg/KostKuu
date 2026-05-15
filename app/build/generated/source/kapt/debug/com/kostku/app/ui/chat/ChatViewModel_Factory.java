package com.kostku.app.ui.chat;

import com.kostku.app.data.repository.KostKuApi;
import com.kostku.app.util.SessionManager;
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
public final class ChatViewModel_Factory implements Factory<ChatViewModel> {
  private final Provider<KostKuApi> apiProvider;

  private final Provider<SessionManager> sessionManagerProvider;

  public ChatViewModel_Factory(Provider<KostKuApi> apiProvider,
      Provider<SessionManager> sessionManagerProvider) {
    this.apiProvider = apiProvider;
    this.sessionManagerProvider = sessionManagerProvider;
  }

  @Override
  public ChatViewModel get() {
    return newInstance(apiProvider.get(), sessionManagerProvider.get());
  }

  public static ChatViewModel_Factory create(Provider<KostKuApi> apiProvider,
      Provider<SessionManager> sessionManagerProvider) {
    return new ChatViewModel_Factory(apiProvider, sessionManagerProvider);
  }

  public static ChatViewModel newInstance(KostKuApi api, SessionManager sessionManager) {
    return new ChatViewModel(api, sessionManager);
  }
}
