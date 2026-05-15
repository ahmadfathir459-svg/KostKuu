package com.kostku.app.data.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u000bH\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003JI\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020\u000bH\u00d6\u0001J\t\u0010$\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f\u00a8\u0006%"}, d2 = {"Lcom/kostku/app/data/model/ChatRoom;", "", "id", "", "kost", "Lcom/kostku/app/data/model/Kost;", "participant", "Lcom/kostku/app/data/model/User;", "lastMessage", "Lcom/kostku/app/data/model/ChatMessage;", "unreadCount", "", "updatedAt", "(Ljava/lang/String;Lcom/kostku/app/data/model/Kost;Lcom/kostku/app/data/model/User;Lcom/kostku/app/data/model/ChatMessage;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getKost", "()Lcom/kostku/app/data/model/Kost;", "getLastMessage", "()Lcom/kostku/app/data/model/ChatMessage;", "getParticipant", "()Lcom/kostku/app/data/model/User;", "getUnreadCount", "()I", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
public final class ChatRoom {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String id = null;
    @org.jetbrains.annotations.Nullable()
    private final com.kostku.app.data.model.Kost kost = null;
    @org.jetbrains.annotations.NotNull()
    private final com.kostku.app.data.model.User participant = null;
    @com.google.gson.annotations.SerializedName(value = "last_message")
    @org.jetbrains.annotations.Nullable()
    private final com.kostku.app.data.model.ChatMessage lastMessage = null;
    @com.google.gson.annotations.SerializedName(value = "unread_count")
    private final int unreadCount = 0;
    @com.google.gson.annotations.SerializedName(value = "updated_at")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String updatedAt = null;
    
    public ChatRoom(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    com.kostku.app.data.model.Kost kost, @org.jetbrains.annotations.NotNull()
    com.kostku.app.data.model.User participant, @org.jetbrains.annotations.Nullable()
    com.kostku.app.data.model.ChatMessage lastMessage, int unreadCount, @org.jetbrains.annotations.NotNull()
    java.lang.String updatedAt) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getId() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.kostku.app.data.model.Kost getKost() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.kostku.app.data.model.User getParticipant() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.kostku.app.data.model.ChatMessage getLastMessage() {
        return null;
    }
    
    public final int getUnreadCount() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getUpdatedAt() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.kostku.app.data.model.Kost component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.kostku.app.data.model.User component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.kostku.app.data.model.ChatMessage component4() {
        return null;
    }
    
    public final int component5() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.kostku.app.data.model.ChatRoom copy(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    com.kostku.app.data.model.Kost kost, @org.jetbrains.annotations.NotNull()
    com.kostku.app.data.model.User participant, @org.jetbrains.annotations.Nullable()
    com.kostku.app.data.model.ChatMessage lastMessage, int unreadCount, @org.jetbrains.annotations.NotNull()
    java.lang.String updatedAt) {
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