package com.kostku.app.ui.auth;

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
public final class AuthViewModel_Factory implements Factory<AuthViewModel> {
  private final Provider<KostKuApi> apiProvider;

  private final Provider<SessionManager> sessionManagerProvider;

  public AuthViewModel_Factory(Provider<KostKuApi> apiProvider,
      Provider<SessionManager> sessionManagerProvider) {
    this.apiProvider = apiProvider;
    this.sessionManagerProvider = sessionManagerProvider;
  }

  @Override
  public AuthViewModel get() {
    return newInstance(apiProvider.get(), sessionManagerProvider.get());
  }

  public static AuthViewModel_Factory create(Provider<KostKuApi> apiProvider,
      Provider<SessionManager> sessionManagerProvider) {
    return new AuthViewModel_Factory(apiProvider, sessionManagerProvider);
  }

  public static AuthViewModel newInstance(KostKuApi api, SessionManager sessionManager) {
    return new AuthViewModel(api, sessionManager);
  }
}
