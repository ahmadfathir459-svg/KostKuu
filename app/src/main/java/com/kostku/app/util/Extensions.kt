package com.kostku.app.util

import android.content.Context
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*

// ── VIEW ──────────────────────────────────────────────────

fun View.visible() { visibility = View.VISIBLE }
fun View.gone() { visibility = View.GONE }
fun View.invisible() { visibility = View.INVISIBLE }
fun View.visibleIf(condition: Boolean) {
    visibility = if (condition) View.VISIBLE else View.GONE
}

// ── TOAST & SNACKBAR ──────────────────────────────────────

fun Fragment.toast(msg: String) {
    Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
}

fun Context.toast(msg: String) {
    Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
}

fun View.snack(msg: String, duration: Int = Snackbar.LENGTH_SHORT) {
    Snackbar.make(this, msg, duration).show()
}

// ── CURRENCY ──────────────────────────────────────────────

fun Long.toRupiah(): String {
    val format = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
    return format.format(this).replace("Rp", "Rp ").replace(",00", "")
}

fun Long.toRupiahShort(): String {
    return when {
        this >= 1_000_000 -> "Rp ${this / 1_000_000}jt"
        this >= 1_000 -> "Rp ${this / 1_000}rb"
        else -> "Rp $this"
    }
}

// ── DATE ──────────────────────────────────────────────────

fun String.toDisplayDate(): String {
    return try {
        val input = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        val output = SimpleDateFormat("dd MMM yyyy", Locale("id", "ID"))
        output.format(input.parse(this) ?: Date())
    } catch (e: Exception) { this }
}

fun String.toTimeAgo(): String {
    return try {
        val sdf = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        val date = sdf.parse(this) ?: return this
        val diff = System.currentTimeMillis() - date.time
        when {
            diff < 60_000 -> "Baru saja"
            diff < 3_600_000 -> "${diff / 60_000} menit lalu"
            diff < 86_400_000 -> "${diff / 3_600_000} jam lalu"
            diff < 604_800_000 -> "${diff / 86_400_000} hari lalu"
            else -> toDisplayDate()
        }
    } catch (e: Exception) { this }
}

// ── DISTANCE ──────────────────────────────────────────────

fun Double.toDistanceString(): String {
    return if (this < 1.0) "${(this * 1000).toInt()} m"
    else String.format("%.1f km", this)
}

// ── NETWORK RESULT ────────────────────────────────────────

sealed class Resource<T> {
    data class Success<T>(val data: T) : Resource<T>()
    data class Error<T>(val message: String, val code: Int = 0) : Resource<T>()
    class Loading<T> : Resource<T>()
}
