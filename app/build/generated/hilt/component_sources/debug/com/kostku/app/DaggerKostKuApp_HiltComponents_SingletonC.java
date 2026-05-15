package com.kostku.app;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.kostku.app.data.repository.KostKuApi;
import com.kostku.app.di.NetworkModule_ProvideAuthInterceptorFactory;
import com.kostku.app.di.NetworkModule_ProvideKostKuApiFactory;
import com.kostku.app.di.NetworkModule_ProvideOkHttpClientFactory;
import com.kostku.app.di.NetworkModule_ProvideRetrofitFactory;
import com.kostku.app.di.NetworkModule_ProvideSessionManagerFactory;
import com.kostku.app.ui.MainActivity;
import com.kostku.app.ui.auth.AuthActivity;
import com.kostku.app.ui.auth.AuthViewModel;
import com.kostku.app.ui.auth.AuthViewModel_HiltModules;
import com.kostku.app.ui.auth.ForgotPasswordFragment;
import com.kostku.app.ui.auth.LoginFragment;
import com.kostku.app.ui.auth.OtpFragment;
import com.kostku.app.ui.auth.RegisterFragment;
import com.kostku.app.ui.auth.ResetPasswordFragment;
import com.kostku.app.ui.booking.BookingFragment;
import com.kostku.app.ui.booking.BookingViewModel;
import com.kostku.app.ui.booking.BookingViewModel_HiltModules;
import com.kostku.app.ui.chat.ChatDetailFragment;
import com.kostku.app.ui.chat.ChatListFragment;
import com.kostku.app.ui.chat.ChatListViewModel;
import com.kostku.app.ui.chat.ChatListViewModel_HiltModules;
import com.kostku.app.ui.chat.ChatViewModel;
import com.kostku.app.ui.chat.ChatViewModel_HiltModules;
import com.kostku.app.ui.detail.KostDetailFragment;
import com.kostku.app.ui.detail.KostDetailViewModel;
import com.kostku.app.ui.detail.KostDetailViewModel_HiltModules;
import com.kostku.app.ui.favorite.FavoriteFragment;
import com.kostku.app.ui.favorite.FavoriteViewModel;
import com.kostku.app.ui.favorite.FavoriteViewModel_HiltModules;
import com.kostku.app.ui.home.HomeFragment;
import com.kostku.app.ui.home.HomeViewModel;
import com.kostku.app.ui.home.HomeViewModel_HiltModules;
import com.kostku.app.ui.notification.NotificationFragment;
import com.kostku.app.ui.notification.NotificationViewModel;
import com.kostku.app.ui.notification.NotificationViewModel_HiltModules;
import com.kostku.app.ui.pemilik.PemilikActivity;
import com.kostku.app.ui.pemilik.dashboard.DashboardViewModel;
import com.kostku.app.ui.pemilik.dashboard.DashboardViewModel_HiltModules;
import com.kostku.app.ui.pemilik.dashboard.PemilikDashboardFragment;
import com.kostku.app.ui.pemilik.inbox.InboxPemilikFragment;
import com.kostku.app.ui.pemilik.inbox.InboxPemilikViewModel;
import com.kostku.app.ui.pemilik.inbox.InboxPemilikViewModel_HiltModules;
import com.kostku.app.ui.pemilik.kelola.KamarFormFragment;
import com.kostku.app.ui.pemilik.kelola.KamarFormViewModel;
import com.kostku.app.ui.pemilik.kelola.KamarFormViewModel_HiltModules;
import com.kostku.app.ui.pemilik.kelola.KelolaKamarFragment;
import com.kostku.app.ui.pemilik.kelola.KelolaKamarViewModel;
import com.kostku.app.ui.pemilik.kelola.KelolaKamarViewModel_HiltModules;
import com.kostku.app.ui.pemilik.pembayaran.PembayaranFragment;
import com.kostku.app.ui.pemilik.pembayaran.PembayaranViewModel;
import com.kostku.app.ui.pemilik.pembayaran.PembayaranViewModel_HiltModules;
import com.kostku.app.ui.pemilik.pengaturan.PengaturanFragment;
import com.kostku.app.ui.pemilik.pengaturan.PengaturanFragment_MembersInjector;
import com.kostku.app.ui.pemilik.penyewa.DataPenyewaFragment;
import com.kostku.app.ui.pemilik.penyewa.PenyewaViewModel;
import com.kostku.app.ui.pemilik.penyewa.PenyewaViewModel_HiltModules;
import com.kostku.app.ui.pemilik.ulasan.UlasanFragment;
import com.kostku.app.ui.pemilik.ulasan.UlasanViewModel;
import com.kostku.app.ui.pemilik.ulasan.UlasanViewModel_HiltModules;
import com.kostku.app.ui.profile.EditProfilFragment;
import com.kostku.app.ui.profile.EditProfilViewModel;
import com.kostku.app.ui.profile.EditProfilViewModel_HiltModules;
import com.kostku.app.ui.profile.ProfileFragment;
import com.kostku.app.ui.profile.ProfileViewModel;
import com.kostku.app.ui.profile.ProfileViewModel_HiltModules;
import com.kostku.app.ui.profile.UbahPasswordFragment;
import com.kostku.app.ui.profile.UbahPasswordViewModel;
import com.kostku.app.ui.profile.UbahPasswordViewModel_HiltModules;
import com.kostku.app.ui.search.SearchFragment;
import com.kostku.app.ui.search.SearchViewModel;
import com.kostku.app.ui.search.SearchViewModel_HiltModules;
import com.kostku.app.ui.splash.SplashActivity;
import com.kostku.app.ui.splash.SplashActivity_MembersInjector;
import com.kostku.app.util.SessionManager;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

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
public final class DaggerKostKuApp_HiltComponents_SingletonC {
  private DaggerKostKuApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public KostKuApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements KostKuApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public KostKuApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements KostKuApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public KostKuApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements KostKuApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public KostKuApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements KostKuApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public KostKuApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements KostKuApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public KostKuApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements KostKuApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public KostKuApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements KostKuApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public KostKuApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends KostKuApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends KostKuApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public void injectForgotPasswordFragment(ForgotPasswordFragment forgotPasswordFragment) {
    }

