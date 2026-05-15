package com.kostku.app.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u00e0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0014\b\u0001\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u00a7@\u00a2\u0006\u0002\u0010\tJ0\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u00032\u0014\b\u0001\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u00a7@\u00a2\u0006\u0002\u0010\tJ$\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ$\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ0\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\u0014\b\u0001\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u00a7@\u00a2\u0006\u0002\u0010\tJ$\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ$\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00040\u00032\b\b\u0001\u0010\u0016\u001a\u00020\u0017H\u00a7@\u00a2\u0006\u0002\u0010\u0018J$\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ$\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ0\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\u0014\b\u0001\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u00a7@\u00a2\u0006\u0002\u0010\tJ \u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u001fJ \u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001d0\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u001fJ \u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001d0\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u001fJ$\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ.\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0\u00032\b\b\u0001\u0010\'\u001a\u00020\b2\b\b\u0003\u0010(\u001a\u00020)H\u00a7@\u00a2\u0006\u0002\u0010*J \u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001d0\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u001fJ \u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001d0\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u001fJ \u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001d0\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u001fJ \u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u001d0\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u001fJ>\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001d0\u00040\u00032\b\b\u0001\u00101\u001a\u0002022\b\b\u0001\u00103\u001a\u0002022\b\b\u0003\u00104\u001a\u00020)H\u00a7@\u00a2\u0006\u0002\u00105J$\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070%0\u00032\b\b\u0003\u0010(\u001a\u00020)H\u00a7@\u00a2\u0006\u0002\u00108J \u00109\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001d0\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u001fJ\u001a\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u001fJ*\u0010<\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u001d0\u00040\u00032\b\b\u0001\u0010>\u001a\u00020)H\u00a7@\u00a2\u0006\u0002\u00108J\u001a\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u001fJ*\u0010A\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\u001d0\u00040\u00032\b\b\u0003\u0010C\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ$\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u001e\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\u00032\b\b\u0001\u0010\u0016\u001a\u00020GH\u00a7@\u00a2\u0006\u0002\u0010HJ*\u0010I\u001a\b\u0012\u0004\u0012\u00020F0\u00032\u0014\b\u0001\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u00a7@\u00a2\u0006\u0002\u0010\tJ\u001a\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u001fJ\u001a\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u001fJ$\u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\'\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ$\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u001e\u0010N\u001a\b\u0012\u0004\u0012\u00020F0\u00032\b\b\u0001\u0010N\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u001e\u0010O\u001a\b\u0012\u0004\u0012\u00020F0\u00032\b\b\u0001\u0010\u0016\u001a\u00020PH\u00a7@\u00a2\u0006\u0002\u0010QJ:\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\b2\u0014\b\u0001\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u00a7@\u00a2\u0006\u0002\u0010SJ*\u0010T\u001a\b\u0012\u0004\u0012\u00020U0\u00032\u0014\b\u0001\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u00a7@\u00a2\u0006\u0002\u0010\tJ$\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00040\u00032\b\b\u0001\u0010\u0016\u001a\u00020XH\u00a7@\u00a2\u0006\u0002\u0010YJ$\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u0016\u001a\u00020[H\u00a7@\u00a2\u0006\u0002\u0010\\J0\u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00040\u00032\u0014\b\u0001\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u00a7@\u00a2\u0006\u0002\u0010\tJ$\u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u00040\u00032\b\b\u0001\u0010\u0016\u001a\u00020_H\u00a7@\u00a2\u0006\u0002\u0010`J$\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ$\u0010b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ:\u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\b2\u0014\b\u0001\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020d0\u0007H\u00a7@\u00a2\u0006\u0002\u0010SJ:\u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\b2\u0014\b\u0001\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u00a7@\u00a2\u0006\u0002\u0010SJ:\u0010f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\b2\u0014\b\u0001\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u00a7@\u00a2\u0006\u0002\u0010SJ0\u0010g\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0\u00040\u00032\u0014\b\u0001\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u00a7@\u00a2\u0006\u0002\u0010\tJ$\u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0\u00040\u00032\b\b\u0001\u0010i\u001a\u00020jH\u00a7@\u00a2\u0006\u0002\u0010kJ.\u0010l\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010i\u001a\u00020jH\u00a7@\u00a2\u0006\u0002\u0010mJ.\u0010n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010i\u001a\u00020jH\u00a7@\u00a2\u0006\u0002\u0010mJ$\u0010o\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u0016\u001a\u00020pH\u00a7@\u00a2\u0006\u0002\u0010q\u00a8\u0006r"}, d2 = {"Lcom/kostku/app/data/repository/KostKuApi;", "", "addKamar", "Lretrofit2/Response;", "Lcom/kostku/app/data/model/ApiResponse;", "Lcom/kostku/app/data/model/Kost;", "kost", "", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addPenyewa", "Lcom/kostku/app/data/model/Penyewa;", "penyewa", "cancelBooking", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelPemilikBooking", "changePassword", "body", "confirmBooking", "createBooking", "Lcom/kostku/app/data/model/Booking;", "request", "Lcom/kostku/app/data/model/BookingRequest;", "(Lcom/kostku/app/data/model/BookingRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteKamar", "deletePenyewa", "forgotPassword", "getChatRooms", "", "Lcom/kostku/app/data/model/ChatRoom;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFavorites", "getFeaturedKost", "getKostDetail", "Lcom/kostku/app/data/model/KostDetail;", "getMessages", "Lcom/kostku/app/data/model/PaginatedResponse;", "Lcom/kostku/app/data/model/ChatMessage;", "roomId", "page", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMyBookings", "getMyKamar", "getMyPenyewa", "getMyUlasan", "Lcom/kostku/app/data/model/Review;", "getNearbyKost", "lat", "", "lng", "radius", "(DDILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNotifications", "Lcom/kostku/app/data/model/Notification;", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPemilikBookings", "getPemilikDashboard", "Lcom/kostku/app/data/model/DashboardStats;", "getPendapatan", "Lcom/kostku/app/data/model/PendapatanData;", "year", "getProfile", "Lcom/kostku/app/data/model/User;", "getTagihan", "Lcom/kostku/app/data/model/Tagihan;", "status", "kirimTagihan", "login", "Lcom/kostku/app/data/model/AuthResponse;", "Lcom/kostku/app/data/model/LoginRequest;", "(Lcom/kostku/app/data/model/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginGoogle", "logout", "markAllRead", "markAsRead", "markNotificationRead", "refreshToken", "register", "Lcom/kostku/app/data/model/RegisterRequest;", "(Lcom/kostku/app/data/model/RegisterRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replyUlasan", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchKost", "Lcom/kostku/app/data/model/SearchResponse;", "params", "sendMessage", "Lcom/kostku/app/data/model/SendMessageRequest;", "(Lcom/kostku/app/data/model/SendMessageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendOtp", "Lcom/kostku/app/data/model/OtpRequest;", "(Lcom/kostku/app/data/model/OtpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startChat", "submitReview", "Lcom/kostku/app/data/model/ReviewRequest;", "(Lcom/kostku/app/data/model/ReviewRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tandaiLunas", "toggleFavorite", "toggleKamarStatus", "", "updateKamar", "updatePenyewa", "updateProfile", "uploadAvatar", "file", "Lokhttp3/MultipartBody$Part;", "(Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadKamarPhoto", "(Ljava/lang/String;Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadKamarVideo", "verifyOtp", "Lcom/kostku/app/data/model/OtpVerifyRequest;", "(Lcom/kostku/app/data/model/OtpVerifyRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface KostKuApi {
    
    @retrofit2.http.POST(value = "auth/login")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object login(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.kostku.app.data.model.LoginRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.AuthResponse>> $completion);
    
    @retrofit2.http.POST(value = "auth/register")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object register(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.kostku.app.data.model.RegisterRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.AuthResponse>> $completion);
    
    @retrofit2.http.POST(value = "auth/otp/send")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object sendOtp(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.kostku.app.data.model.OtpRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.POST(value = "auth/otp/verify")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object verifyOtp(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.kostku.app.data.model.OtpVerifyRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.POST(value = "auth/refresh")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object refreshToken(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String refreshToken, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.AuthResponse>> $completion);
    
    @retrofit2.http.POST(value = "auth/logout")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object logout(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.POST(value = "auth/google")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object loginGoogle(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.AuthResponse>> $completion);
    
    @retrofit2.http.POST(value = "auth/forgot-password")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object forgotPassword(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.GET(value = "kost")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object searchKost(@retrofit2.http.QueryMap()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> params, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.SearchResponse>> $completion);
    
    @retrofit2.http.GET(value = "kost/featured")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getFeaturedKost(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.util.List<com.kostku.app.data.model.Kost>>>> $completion);
    
    @retrofit2.http.GET(value = "kost/nearby")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getNearbyKost(@retrofit2.http.Query(value = "lat")
    double lat, @retrofit2.http.Query(value = "lng")
    double lng, @retrofit2.http.Query(value = "radius")
    int radius, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.util.List<com.kostku.app.data.model.Kost>>>> $completion);
    
    @retrofit2.http.GET(value = "kost/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getKostDetail(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<com.kostku.app.data.model.KostDetail>>> $completion);
    
    @retrofit2.http.GET(value = "kost/favorites")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getFavorites(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.util.List<com.kostku.app.data.model.Kost>>>> $completion);
    
    @retrofit2.http.POST(value = "kost/{id}/favorite")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object toggleFavorite(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.POST(value = "reviews")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object submitReview(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.kostku.app.data.model.ReviewRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<com.kostku.app.data.model.Review>>> $completion);
    
    @retrofit2.http.POST(value = "bookings")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createBooking(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.kostku.app.data.model.BookingRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<com.kostku.app.data.model.Booking>>> $completion);
    
    @retrofit2.http.GET(value = "bookings")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMyBookings(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.util.List<com.kostku.app.data.model.Booking>>>> $completion);
    
    @retrofit2.http.DELETE(value = "bookings/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object cancelBooking(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.GET(value = "chat/rooms")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getChatRooms(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.util.List<com.kostku.app.data.model.ChatRoom>>>> $completion);
    
    @retrofit2.http.GET(value = "chat/rooms/{roomId}/messages")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMessages(@retrofit2.http.Path(value = "roomId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String roomId, @retrofit2.http.Query(value = "page")
    int page, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.PaginatedResponse<com.kostku.app.data.model.ChatMessage>>> $completion);
    
    @retrofit2.http.POST(value = "chat/messages")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object sendMessage(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.kostku.app.data.model.SendMessageRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<com.kostku.app.data.model.ChatMessage>>> $completion);
    
    @retrofit2.http.PUT(value = "chat/rooms/{roomId}/read")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object markAsRead(@retrofit2.http.Path(value = "roomId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String roomId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.POST(value = "chat/rooms")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object startChat(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<com.kostku.app.data.model.ChatRoom>>> $completion);
    
    @retrofit2.http.GET(value = "notifications")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getNotifications(@retrofit2.http.Query(value = "page")
    int page, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.PaginatedResponse<com.kostku.app.data.model.Notification>>> $completion);
    
    @retrofit2.http.PUT(value = "notifications/{id}/read")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object markNotificationRead(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.PUT(value = "notifications/read-all")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object markAllRead(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.GET(value = "user/profile")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getProfile(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<com.kostku.app.data.model.User>>> $completion);
    
    @retrofit2.http.PUT(value = "user/profile")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateProfile(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<com.kostku.app.data.model.User>>> $completion);
    
    @retrofit2.http.Multipart()
    @retrofit2.http.PUT(value = "user/avatar")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object uploadAvatar(@retrofit2.http.Part()
    @org.jetbrains.annotations.NotNull()
    okhttp3.MultipartBody.Part file, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<com.kostku.app.data.model.User>>> $completion);
    
    @retrofit2.http.PUT(value = "user/change-password")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object changePassword(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.GET(value = "pemilik/dashboard")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPemilikDashboard(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<com.kostku.app.data.model.DashboardStats>>> $completion);
    
    @retrofit2.http.GET(value = "pemilik/pendapatan")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPendapatan(@retrofit2.http.Query(value = "year")
    int year, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.util.List<com.kostku.app.data.model.PendapatanData>>>> $completion);
    
    @retrofit2.http.GET(value = "pemilik/kamar")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMyKamar(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.util.List<com.kostku.app.data.model.Kost>>>> $completion);
    
    @retrofit2.http.POST(value = "pemilik/kamar")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object addKamar(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, ? extends java.lang.Object> kost, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<com.kostku.app.data.model.Kost>>> $completion);
    
    @retrofit2.http.PUT(value = "pemilik/kamar/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateKamar(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, ? extends java.lang.Object> kost, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<com.kostku.app.data.model.Kost>>> $completion);
    
    @retrofit2.http.DELETE(value = "pemilik/kamar/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteKamar(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.PUT(value = "pemilik/kamar/{id}/status")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object toggleKamarStatus(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.Boolean> body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.Multipart()
    @retrofit2.http.POST(value = "pemilik/kamar/{id}/photos")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object uploadKamarPhoto(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @retrofit2.http.Part()
    @org.jetbrains.annotations.NotNull()
    okhttp3.MultipartBody.Part file, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.Multipart()
    @retrofit2.http.POST(value = "pemilik/kamar/{id}/video")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object uploadKamarVideo(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @retrofit2.http.Part()
    @org.jetbrains.annotations.NotNull()
    okhttp3.MultipartBody.Part file, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.GET(value = "pemilik/penyewa")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMyPenyewa(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.util.List<com.kostku.app.data.model.Penyewa>>>> $completion);
    
    @retrofit2.http.POST(value = "pemilik/penyewa")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object addPenyewa(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, ? extends java.lang.Object> penyewa, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<com.kostku.app.data.model.Penyewa>>> $completion);
    
    @retrofit2.http.PUT(value = "pemilik/penyewa/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updatePenyewa(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, ? extends java.lang.Object> penyewa, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<com.kostku.app.data.model.Penyewa>>> $completion);
    
    @retrofit2.http.DELETE(value = "pemilik/penyewa/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deletePenyewa(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.GET(value = "pemilik/tagihan")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTagihan(@retrofit2.http.Query(value = "status")
    @org.jetbrains.annotations.NotNull()
    java.lang.String status, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.util.List<com.kostku.app.data.model.Tagihan>>>> $completion);
    
    @retrofit2.http.PUT(value = "pemilik/tagihan/{id}/lunas")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object tandaiLunas(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.POST(value = "pemilik/tagihan/{id}/kirim")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object kirimTagihan(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.GET(value = "pemilik/ulasan")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMyUlasan(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.util.List<com.kostku.app.data.model.Review>>>> $completion);
    
    @retrofit2.http.POST(value = "pemilik/ulasan/{id}/reply")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object replyUlasan(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.GET(value = "pemilik/bookings")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPemilikBookings(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.util.List<com.kostku.app.data.model.Booking>>>> $completion);
    
    @retrofit2.http.PUT(value = "pemilik/bookings/{id}/confirm")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object confirmBooking(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.PUT(value = "pemilik/bookings/{id}/cancel")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object cancelPemilikBooking(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.kostku.app.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}