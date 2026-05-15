package com.kostku.app.ui.pemilik.ulasan;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u0011B\u001f\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u00a2\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\u00020\u00072\n\u0010\n\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fH\u0016R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/kostku/app/ui/pemilik/ulasan/UlasanAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/kostku/app/data/model/Review;", "Lcom/kostku/app/ui/pemilik/ulasan/UlasanAdapter$VH;", "onReply", "Lkotlin/Function2;", "", "", "(Lkotlin/jvm/functions/Function2;)V", "onBindViewHolder", "h", "pos", "", "onCreateViewHolder", "p", "Landroid/view/ViewGroup;", "v", "VH", "app_debug"})
public final class UlasanAdapter extends androidx.recyclerview.widget.ListAdapter<com.kostku.app.data.model.Review, com.kostku.app.ui.pemilik.ulasan.UlasanAdapter.VH> {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function2<com.kostku.app.data.model.Review, java.lang.String, kotlin.Unit> onReply = null;
    
    public UlasanAdapter(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function2<? super com.kostku.app.data.model.Review, ? super java.lang.String, kotlin.Unit> onReply) {
        super(null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.kostku.app.ui.pemilik.ulasan.UlasanAdapter.VH onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup p, int v) {
        return null;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.kostku.app.ui.pemilik.ulasan.UlasanAdapter.VH h, int pos) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/kostku/app/ui/pemilik/ulasan/UlasanAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "b", "Lcom/kostku/app/databinding/ItemUlasanBinding;", "(Lcom/kostku/app/ui/pemilik/ulasan/UlasanAdapter;Lcom/kostku/app/databinding/ItemUlasanBinding;)V", "getB", "()Lcom/kostku/app/databinding/ItemUlasanBinding;", "app_debug"})
    public final class VH extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final com.kostku.app.databinding.ItemUlasanBinding b = null;
        
        public VH(@org.jetbrains.annotations.NotNull()
        com.kostku.app.databinding.ItemUlasanBinding b) {
            super(null);
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.kostku.app.databinding.ItemUlasanBinding getB() {
            return null;
        }
    }
}