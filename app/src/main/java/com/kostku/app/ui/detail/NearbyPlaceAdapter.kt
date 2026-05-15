package com.kostku.app.ui.detail

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.kostku.app.data.model.NearbyPlace
import com.kostku.app.databinding.ItemNearbyPlaceBinding

class NearbyPlaceAdapter(private val places: List<NearbyPlace>) :
    RecyclerView.Adapter<NearbyPlaceAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemNearbyPlaceBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemNearbyPlaceBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val place = places[position]
        val emoji = when (place.type) {
            "campus" -> "🎓"
            "market" -> "🛒"
            "hospital" -> "🏥"
            "mall" -> "🏬"
            else -> "📍"
        }
        holder.binding.tvPlaceName.text = "$emoji ${place.name}"
        holder.binding.tvPlaceDistance.text = if (place.distance < 1.0)
            "${(place.distance * 1000).toInt()} m"
        else String.format("%.1f km", place.distance)
    }

    override fun getItemCount() = places.size
}
