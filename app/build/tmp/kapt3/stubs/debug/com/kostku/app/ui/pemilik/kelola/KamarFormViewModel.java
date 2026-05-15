package com.kostku.app.ui.pemilik.kelola;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001a\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0014J\"\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00142\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013R\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00a8\u0006\u0019"}, d2 = {"Lcom/kostku/app/ui/pemilik/kelola/KamarFormViewModel;", "Landroidx/lifecycle/ViewModel;", "api", "Lcom/kostku/app/data/repository/KostKuApi;", "(Lcom/kostku/app/data/repository/KostKuApi;)V", "_existingKamar", "Landroidx/lifecycle/MutableLiveData;", "Lcom/kostku/app/data/model/Kost;", "_saveState", "Lcom/kostku/app/util/Resource;", "existingKamar", "Landroidx/lifecycle/LiveData;", "getExistingKamar", "()Landroidx/lifecycle/LiveData;", "saveState", "getSaveState", "addKamar", "", "data", "", "", "", "loadKamar", "id", "updateKamar", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class KamarFormViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.kostku.app.data.repository.KostKuApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.kostku.app.util.Resource<com.kostku.app.data.model.Kost>> _saveState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.kostku.app.util.Resource<com.kostku.app.data.model.Kost>> saveState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.kostku.app.data.model.Kost> _existingKamar = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.kostku.app.data.model.Kost> existingKamar = null;
    
    @javax.inject.Inject()
    public KamarFormViewModel(@org.jetbrains.annotations.NotNull()
    com.kostku.app.data.repository.KostKuApi api) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.kostku.app.util.Resource<com.kostku.app.data.model.Kost>> getSaveState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.kostku.app.data.model.Kost> getExistingKamar() {
        return null;
    }
    
    public final void loadKamar(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    public final void addKamar(@org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, ? extends java.lang.Object> data) {
    }
    
    public final void updateKamar(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, ? extends java.lang.Object> data) {
    }
}