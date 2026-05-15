package com.kostku.app.data.model

import com.google.gson.annotations.SerializedName

// ── AUTH ──────────────────────────────────────────────────

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val name: String,
    val email: String,
    val phone: String,
    val password: String,
    val role: String  // "pencari" or "pemilik"
)

data class AuthResponse(
    val success: Boolean,
    val message: String,
    val data: AuthData?
)

data class AuthData(
    val token: String,
    @SerializedName("refresh_token") val refreshToken: String,
    val user: User
)

data class OtpRequest(
    val phone: String? = null,
    val email: String? = null
)

data class OtpVerifyRequest(
    val code: String,
    val phone: String? = null,
    val email: String? = null
)

// ── USER ──────────────────────────────────────────────────

data class User(
    val id: String,
    val name: String,
    val email: String,
    val phone: String,
    val role: String,  // "pencari" or "pemilik"
    val avatar: String?,
    @SerializedName("is_verified") val isVerified: Boolean,
    @SerializedName("created_at") val createdAt: String
)

// ── KOST ──────────────────────────────────────────────────

data class Kost(
    val id: String,
    val title: String,
    val description: String,
    val address: String,
    val city: String,
    val lat: Double,
    val lng: Double,
    val price: Long,
    @SerializedName("price_period") val pricePeriod: String, // "month"
    val type: String,  // "putra","putri","campur"
    val size: Int,     // m²
    val rating: Float,
    @SerializedName("review_count") val reviewCount: Int,
    @SerializedName("is_available") val isAvailable: Boolean,
    @SerializedName("is_featured") val isFeatured: Boolean,
    val distance: Double?,  // km (from user)
    val photos: List<String>,
    @SerializedName("video_url") val videoUrl: String?,
    val facilities: List<String>,
    val owner: KostOwner?,
    @SerializedName("created_at") val createdAt: String,
    @SerializedName("updated_at") val updatedAt: String
)

data class KostOwner(
    val id: String,
    val name: String,
    val avatar: String?,
    @SerializedName("is_online") val isOnline: Boolean,
    @SerializedName("response_time") val responseTime: String
)

data class KostDetail(
    val kost: Kost,
    val reviews: List<Review>,
    @SerializedName("nearby_places") val nearbyPlaces: List<NearbyPlace>,
    @SerializedName("similar_kost") val similarKost: List<Kost>
)

// ── SEARCH & FILTER ───────────────────────────────────────

data class SearchFilter(
    val query: String = "",
    val city: String = "",
    val lat: Double? = null,
    val lng: Double? = null,
    val radius: Int = 5,      // km
    val minPrice: Long = 0,
    val maxPrice: Long = 5_000_000,
    val type: String = "all", // all/putra/putri/campur
    val minSize: Int = 0,
    val maxSize: Int = 100,
    val minRating: Float = 0f,
    val facilities: List<String> = emptyList(),
    val sortBy: String = "nearest", // nearest/cheapest/newest/rating
    val page: Int = 1,
    val limit: Int = 10
)

data class SearchResponse(
    val success: Boolean,
    val data: List<Kost>,
    val total: Int,
    val page: Int,
    @SerializedName("total_pages") val totalPages: Int
)

// ── REVIEW ────────────────────────────────────────────────

data class Review(
    val id: String,
    val user: User,
    val rating: Float,
    val comment: String,
    val photos: List<String>,
    @SerializedName("created_at") val createdAt: String
)

data class ReviewRequest(
    @SerializedName("kost_id") val kostId: String,
    val rating: Float,
    val comment: String
)

// ── BOOKING / SURVEI ──────────────────────────────────────

data class BookingRequest(
    @SerializedName("kost_id") val kostId: String,
    @SerializedName("schedule_date") val scheduleDate: String,
    @SerializedName("schedule_time") val scheduleTime: String,
    val notes: String = ""
)

data class Booking(
    val id: String,
    val kost: Kost,
    val user: User,
    val status: String, // pending/confirmed/cancelled/done
    @SerializedName("schedule_date") val scheduleDate: String,
    @SerializedName("schedule_time") val scheduleTime: String,
    val notes: String,
    @SerializedName("created_at") val createdAt: String
)

// ── CHAT ──────────────────────────────────────────────────

data class ChatRoom(
    val id: String,
    val kost: Kost?,
    val participant: User,
    @SerializedName("last_message") val lastMessage: ChatMessage?,
    @SerializedName("unread_count") val unreadCount: Int,
    @SerializedName("updated_at") val updatedAt: String
)

data class ChatMessage(
    val id: String,
    @SerializedName("room_id") val roomId: String,
    val sender: User,
    val content: String,
    val type: String, // text/image/location
    @SerializedName("is_read") val isRead: Boolean,
    @SerializedName("created_at") val createdAt: String
)

data class SendMessageRequest(
    @SerializedName("room_id") val roomId: String,
    val content: String,
    val type: String = "text"
)

// ── NOTIFICATION ──────────────────────────────────────────

data class Notification(
    val id: String,
    val title: String,
    val body: String,
    val type: String, // chat/booking/payment/promo/system
    val data: Map<String, String>,
    @SerializedName("is_read") val isRead: Boolean,
    @SerializedName("created_at") val createdAt: String
)

// ── NEARBY ────────────────────────────────────────────────

data class NearbyPlace(
    val name: String,
    val type: String, // campus/market/hospital/mall
    val distance: Double
)

// ── PEMILIK ───────────────────────────────────────────────

data class DashboardStats(
    @SerializedName("total_kamar") val totalKamar: Int,
    @SerializedName("kamar_terisi") val kamarTerisi: Int,
    @SerializedName("kamar_kosong") val kamarKosong: Int,
    @SerializedName("total_penyewa") val totalPenyewa: Int,
    @SerializedName("pendapatan_bulan_ini") val pendapatanBulanIni: Long,
    @SerializedName("pending_tagihan") val pendingTagihan: Int,
    @SerializedName("pesan_belum_dibaca") val pesanBelumDibaca: Int,
    @SerializedName("survei_hari_ini") val surveiHariIni: Int,
    @SerializedName("occupancy_rate") val occupancyRate: Float
)

data class Penyewa(
    val id: String,
    val user: User,
    @SerializedName("kost_id") val kostId: String,
    @SerializedName("room_number") val roomNumber: String,
    @SerializedName("start_date") val startDate: String,
    @SerializedName("end_date") val endDate: String,
    val status: String, // active/expired/terminated
    @SerializedName("ktp_url") val ktpUrl: String?
)

data class Tagihan(
    val id: String,
    val penyewa: Penyewa,
    val amount: Long,
    val month: String,
    val year: Int,
    val status: String, // paid/unpaid/overdue
    @SerializedName("due_date") val dueDate: String,
    @SerializedName("paid_date") val paidDate: String?,
    @SerializedName("payment_proof") val paymentProof: String?
)

data class PendapatanData(
    val month: String,
    val amount: Long
)

// ── API RESPONSE WRAPPER ──────────────────────────────────

data class ApiResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T?
)

data class PaginatedResponse<T>(
    val success: Boolean,
    val data: List<T>,
    val total: Int,
    val page: Int,
    @SerializedName("total_pages") val totalPages: Int
)
