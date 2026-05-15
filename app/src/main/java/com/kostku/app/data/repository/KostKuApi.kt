package com.kostku.app.data.repository

import com.kostku.app.data.model.*
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.*

interface KostKuApi {

    // ── AUTH ──────────────────────────────────────────────

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>

    @POST("auth/otp/send")
    suspend fun sendOtp(@Body request: OtpRequest): Response<ApiResponse<Any>>

    @POST("auth/otp/verify")
    suspend fun verifyOtp(@Body request: OtpVerifyRequest): Response<ApiResponse<Any>>

    @POST("auth/refresh")
    suspend fun refreshToken(@Header("Authorization") refreshToken: String): Response<AuthResponse>

    @POST("auth/logout")
    suspend fun logout(): Response<ApiResponse<Any>>

    @POST("auth/google")
    suspend fun loginGoogle(@Body body: Map<String, String>): Response<AuthResponse>

    @POST("auth/forgot-password")
    suspend fun forgotPassword(@Body body: Map<String, String>): Response<ApiResponse<Any>>

    // ── KOST ──────────────────────────────────────────────

    @GET("kost")
    suspend fun searchKost(
        @QueryMap params: Map<String, String>
    ): Response<SearchResponse>

    @GET("kost/featured")
    suspend fun getFeaturedKost(): Response<ApiResponse<List<Kost>>>

    @GET("kost/nearby")
    suspend fun getNearbyKost(
        @Query("lat") lat: Double,
        @Query("lng") lng: Double,
        @Query("radius") radius: Int = 5
    ): Response<ApiResponse<List<Kost>>>

    @GET("kost/{id}")
    suspend fun getKostDetail(@Path("id") id: String): Response<ApiResponse<KostDetail>>

    @GET("kost/favorites")
    suspend fun getFavorites(): Response<ApiResponse<List<Kost>>>

    @POST("kost/{id}/favorite")
    suspend fun toggleFavorite(@Path("id") id: String): Response<ApiResponse<Any>>

    // ── REVIEW ────────────────────────────────────────────

    @POST("reviews")
    suspend fun submitReview(@Body request: ReviewRequest): Response<ApiResponse<Review>>

    // ── BOOKING ───────────────────────────────────────────

    @POST("bookings")
    suspend fun createBooking(@Body request: BookingRequest): Response<ApiResponse<Booking>>

    @GET("bookings")
    suspend fun getMyBookings(): Response<ApiResponse<List<Booking>>>

    @DELETE("bookings/{id}")
    suspend fun cancelBooking(@Path("id") id: String): Response<ApiResponse<Any>>

    // ── CHAT ──────────────────────────────────────────────

    @GET("chat/rooms")
    suspend fun getChatRooms(): Response<ApiResponse<List<ChatRoom>>>

    @GET("chat/rooms/{roomId}/messages")
    suspend fun getMessages(
        @Path("roomId") roomId: String,
        @Query("page") page: Int = 1
    ): Response<PaginatedResponse<ChatMessage>>

    @POST("chat/messages")
    suspend fun sendMessage(@Body request: SendMessageRequest): Response<ApiResponse<ChatMessage>>

    @PUT("chat/rooms/{roomId}/read")
    suspend fun markAsRead(@Path("roomId") roomId: String): Response<ApiResponse<Any>>

    @POST("chat/rooms")
    suspend fun startChat(@Body body: Map<String, String>): Response<ApiResponse<ChatRoom>>

    // ── NOTIFICATION ──────────────────────────────────────

    @GET("notifications")
    suspend fun getNotifications(@Query("page") page: Int = 1): Response<PaginatedResponse<Notification>>

    @PUT("notifications/{id}/read")
    suspend fun markNotificationRead(@Path("id") id: String): Response<ApiResponse<Any>>

    @PUT("notifications/read-all")
    suspend fun markAllRead(): Response<ApiResponse<Any>>

    // ── USER PROFILE ──────────────────────────────────────

    @GET("user/profile")
    suspend fun getProfile(): Response<ApiResponse<User>>

    @PUT("user/profile")
    suspend fun updateProfile(@Body body: Map<String, String>): Response<ApiResponse<User>>