    @Override
    public void injectLoginFragment(LoginFragment loginFragment) {
    }

    @Override
    public void injectOtpFragment(OtpFragment otpFragment) {
    }

    @Override
    public void injectRegisterFragment(RegisterFragment registerFragment) {
    }

    @Override
    public void injectResetPasswordFragment(ResetPasswordFragment resetPasswordFragment) {
    }

    @Override
    public void injectBookingFragment(BookingFragment bookingFragment) {
    }

    @Override
    public void injectChatDetailFragment(ChatDetailFragment chatDetailFragment) {
    }

    @Override
    public void injectChatListFragment(ChatListFragment chatListFragment) {
    }

    @Override
    public void injectKostDetailFragment(KostDetailFragment kostDetailFragment) {
    }

    @Override
    public void injectFavoriteFragment(FavoriteFragment favoriteFragment) {
    }

    @Override
    public void injectHomeFragment(HomeFragment homeFragment) {
    }

    @Override
    public void injectNotificationFragment(NotificationFragment notificationFragment) {
    }

    @Override
    public void injectPemilikDashboardFragment(PemilikDashboardFragment pemilikDashboardFragment) {
    }

    @Override
    public void injectInboxPemilikFragment(InboxPemilikFragment inboxPemilikFragment) {
    }

    @Override
    public void injectKamarFormFragment(KamarFormFragment kamarFormFragment) {
    }

    @Override
    public void injectKelolaKamarFragment(KelolaKamarFragment kelolaKamarFragment) {
    }

    @Override
    public void injectPembayaranFragment(PembayaranFragment pembayaranFragment) {
    }

    @Override
    public void injectPengaturanFragment(PengaturanFragment pengaturanFragment) {
      injectPengaturanFragment2(pengaturanFragment);
    }

    @Override
    public void injectDataPenyewaFragment(DataPenyewaFragment dataPenyewaFragment) {
    }

    @Override
    public void injectUlasanFragment(UlasanFragment ulasanFragment) {
    }

    @Override
    public void injectEditProfilFragment(EditProfilFragment editProfilFragment) {
    }

