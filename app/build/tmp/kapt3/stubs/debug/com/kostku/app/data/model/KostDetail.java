package com.kostku.app.data.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003JC\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e\u00a8\u0006\u001d"}, d2 = {"Lcom/kostku/app/data/model/KostDetail;", "", "kost", "Lcom/kostku/app/data/model/Kost;", "reviews", "", "Lcom/kostku/app/data/model/Review;", "nearbyPlaces", "Lcom/kostku/app/data/model/NearbyPlace;", "similarKost", "(Lcom/kostku/app/data/model/Kost;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getKost", "()Lcom/kostku/app/data/model/Kost;", "getNearbyPlaces", "()Ljava/util/List;", "getReviews", "getSimilarKost", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"})
public final class KostDetail {
    @org.jetbrains.annotations.NotNull()
    private final com.kostku.app.data.model.Kost kost = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.kostku.app.data.model.Review> reviews = null;
    @com.google.gson.annotations.SerializedName(value = "nearby_places")
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.kostku.app.data.model.NearbyPlace> nearbyPlaces = null;
    @com.google.gson.annotations.SerializedName(value = "similar_kost")
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.kostku.app.data.model.Kost> similarKost = null;
    
    public KostDetail(@org.jetbrains.annotations.NotNull()
    com.kostku.app.data.model.Kost kost, @org.jetbrains.annotations.NotNull()
    java.util.List<com.kostku.app.data.model.Review> reviews, @org.jetbrains.annotations.NotNull()
    java.util.List<com.kostku.app.data.model.NearbyPlace> nearbyPlaces, @org.jetbrains.annotations.NotNull()
    java.util.List<com.kostku.app.data.model.Kost> similarKost) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.kostku.app.data.model.Kost getKost() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.kostku.app.data.model.Review> getReviews() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.kostku.app.data.model.NearbyPlace> getNearbyPlaces() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.kostku.app.data.model.Kost> getSimilarKost() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.kostku.app.data.model.Kost component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.kostku.app.data.model.Review> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.kostku.app.data.model.NearbyPlace> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.kostku.app.data.model.Kost> component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.kostku.app.data.model.KostDetail copy(@org.jetbrains.annotations.NotNull()
    com.kostku.app.data.model.Kost kost, @org.jetbrains.annotations.NotNull()
    java.util.List<com.kostku.app.data.model.Review> reviews, @org.jetbrains.annotations.NotNull()
    java.util.List<com.kostku.app.data.model.NearbyPlace> nearbyPlaces, @org.jetbrains.annotations.NotNull()
    java.util.List<com.kostku.app.data.model.Kost> similarKost) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}