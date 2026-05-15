package com.kostku.app.ui.pemilik.pengaturan;

import com.kostku.app.util.SessionManager;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class PengaturanFragment_MembersInjector implements MembersInjector<PengaturanFragment> {
  private final Provider<SessionManager> sessionManagerProvider;

  public PengaturanFragment_MembersInjector(Provider<SessionManager> sessionManagerProvider) {
    this.sessionManagerProvider = sessionManagerProvider;
  }

  public static MembersInjector<PengaturanFragment> create(
      Provider<SessionManager> sessionManagerProvider) {
    return new PengaturanFragment_MembersInjector(sessionManagerProvider);
  }

  @Override
  public void injectMembers(PengaturanFragment instance) {
    injectSessionManager(instance, sessionManagerProvider.get());
  }

  @InjectedFieldSignature("com.kostku.app.ui.pemilik.pengaturan.PengaturanFragment.sessionManager")
  public static void injectSessionManager(PengaturanFragment instance,
      SessionManager sessionManager) {
    instance.sessionManager = sessionManager;
  }
}
