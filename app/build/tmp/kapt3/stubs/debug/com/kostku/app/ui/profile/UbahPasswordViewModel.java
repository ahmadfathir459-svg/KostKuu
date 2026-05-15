package com.kostku.app.ui.profile;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fR\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0011"}, d2 = {"Lcom/kostku/app/ui/profile/UbahPasswordViewModel;", "Landroidx/lifecycle/ViewModel;", "api", "Lcom/kostku/app/data/repository/KostKuApi;", "(Lcom/kostku/app/data/repository/KostKuApi;)V", "_changePasswordState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/kostku/app/util/Resource;", "", "changePasswordState", "Landroidx/lifecycle/LiveData;", "getChangePasswordState", "()Landroidx/lifecycle/LiveData;", "changePassword", "oldPassword", "", "newPassword", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class UbahPasswordViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.kostku.app.data.repository.KostKuApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.kostku.app.util.Resource<kotlin.Unit>> _changePasswordState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.kostku.app.util.Resource<kotlin.Unit>> changePasswordState = null;
    
    @javax.inject.Inject()
    public UbahPasswordViewModel(@org.jetbrains.annotations.NotNull()
    com.kostku.app.data.repository.KostKuApi api) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.kostku.app.util.Resource<kotlin.Unit>> getChangePasswordState() {
        return null;
    }
    
    public final void changePassword(@org.jetbrains.annotations.NotNull()
    java.lang.String oldPassword, @org.jetbrains.annotations.NotNull()
    java.lang.String newPassword) {
    }
}