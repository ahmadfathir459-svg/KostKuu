package com.kostku.app;

import com.kostku.app.di.NetworkModule;
import com.kostku.app.ui.MainActivity_GeneratedInjector;
import com.kostku.app.ui.auth.AuthActivity_GeneratedInjector;
import com.kostku.app.ui.auth.AuthViewModel_HiltModules;
import com.kostku.app.ui.auth.ForgotPasswordFragment_GeneratedInjector;
import com.kostku.app.ui.auth.LoginFragment_GeneratedInjector;
import com.kostku.app.ui.auth.OtpFragment_GeneratedInjector;
import com.kostku.app.ui.auth.RegisterFragment_GeneratedInjector;
import com.kostku.app.ui.auth.ResetPasswordFragment_GeneratedInjector;
import com.kostku.app.ui.booking.BookingFragment_GeneratedInjector;
import com.kostku.app.ui.booking.BookingViewModel_HiltModules;
import com.kostku.app.ui.chat.ChatDetailFragment_GeneratedInjector;
import com.kostku.app.ui.chat.ChatListFragment_GeneratedInjector;
import com.kostku.app.ui.chat.ChatListViewModel_HiltModules;
import com.kostku.app.ui.chat.ChatViewModel_HiltModules;
import com.kostku.app.ui.detail.KostDetailFragment_GeneratedInjector;
import com.kostku.app.ui.detail.KostDetailViewModel_HiltModules;
import com.kostku.app.ui.favorite.FavoriteFragment_GeneratedInjector;
import com.kostku.app.ui.favorite.FavoriteViewModel_HiltModules;
import com.kostku.app.ui.home.HomeFragment_GeneratedInjector;
import com.kostku.app.ui.home.HomeViewModel_HiltModules;
import com.kostku.app.ui.notification.NotificationFragment_GeneratedInjector;
import com.kostku.app.ui.notification.NotificationViewModel_HiltModules;
import com.kostku.app.ui.pemilik.PemilikActivity_GeneratedInjector;
import com.kostku.app.ui.pemilik.dashboard.DashboardViewModel_HiltModules;
import com.kostku.app.ui.pemilik.dashboard.PemilikDashboardFragment_GeneratedInjector;
import com.kostku.app.ui.pemilik.inbox.InboxPemilikFragment_GeneratedInjector;
import com.kostku.app.ui.pemilik.inbox.InboxPemilikViewModel_HiltModules;
import com.kostku.app.ui.pemilik.kelola.KamarFormFragment_GeneratedInjector;
import com.kostku.app.ui.pemilik.kelola.KamarFormViewModel_HiltModules;
import com.kostku.app.ui.pemilik.kelola.KelolaKamarFragment_GeneratedInjector;
import com.kostku.app.ui.pemilik.kelola.KelolaKamarViewModel_HiltModules;
import com.kostku.app.ui.pemilik.pembayaran.PembayaranFragment_GeneratedInjector;
import com.kostku.app.ui.pemilik.pembayaran.PembayaranViewModel_HiltModules;
import com.kostku.app.ui.pemilik.pengaturan.PengaturanFragment_GeneratedInjector;
import com.kostku.app.ui.pemilik.penyewa.DataPenyewaFragment_GeneratedInjector;
import com.kostku.app.ui.pemilik.penyewa.PenyewaViewModel_HiltModules;
import com.kostku.app.ui.pemilik.ulasan.UlasanFragment_GeneratedInjector;
import com.kostku.app.ui.pemilik.ulasan.UlasanViewModel_HiltModules;
import com.kostku.app.ui.profile.EditProfilFragment_GeneratedInjector;
import com.kostku.app.ui.profile.EditProfilViewModel_HiltModules;
import com.kostku.app.ui.profile.ProfileFragment_GeneratedInjector;
import com.kostku.app.ui.profile.ProfileViewModel_HiltModules;
import com.kostku.app.ui.profile.UbahPasswordFragment_GeneratedInjector;
import com.kostku.app.ui.profile.UbahPasswordViewModel_HiltModules;
import com.kostku.app.ui.search.SearchFragment_GeneratedInjector;
import com.kostku.app.ui.search.SearchViewModel_HiltModules;
import com.kostku.app.ui.splash.SplashActivity_GeneratedInjector;
import dagger.Binds;
import dagger.Component;
import dagger.Module;
import dagger.Subcomponent;
import dagger.hilt.android.components.ActivityComponent;
import dagger.hilt.android.components.ActivityRetainedComponent;
import dagger.hilt.android.components.FragmentComponent;
import dagger.hilt.android.components.ServiceComponent;
import dagger.hilt.android.components.ViewComponent;
import dagger.hilt.android.components.ViewModelComponent;
import dagger.hilt.android.components.ViewWithFragmentComponent;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.flags.HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.HiltViewModelFactory;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_DefaultViewModelFactories_ActivityModule;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_HiltViewModelFactory_ActivityCreatorEntryPoint;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_HiltViewModelFactory_ViewModelModule;
import dagger.hilt.android.internal.managers.ActivityComponentManager;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedComponentBuilderEntryPoint;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedLifecycleEntryPoint;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_LifecycleModule;
import dagger.hilt.android.internal.managers.HiltWrapper_SavedStateHandleModule;
import dagger.hilt.android.internal.managers.ServiceComponentManager;
import dagger.hilt.android.internal.managers.ViewComponentManager;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.HiltWrapper_ActivityModule;
import dagger.hilt.android.scopes.ActivityRetainedScoped;
import dagger.hilt.android.scopes.ActivityScoped;
import dagger.hilt.android.scopes.FragmentScoped;
import dagger.hilt.android.scopes.ServiceScoped;
import dagger.hilt.android.scopes.ViewModelScoped;
import dagger.hilt.android.scopes.ViewScoped;
import dagger.hilt.components.SingletonComponent;
import dagger.hilt.internal.GeneratedComponent;
import dagger.hilt.migration.DisableInstallInCheck;
import javax.annotation.processing.Generated;
import javax.inject.Singleton;