    @Override
    public void injectProfileFragment(ProfileFragment profileFragment) {
    }

    @Override
    public void injectUbahPasswordFragment(UbahPasswordFragment ubahPasswordFragment) {
    }

    @Override
    public void injectSearchFragment(SearchFragment searchFragment) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }

    @CanIgnoreReturnValue
    private PengaturanFragment injectPengaturanFragment2(PengaturanFragment instance) {
      PengaturanFragment_MembersInjector.injectSessionManager(instance, singletonCImpl.provideSessionManagerProvider.get());
      return instance;
    }
  }

  private static final class ViewCImpl extends KostKuApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends KostKuApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public void injectAuthActivity(AuthActivity authActivity) {
    }

    @Override
    public void injectPemilikActivity(PemilikActivity pemilikActivity) {
    }

    @Override
    public void injectSplashActivity(SplashActivity splashActivity) {
      injectSplashActivity2(splashActivity);
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(19).put(LazyClassKeyProvider.com_kostku_app_ui_auth_AuthViewModel, AuthViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_booking_BookingViewModel, BookingViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_chat_ChatListViewModel, ChatListViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_chat_ChatViewModel, ChatViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_pemilik_dashboard_DashboardViewModel, DashboardViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_profile_EditProfilViewModel, EditProfilViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_favorite_FavoriteViewModel, FavoriteViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_home_HomeViewModel, HomeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_pemilik_inbox_InboxPemilikViewModel, InboxPemilikViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_pemilik_kelola_KamarFormViewModel, KamarFormViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_pemilik_kelola_KelolaKamarViewModel, KelolaKamarViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_detail_KostDetailViewModel, KostDetailViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_notification_NotificationViewModel, NotificationViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_pemilik_pembayaran_PembayaranViewModel, PembayaranViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_pemilik_penyewa_PenyewaViewModel, PenyewaViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_profile_ProfileViewModel, ProfileViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_search_SearchViewModel, SearchViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_profile_UbahPasswordViewModel, UbahPasswordViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_kostku_app_ui_pemilik_ulasan_UlasanViewModel, UlasanViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @CanIgnoreReturnValue
    private SplashActivity injectSplashActivity2(SplashActivity instance) {
      SplashActivity_MembersInjector.injectSessionManager(instance, singletonCImpl.provideSessionManagerProvider.get());
      return instance;
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_kostku_app_ui_pemilik_pembayaran_PembayaranViewModel = "com.kostku.app.ui.pemilik.pembayaran.PembayaranViewModel";

      static String com_kostku_app_ui_pemilik_dashboard_DashboardViewModel = "com.kostku.app.ui.pemilik.dashboard.DashboardViewModel";

      static String com_kostku_app_ui_pemilik_kelola_KelolaKamarViewModel = "com.kostku.app.ui.pemilik.kelola.KelolaKamarViewModel";

      static String com_kostku_app_ui_home_HomeViewModel = "com.kostku.app.ui.home.HomeViewModel";

      static String com_kostku_app_ui_booking_BookingViewModel = "com.kostku.app.ui.booking.BookingViewModel";

      static String com_kostku_app_ui_profile_ProfileViewModel = "com.kostku.app.ui.profile.ProfileViewModel";

      static String com_kostku_app_ui_chat_ChatViewModel = "com.kostku.app.ui.chat.ChatViewModel";

      static String com_kostku_app_ui_search_SearchViewModel = "com.kostku.app.ui.search.SearchViewModel";

      static String com_kostku_app_ui_favorite_FavoriteViewModel = "com.kostku.app.ui.favorite.FavoriteViewModel";

      static String com_kostku_app_ui_pemilik_kelola_KamarFormViewModel = "com.kostku.app.ui.pemilik.kelola.KamarFormViewModel";

      static String com_kostku_app_ui_pemilik_ulasan_UlasanViewModel = "com.kostku.app.ui.pemilik.ulasan.UlasanViewModel";

      static String com_kostku_app_ui_pemilik_inbox_InboxPemilikViewModel = "com.kostku.app.ui.pemilik.inbox.InboxPemilikViewModel";

      static String com_kostku_app_ui_auth_AuthViewModel = "com.kostku.app.ui.auth.AuthViewModel";

      static String com_kostku_app_ui_notification_NotificationViewModel = "com.kostku.app.ui.notification.NotificationViewModel";

      static String com_kostku_app_ui_profile_UbahPasswordViewModel = "com.kostku.app.ui.profile.UbahPasswordViewModel";

      static String com_kostku_app_ui_pemilik_penyewa_PenyewaViewModel = "com.kostku.app.ui.pemilik.penyewa.PenyewaViewModel";

      static String com_kostku_app_ui_chat_ChatListViewModel = "com.kostku.app.ui.chat.ChatListViewModel";

      static String com_kostku_app_ui_detail_KostDetailViewModel = "com.kostku.app.ui.detail.KostDetailViewModel";

      static String com_kostku_app_ui_profile_EditProfilViewModel = "com.kostku.app.ui.profile.EditProfilViewModel";

      @KeepFieldType
      PembayaranViewModel com_kostku_app_ui_pemilik_pembayaran_PembayaranViewModel2;

      @KeepFieldType
      DashboardViewModel com_kostku_app_ui_pemilik_dashboard_DashboardViewModel2;

      @KeepFieldType
      KelolaKamarViewModel com_kostku_app_ui_pemilik_kelola_KelolaKamarViewModel2;

      @KeepFieldType
      HomeViewModel com_kostku_app_ui_home_HomeViewModel2;

      @KeepFieldType
      BookingViewModel com_kostku_app_ui_booking_BookingViewModel2;

      @KeepFieldType
      ProfileViewModel com_kostku_app_ui_profile_ProfileViewModel2;

      @KeepFieldType
      ChatViewModel com_kostku_app_ui_chat_ChatViewModel2;

      @KeepFieldType
      SearchViewModel com_kostku_app_ui_search_SearchViewModel2;

      @KeepFieldType
      FavoriteViewModel com_kostku_app_ui_favorite_FavoriteViewModel2;

      @KeepFieldType
      KamarFormViewModel com_kostku_app_ui_pemilik_kelola_KamarFormViewModel2;

      @KeepFieldType
      UlasanViewModel com_kostku_app_ui_pemilik_ulasan_UlasanViewModel2;

      @KeepFieldType
      InboxPemilikViewModel com_kostku_app_ui_pemilik_inbox_InboxPemilikViewModel2;

      @KeepFieldType
      AuthViewModel com_kostku_app_ui_auth_AuthViewModel2;

      @KeepFieldType
      NotificationViewModel com_kostku_app_ui_notification_NotificationViewModel2;

      @KeepFieldType
      UbahPasswordViewModel com_kostku_app_ui_profile_UbahPasswordViewModel2;

      @KeepFieldType
      PenyewaViewModel com_kostku_app_ui_pemilik_penyewa_PenyewaViewModel2;

      @KeepFieldType
      ChatListViewModel com_kostku_app_ui_chat_ChatListViewModel2;

      @KeepFieldType
      KostDetailViewModel com_kostku_app_ui_detail_KostDetailViewModel2;

      @KeepFieldType
      EditProfilViewModel com_kostku_app_ui_profile_EditProfilViewModel2;
    }
  }

  private static final class ViewModelCImpl extends KostKuApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AuthViewModel> authViewModelProvider;

    private Provider<BookingViewModel> bookingViewModelProvider;

    private Provider<ChatListViewModel> chatListViewModelProvider;

    private Provider<ChatViewModel> chatViewModelProvider;

    private Provider<DashboardViewModel> dashboardViewModelProvider;

    private Provider<EditProfilViewModel> editProfilViewModelProvider;

    private Provider<FavoriteViewModel> favoriteViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<InboxPemilikViewModel> inboxPemilikViewModelProvider;

    private Provider<KamarFormViewModel> kamarFormViewModelProvider;

    private Provider<KelolaKamarViewModel> kelolaKamarViewModelProvider;

    private Provider<KostDetailViewModel> kostDetailViewModelProvider;

    private Provider<NotificationViewModel> notificationViewModelProvider;

    private Provider<PembayaranViewModel> pembayaranViewModelProvider;

    private Provider<PenyewaViewModel> penyewaViewModelProvider;

    private Provider<ProfileViewModel> profileViewModelProvider;

    private Provider<SearchViewModel> searchViewModelProvider;

    private Provider<UbahPasswordViewModel> ubahPasswordViewModelProvider;

    private Provider<UlasanViewModel> ulasanViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.authViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.bookingViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.chatListViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.chatViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.dashboardViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.editProfilViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.favoriteViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.inboxPemilikViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.kamarFormViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.kelolaKamarViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
      this.kostDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 11);
      this.notificationViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 12);
      this.pembayaranViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 13);
      this.penyewaViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 14);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 15);
      this.searchViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 16);
      this.ubahPasswordViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 17);
      this.ulasanViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 18);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(19).put(LazyClassKeyProvider.com_kostku_app_ui_auth_AuthViewModel, ((Provider) authViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_booking_BookingViewModel, ((Provider) bookingViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_chat_ChatListViewModel, ((Provider) chatListViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_chat_ChatViewModel, ((Provider) chatViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_pemilik_dashboard_DashboardViewModel, ((Provider) dashboardViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_profile_EditProfilViewModel, ((Provider) editProfilViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_favorite_FavoriteViewModel, ((Provider) favoriteViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_home_HomeViewModel, ((Provider) homeViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_pemilik_inbox_InboxPemilikViewModel, ((Provider) inboxPemilikViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_pemilik_kelola_KamarFormViewModel, ((Provider) kamarFormViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_pemilik_kelola_KelolaKamarViewModel, ((Provider) kelolaKamarViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_detail_KostDetailViewModel, ((Provider) kostDetailViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_notification_NotificationViewModel, ((Provider) notificationViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_pemilik_pembayaran_PembayaranViewModel, ((Provider) pembayaranViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_pemilik_penyewa_PenyewaViewModel, ((Provider) penyewaViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_profile_ProfileViewModel, ((Provider) profileViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_search_SearchViewModel, ((Provider) searchViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_profile_UbahPasswordViewModel, ((Provider) ubahPasswordViewModelProvider)).put(LazyClassKeyProvider.com_kostku_app_ui_pemilik_ulasan_UlasanViewModel, ((Provider) ulasanViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_kostku_app_ui_booking_BookingViewModel = "com.kostku.app.ui.booking.BookingViewModel";

      static String com_kostku_app_ui_detail_KostDetailViewModel = "com.kostku.app.ui.detail.KostDetailViewModel";

      static String com_kostku_app_ui_home_HomeViewModel = "com.kostku.app.ui.home.HomeViewModel";

      static String com_kostku_app_ui_pemilik_inbox_InboxPemilikViewModel = "com.kostku.app.ui.pemilik.inbox.InboxPemilikViewModel";

      static String com_kostku_app_ui_profile_EditProfilViewModel = "com.kostku.app.ui.profile.EditProfilViewModel";

      static String com_kostku_app_ui_favorite_FavoriteViewModel = "com.kostku.app.ui.favorite.FavoriteViewModel";

      static String com_kostku_app_ui_auth_AuthViewModel = "com.kostku.app.ui.auth.AuthViewModel";

      static String com_kostku_app_ui_chat_ChatListViewModel = "com.kostku.app.ui.chat.ChatListViewModel";

      static String com_kostku_app_ui_pemilik_penyewa_PenyewaViewModel = "com.kostku.app.ui.pemilik.penyewa.PenyewaViewModel";

      static String com_kostku_app_ui_profile_ProfileViewModel = "com.kostku.app.ui.profile.ProfileViewModel";

      static String com_kostku_app_ui_search_SearchViewModel = "com.kostku.app.ui.search.SearchViewModel";

      static String com_kostku_app_ui_pemilik_pembayaran_PembayaranViewModel = "com.kostku.app.ui.pemilik.pembayaran.PembayaranViewModel";

      static String com_kostku_app_ui_pemilik_dashboard_DashboardViewModel = "com.kostku.app.ui.pemilik.dashboard.DashboardViewModel";

      static String com_kostku_app_ui_pemilik_kelola_KelolaKamarViewModel = "com.kostku.app.ui.pemilik.kelola.KelolaKamarViewModel";

      static String com_kostku_app_ui_profile_UbahPasswordViewModel = "com.kostku.app.ui.profile.UbahPasswordViewModel";

      static String com_kostku_app_ui_chat_ChatViewModel = "com.kostku.app.ui.chat.ChatViewModel";

      static String com_kostku_app_ui_pemilik_kelola_KamarFormViewModel = "com.kostku.app.ui.pemilik.kelola.KamarFormViewModel";

      static String com_kostku_app_ui_pemilik_ulasan_UlasanViewModel = "com.kostku.app.ui.pemilik.ulasan.UlasanViewModel";

      static String com_kostku_app_ui_notification_NotificationViewModel = "com.kostku.app.ui.notification.NotificationViewModel";

      @KeepFieldType
      BookingViewModel com_kostku_app_ui_booking_BookingViewModel2;

      @KeepFieldType
      KostDetailViewModel com_kostku_app_ui_detail_KostDetailViewModel2;

      @KeepFieldType
      HomeViewModel com_kostku_app_ui_home_HomeViewModel2;

      @KeepFieldType
      InboxPemilikViewModel com_kostku_app_ui_pemilik_inbox_InboxPemilikViewModel2;

      @KeepFieldType
      EditProfilViewModel com_kostku_app_ui_profile_EditProfilViewModel2;

      @KeepFieldType
      FavoriteViewModel com_kostku_app_ui_favorite_FavoriteViewModel2;

      @KeepFieldType
      AuthViewModel com_kostku_app_ui_auth_AuthViewModel2;

      @KeepFieldType
      ChatListViewModel com_kostku_app_ui_chat_ChatListViewModel2;

      @KeepFieldType
      PenyewaViewModel com_kostku_app_ui_pemilik_penyewa_PenyewaViewModel2;

      @KeepFieldType
      ProfileViewModel com_kostku_app_ui_profile_ProfileViewModel2;

      @KeepFieldType
      SearchViewModel com_kostku_app_ui_search_SearchViewModel2;

      @KeepFieldType
      PembayaranViewModel com_kostku_app_ui_pemilik_pembayaran_PembayaranViewModel2;

      @KeepFieldType
      DashboardViewModel com_kostku_app_ui_pemilik_dashboard_DashboardViewModel2;

      @KeepFieldType
      KelolaKamarViewModel com_kostku_app_ui_pemilik_kelola_KelolaKamarViewModel2;

      @KeepFieldType
      UbahPasswordViewModel com_kostku_app_ui_profile_UbahPasswordViewModel2;

      @KeepFieldType
      ChatViewModel com_kostku_app_ui_chat_ChatViewModel2;

      @KeepFieldType
      KamarFormViewModel com_kostku_app_ui_pemilik_kelola_KamarFormViewModel2;

      @KeepFieldType
      UlasanViewModel com_kostku_app_ui_pemilik_ulasan_UlasanViewModel2;

      @KeepFieldType
      NotificationViewModel com_kostku_app_ui_notification_NotificationViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.kostku.app.ui.auth.AuthViewModel 
          return (T) new AuthViewModel(singletonCImpl.provideKostKuApiProvider.get(), singletonCImpl.provideSessionManagerProvider.get());

          case 1: // com.kostku.app.ui.booking.BookingViewModel 
          return (T) new BookingViewModel(singletonCImpl.provideKostKuApiProvider.get());

          case 2: // com.kostku.app.ui.chat.ChatListViewModel 
          return (T) new ChatListViewModel(singletonCImpl.provideKostKuApiProvider.get());

          case 3: // com.kostku.app.ui.chat.ChatViewModel 
          return (T) new ChatViewModel(singletonCImpl.provideKostKuApiProvider.get(), singletonCImpl.provideSessionManagerProvider.get());

          case 4: // com.kostku.app.ui.pemilik.dashboard.DashboardViewModel 
          return (T) new DashboardViewModel(singletonCImpl.provideKostKuApiProvider.get());

          case 5: // com.kostku.app.ui.profile.EditProfilViewModel 
          return (T) new EditProfilViewModel(singletonCImpl.provideKostKuApiProvider.get());

          case 6: // com.kostku.app.ui.favorite.FavoriteViewModel 
          return (T) new FavoriteViewModel(singletonCImpl.provideKostKuApiProvider.get());

          case 7: // com.kostku.app.ui.home.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.provideKostKuApiProvider.get(), singletonCImpl.provideSessionManagerProvider.get());

          case 8: // com.kostku.app.ui.pemilik.inbox.InboxPemilikViewModel 
          return (T) new InboxPemilikViewModel(singletonCImpl.provideKostKuApiProvider.get());

          case 9: // com.kostku.app.ui.pemilik.kelola.KamarFormViewModel 
          return (T) new KamarFormViewModel(singletonCImpl.provideKostKuApiProvider.get());

          case 10: // com.kostku.app.ui.pemilik.kelola.KelolaKamarViewModel 
          return (T) new KelolaKamarViewModel(singletonCImpl.provideKostKuApiProvider.get());

          case 11: // com.kostku.app.ui.detail.KostDetailViewModel 
          return (T) new KostDetailViewModel(singletonCImpl.provideKostKuApiProvider.get());

          case 12: // com.kostku.app.ui.notification.NotificationViewModel 
          return (T) new NotificationViewModel(singletonCImpl.provideKostKuApiProvider.get());

          case 13: // com.kostku.app.ui.pemilik.pembayaran.PembayaranViewModel 
          return (T) new PembayaranViewModel(singletonCImpl.provideKostKuApiProvider.get());

          case 14: // com.kostku.app.ui.pemilik.penyewa.PenyewaViewModel 
          return (T) new PenyewaViewModel(singletonCImpl.provideKostKuApiProvider.get());

          case 15: // com.kostku.app.ui.profile.ProfileViewModel 
          return (T) new ProfileViewModel(singletonCImpl.provideKostKuApiProvider.get(), singletonCImpl.provideSessionManagerProvider.get());

          case 16: // com.kostku.app.ui.search.SearchViewModel 
          return (T) new SearchViewModel(singletonCImpl.provideKostKuApiProvider.get());

          case 17: // com.kostku.app.ui.profile.UbahPasswordViewModel 
          return (T) new UbahPasswordViewModel(singletonCImpl.provideKostKuApiProvider.get());

          case 18: // com.kostku.app.ui.pemilik.ulasan.UlasanViewModel 
          return (T) new UlasanViewModel(singletonCImpl.provideKostKuApiProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends KostKuApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends KostKuApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends KostKuApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<SessionManager> provideSessionManagerProvider;

    private Provider<Interceptor> provideAuthInterceptorProvider;

    private Provider<OkHttpClient> provideOkHttpClientProvider;

    private Provider<Retrofit> provideRetrofitProvider;

    private Provider<KostKuApi> provideKostKuApiProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideSessionManagerProvider = DoubleCheck.provider(new SwitchingProvider<SessionManager>(singletonCImpl, 0));
      this.provideAuthInterceptorProvider = DoubleCheck.provider(new SwitchingProvider<Interceptor>(singletonCImpl, 4));
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 3));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 2));
      this.provideKostKuApiProvider = DoubleCheck.provider(new SwitchingProvider<KostKuApi>(singletonCImpl, 1));
    }

    @Override
    public void injectKostKuApp(KostKuApp kostKuApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.kostku.app.util.SessionManager 
          return (T) NetworkModule_ProvideSessionManagerFactory.provideSessionManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 1: // com.kostku.app.data.repository.KostKuApi 
          return (T) NetworkModule_ProvideKostKuApiFactory.provideKostKuApi(singletonCImpl.provideRetrofitProvider.get());

          case 2: // retrofit2.Retrofit 
          return (T) NetworkModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpClientProvider.get());

          case 3: // okhttp3.OkHttpClient 
          return (T) NetworkModule_ProvideOkHttpClientFactory.provideOkHttpClient(singletonCImpl.provideAuthInterceptorProvider.get());

          case 4: // okhttp3.Interceptor 
          return (T) NetworkModule_ProvideAuthInterceptorFactory.provideAuthInterceptor(singletonCImpl.provideSessionManagerProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