    @Multipart
    @PUT("user/avatar")
    suspend fun uploadAvatar(@Part file: MultipartBody.Part): Response<ApiResponse<User>>

    @PUT("user/change-password")
    suspend fun changePassword(@Body body: Map<String, String>): Response<ApiResponse<Any>>

    // ── PEMILIK: DASHBOARD ────────────────────────────────

    @GET("pemilik/dashboard")
    suspend fun getPemilikDashboard(): Response<ApiResponse<DashboardStats>>

    @GET("pemilik/pendapatan")
    suspend fun getPendapatan(
        @Query("year") year: Int
    ): Response<ApiResponse<List<PendapatanData>>>

    // ── PEMILIK: KAMAR ────────────────────────────────────

    @GET("pemilik/kamar")
    suspend fun getMyKamar(): Response<ApiResponse<List<Kost>>>

    @POST("pemilik/kamar")
    suspend fun addKamar(@Body kost: Map<String, Any>): Response<ApiResponse<Kost>>

    @PUT("pemilik/kamar/{id}")
    suspend fun updateKamar(
        @Path("id") id: String,
        @Body kost: Map<String, Any>
    ): Response<ApiResponse<Kost>>

    @DELETE("pemilik/kamar/{id}")
    suspend fun deleteKamar(@Path("id") id: String): Response<ApiResponse<Any>>

    @PUT("pemilik/kamar/{id}/status")
    suspend fun toggleKamarStatus(
        @Path("id") id: String,
        @Body body: Map<String, Boolean>
    ): Response<ApiResponse<Any>>

    @Multipart
    @POST("pemilik/kamar/{id}/photos")
    suspend fun uploadKamarPhoto(
        @Path("id") id: String,
        @Part file: MultipartBody.Part
    ): Response<ApiResponse<Any>>

    @Multipart
    @POST("pemilik/kamar/{id}/video")
    suspend fun uploadKamarVideo(
        @Path("id") id: String,
        @Part file: MultipartBody.Part
    ): Response<ApiResponse<Any>>

    // ── PEMILIK: PENYEWA ──────────────────────────────────

    @GET("pemilik/penyewa")
    suspend fun getMyPenyewa(): Response<ApiResponse<List<Penyewa>>>

    @POST("pemilik/penyewa")
    suspend fun addPenyewa(@Body penyewa: Map<String, Any>): Response<ApiResponse<Penyewa>>

    @PUT("pemilik/penyewa/{id}")
    suspend fun updatePenyewa(
        @Path("id") id: String,
        @Body penyewa: Map<String, Any>
    ): Response<ApiResponse<Penyewa>>

    @DELETE("pemilik/penyewa/{id}")
    suspend fun deletePenyewa(@Path("id") id: String): Response<ApiResponse<Any>>

    // ── PEMILIK: TAGIHAN ──────────────────────────────────

    @GET("pemilik/tagihan")
    suspend fun getTagihan(
        @Query("status") status: String = "all"
    ): Response<ApiResponse<List<Tagihan>>>

    @PUT("pemilik/tagihan/{id}/lunas")
    suspend fun tandaiLunas(@Path("id") id: String): Response<ApiResponse<Any>>

    @POST("pemilik/tagihan/{id}/kirim")
    suspend fun kirimTagihan(@Path("id") id: String): Response<ApiResponse<Any>>

    // ── PEMILIK: ULASAN ───────────────────────────────────

    @GET("pemilik/ulasan")
    suspend fun getMyUlasan(): Response<ApiResponse<List<Review>>>

    @POST("pemilik/ulasan/{id}/reply")
    suspend fun replyUlasan(
        @Path("id") id: String,
        @Body body: Map<String, String>
    ): Response<ApiResponse<Any>>

    // ── PEMILIK: SURVEI/BOOKING ───────────────────────────

    @GET("pemilik/bookings")
    suspend fun getPemilikBookings(): Response<ApiResponse<List<Booking>>>

    @PUT("pemilik/bookings/{id}/confirm")
    suspend fun confirmBooking(@Path("id") id: String): Response<ApiResponse<Any>>

    @PUT("pemilik/bookings/{id}/cancel")
    suspend fun cancelPemilikBooking(@Path("id") id: String): Response<ApiResponse<Any>>
}