@Generated("dagger.hilt.processor.internal.root.RootProcessor")
public final class KostKuApp_HiltComponents {
  private KostKuApp_HiltComponents() {
  }

  @Module(
      subcomponents = ServiceC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ServiceCBuilderModule {
    @Binds
    ServiceComponentBuilder bind(ServiceC.Builder builder);
  }

  @Module(
      subcomponents = ActivityRetainedC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ActivityRetainedCBuilderModule {
    @Binds
    ActivityRetainedComponentBuilder bind(ActivityRetainedC.Builder builder);
  }

  @Module(
      subcomponents = ActivityC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ActivityCBuilderModule {
    @Binds
    ActivityComponentBuilder bind(ActivityC.Builder builder);
  }

  @Module(
      subcomponents = ViewModelC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ViewModelCBuilderModule {
    @Binds
    ViewModelComponentBuilder bind(ViewModelC.Builder builder);
  }

  @Module(
      subcomponents = ViewC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ViewCBuilderModule {
    @Binds
    ViewComponentBuilder bind(ViewC.Builder builder);
  }

  @Module(
      subcomponents = FragmentC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface FragmentCBuilderModule {
    @Binds
    FragmentComponentBuilder bind(FragmentC.Builder builder);
  }

  @Module(
      subcomponents = ViewWithFragmentC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ViewWithFragmentCBuilderModule {
    @Binds
    ViewWithFragmentComponentBuilder bind(ViewWithFragmentC.Builder builder);
  }

  @Component(
      modules = {
          ApplicationContextModule.class,
          HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule.class,
          ActivityRetainedCBuilderModule.class,
          ServiceCBuilderModule.class,
          NetworkModule.class
      }
  )
  @Singleton
  public abstract static class SingletonC implements KostKuApp_GeneratedInjector,
      FragmentGetContextFix.FragmentGetContextFixEntryPoint,
      HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedComponentBuilderEntryPoint,
      ServiceComponentManager.ServiceComponentBuilderEntryPoint,
      SingletonComponent,
      GeneratedComponent {
  }

  @Subcomponent
  @ServiceScoped
  public abstract static class ServiceC implements ServiceComponent,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ServiceComponentBuilder {
    }
  }

  @Subcomponent(
      modules = {
          AuthViewModel_HiltModules.KeyModule.class,
          BookingViewModel_HiltModules.KeyModule.class,
          ChatListViewModel_HiltModules.KeyModule.class,
          ChatViewModel_HiltModules.KeyModule.class,
          DashboardViewModel_HiltModules.KeyModule.class,
          EditProfilViewModel_HiltModules.KeyModule.class,
          FavoriteViewModel_HiltModules.KeyModule.class,
          HiltWrapper_ActivityRetainedComponentManager_LifecycleModule.class,
          HiltWrapper_SavedStateHandleModule.class,
          HomeViewModel_HiltModules.KeyModule.class,
          InboxPemilikViewModel_HiltModules.KeyModule.class,
          KamarFormViewModel_HiltModules.KeyModule.class,
          KelolaKamarViewModel_HiltModules.KeyModule.class,
          KostDetailViewModel_HiltModules.KeyModule.class,
          ActivityCBuilderModule.class,
          ViewModelCBuilderModule.class,
          NotificationViewModel_HiltModules.KeyModule.class,
          PembayaranViewModel_HiltModules.KeyModule.class,
          PenyewaViewModel_HiltModules.KeyModule.class,
          ProfileViewModel_HiltModules.KeyModule.class,
          SearchViewModel_HiltModules.KeyModule.class,
          UbahPasswordViewModel_HiltModules.KeyModule.class,
          UlasanViewModel_HiltModules.KeyModule.class
      }
  )
  @ActivityRetainedScoped
  public abstract static class ActivityRetainedC implements ActivityRetainedComponent,
      ActivityComponentManager.ActivityComponentBuilderEntryPoint,
      HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedLifecycleEntryPoint,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ActivityRetainedComponentBuilder {
    }
  }

  @Subcomponent(
      modules = {
          HiltWrapper_ActivityModule.class,
          HiltWrapper_DefaultViewModelFactories_ActivityModule.class,
          FragmentCBuilderModule.class,
          ViewCBuilderModule.class
      }
  )
  @ActivityScoped
  public abstract static class ActivityC implements MainActivity_GeneratedInjector,
      AuthActivity_GeneratedInjector,
      PemilikActivity_GeneratedInjector,
      SplashActivity_GeneratedInjector,
      ActivityComponent,
      DefaultViewModelFactories.ActivityEntryPoint,
      HiltWrapper_HiltViewModelFactory_ActivityCreatorEntryPoint,
      FragmentComponentManager.FragmentComponentBuilderEntryPoint,
      ViewComponentManager.ViewComponentBuilderEntryPoint,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ActivityComponentBuilder {
    }
  }

  @Subcomponent(
      modules = {
          AuthViewModel_HiltModules.BindsModule.class,
          BookingViewModel_HiltModules.BindsModule.class,
          ChatListViewModel_HiltModules.BindsModule.class,
          ChatViewModel_HiltModules.BindsModule.class,
          DashboardViewModel_HiltModules.BindsModule.class,
          EditProfilViewModel_HiltModules.BindsModule.class,
          FavoriteViewModel_HiltModules.BindsModule.class,
          HiltWrapper_HiltViewModelFactory_ViewModelModule.class,
          HomeViewModel_HiltModules.BindsModule.class,
          InboxPemilikViewModel_HiltModules.BindsModule.class,
          KamarFormViewModel_HiltModules.BindsModule.class,
          KelolaKamarViewModel_HiltModules.BindsModule.class,
          KostDetailViewModel_HiltModules.BindsModule.class,
          NotificationViewModel_HiltModules.BindsModule.class,
          PembayaranViewModel_HiltModules.BindsModule.class,
          PenyewaViewModel_HiltModules.BindsModule.class,
          ProfileViewModel_HiltModules.BindsModule.class,
          SearchViewModel_HiltModules.BindsModule.class,
          UbahPasswordViewModel_HiltModules.BindsModule.class,
          UlasanViewModel_HiltModules.BindsModule.class
      }
  )
  @ViewModelScoped
  public abstract static class ViewModelC implements ViewModelComponent,
      HiltViewModelFactory.ViewModelFactoriesEntryPoint,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ViewModelComponentBuilder {
    }
  }

  @Subcomponent
  @ViewScoped
  public abstract static class ViewC implements ViewComponent,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ViewComponentBuilder {
    }
  }

  @Subcomponent(
      modules = ViewWithFragmentCBuilderModule.class
  )
  @FragmentScoped
  public abstract static class FragmentC implements ForgotPasswordFragment_GeneratedInjector,
      LoginFragment_GeneratedInjector,
      OtpFragment_GeneratedInjector,
      RegisterFragment_GeneratedInjector,
      ResetPasswordFragment_GeneratedInjector,
      BookingFragment_GeneratedInjector,
      ChatDetailFragment_GeneratedInjector,
      ChatListFragment_GeneratedInjector,
      KostDetailFragment_GeneratedInjector,
      FavoriteFragment_GeneratedInjector,
      HomeFragment_GeneratedInjector,
      NotificationFragment_GeneratedInjector,
      PemilikDashboardFragment_GeneratedInjector,
      InboxPemilikFragment_GeneratedInjector,
      KamarFormFragment_GeneratedInjector,
      KelolaKamarFragment_GeneratedInjector,
      PembayaranFragment_GeneratedInjector,
      PengaturanFragment_GeneratedInjector,
      DataPenyewaFragment_GeneratedInjector,
      UlasanFragment_GeneratedInjector,
      EditProfilFragment_GeneratedInjector,
      ProfileFragment_GeneratedInjector,
      UbahPasswordFragment_GeneratedInjector,
      SearchFragment_GeneratedInjector,
      FragmentComponent,
      DefaultViewModelFactories.FragmentEntryPoint,
      ViewComponentManager.ViewWithFragmentComponentBuilderEntryPoint,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends FragmentComponentBuilder {
    }
  }

  @Subcomponent
  @ViewScoped
  public abstract static class ViewWithFragmentC implements ViewWithFragmentComponent,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ViewWithFragmentComponentBuilder {
    }
  }
}
