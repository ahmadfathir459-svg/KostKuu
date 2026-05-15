package com.kostku.app.ui.pemilik.pembayaran;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0007J\u0010\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u0007J\u000e\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0007R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R#\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f\u00a8\u0006\u001a"}, d2 = {"Lcom/kostku/app/ui/pemilik/pembayaran/PembayaranViewModel;", "Landroidx/lifecycle/ViewModel;", "api", "Lcom/kostku/app/data/repository/KostKuApi;", "(Lcom/kostku/app/data/repository/KostKuApi;)V", "_actionResult", "Landroidx/lifecycle/MutableLiveData;", "", "_tagihan", "Lcom/kostku/app/util/Resource;", "", "Lcom/kostku/app/data/model/Tagihan;", "actionResult", "Landroidx/lifecycle/LiveData;", "getActionResult", "()Landroidx/lifecycle/LiveData;", "currentStatus", "tagihan", "getTagihan", "exportLaporan", "", "kirimTagihan", "tagihanId", "loadTagihan", "status", "tandaiLunas", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class PembayaranViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.kostku.app.data.repository.KostKuApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.kostku.app.util.Resource<java.util.List<com.kostku.app.data.model.Tagihan>>> _tagihan = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.kostku.app.util.Resource<java.util.List<com.kostku.app.data.model.Tagihan>>> tagihan = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.String> _actionResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.String> actionResult = null;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String currentStatus = "all";
    
    @javax.inject.Inject()
    public PembayaranViewModel(@org.jetbrains.annotations.NotNull()
    com.kostku.app.data.repository.KostKuApi api) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.kostku.app.util.Resource<java.util.List<com.kostku.app.data.model.Tagihan>>> getTagihan() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.String> getActionResult() {
        return null;
    }
    
    public final void loadTagihan(@org.jetbrains.annotations.NotNull()
    java.lang.String status) {
    }
    
    public final void tandaiLunas(@org.jetbrains.annotations.NotNull()
    java.lang.String tagihanId) {
    }
    
    public final void kirimTagihan(@org.jetbrains.annotations.NotNull()
    java.lang.String tagihanId) {
    }
    
    public final void exportLaporan() {
    }
}