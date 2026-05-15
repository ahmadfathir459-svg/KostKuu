package com.kostku.app.ui.pemilik.penyewa

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.kostku.app.R
import com.kostku.app.data.model.Penyewa
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.databinding.FragmentDataPenyewaBinding
import com.kostku.app.databinding.ItemPenyewaBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.lifecycle.HiltViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class DataPenyewaFragment : Fragment() {
    private var _binding: FragmentDataPenyewaBinding? = null
    private val binding get() = _binding!!
    private val viewModel: PenyewaViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?) =
        FragmentDataPenyewaBinding.inflate(inflater, container, false).also { _binding = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter = PenyewaAdapter(
            onChat = { penyewa -> toast("Chat dengan ${penyewa.user.name}") },
            onDetail = { penyewa -> showPenyewaDetail(penyewa) }
        )
        binding.rvPenyewa.layoutManager = LinearLayoutManager(context)
        binding.rvPenyewa.adapter = adapter

        binding.etSearch.doAfterTextChanged { text ->
            viewModel.filter(text.toString())
        }

        binding.chipSemua.setOnClickListener { viewModel.filterByStatus("all") }
        binding.chipAktif.setOnClickListener { viewModel.filterByStatus("active") }
        binding.chipExpired.setOnClickListener { viewModel.filterByStatus("expired") }

        binding.btnTambahPenyewa.setOnClickListener { showTambahPenyewaDialog() }
        binding.swipeRefresh.setOnRefreshListener { viewModel.load() }

        viewModel.penyewaList.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.visible()
                is Resource.Success -> {
                    binding.progressBar.gone()
                    binding.swipeRefresh.isRefreshing = false
                    adapter.submitList(resource.data)
                    binding.tvCount.text = "${resource.data.size} penyewa aktif"
                    binding.tvEmpty.visibility = if (resource.data.isEmpty()) View.VISIBLE else View.GONE
                }
                is Resource.Error -> {
                    binding.progressBar.gone()
                    binding.swipeRefresh.isRefreshing = false
                    toast(resource.message)
                }
            }
        }
    }

    private fun showPenyewaDetail(penyewa: Penyewa) {
        val info = buildString {
            append("👤 ${penyewa.user.name}\n")
            append("📞 ${penyewa.user.phone}\n")
            append("🛏️ Kamar ${penyewa.roomNumber}\n")
            append("📅 ${penyewa.startDate} s/d ${penyewa.endDate}\n")
            append("🔖 Status: ${penyewa.status.replaceFirstChar { it.uppercase() }}")
        }
        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setTitle("Detail Penyewa")
            .setMessage(info)
            .setPositiveButton("OK", null)
            .show()
    }

    private fun showTambahPenyewaDialog() {
        toast("Fitur tambah penyewa manual akan segera hadir")
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}

// ── ADAPTER ──────────────────────────────────────────────────────────────────

class PenyewaAdapter(
    private val onChat: (Penyewa) -> Unit,
    private val onDetail: (Penyewa) -> Unit
) : ListAdapter<Penyewa, PenyewaAdapter.VH>(object : DiffUtil.ItemCallback<Penyewa>() {
    override fun areItemsTheSame(o: Penyewa, n: Penyewa) = o.id == n.id
    override fun areContentsTheSame(o: Penyewa, n: Penyewa) = o == n
}) {
    inner class VH(val binding: ItemPenyewaBinding) : RecyclerView.ViewHolder(binding.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemPenyewaBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) {
        val p = getItem(position)
        holder.binding.tvName.text = p.user.name
        holder.binding.tvPhone.text = p.user.phone
        holder.binding.tvRoom.text = "Kamar ${p.roomNumber}"
        holder.binding.tvPeriod.text = "${p.startDate} — ${p.endDate}"
        val (statusText, statusColor) = when (p.status) {
            "active" -> "✅ Aktif" to R.color.green_accent
            "expired" -> "⏰ Expired" to R.color.orange
            else -> "❌ Terminated" to R.color.red
        }
        holder.binding.tvStatus.text = statusText
        holder.binding.tvStatus.setTextColor(holder.itemView.context.getColor(statusColor))
        Glide.with(holder.binding.ivAvatar).load(p.user.avatar).circleCrop()
            .placeholder(R.drawable.ic_person).into(holder.binding.ivAvatar)
        holder.binding.btnChat.setOnClickListener { onChat(p) }
        holder.binding.root.setOnClickListener { onDetail(p) }
    }
}

// ── VIEW MODEL ────────────────────────────────────────────────────────────────

@HiltViewModel
class PenyewaViewModel @Inject constructor(private val api: KostKuApi) :
    androidx.lifecycle.ViewModel() {

    private val _penyewaList = androidx.lifecycle.MutableLiveData<Resource<List<Penyewa>>>()
    val penyewaList: androidx.lifecycle.LiveData<Resource<List<Penyewa>>> = _penyewaList

    private var allList: List<Penyewa> = emptyList()
    private var currentStatus = "all"
    private var searchQuery = ""

    init { load() }

    fun load() {
        viewModelScope.launch {
            _penyewaList.value = Resource.Loading()
            try {
                val r = api.getMyPenyewa()
                allList = if (r.isSuccessful) r.body()?.data ?: emptyList() else emptyList()
                applyFilters()
            } catch (e: Exception) { _penyewaList.value = Resource.Error("Tidak ada koneksi") }
        }
    }

    fun filter(query: String) { searchQuery = query; applyFilters() }
    fun filterByStatus(status: String) { currentStatus = status; applyFilters() }

    private fun applyFilters() {
        var list = allList
        if (currentStatus != "all") list = list.filter { it.status == currentStatus }
        if (searchQuery.isNotBlank()) {
            list = list.filter {
                it.user.name.contains(searchQuery, ignoreCase = true) ||
                it.user.phone.contains(searchQuery) ||
                it.roomNumber.contains(searchQuery, ignoreCase = true)
            }
        }
        _penyewaList.value = Resource.Success(list)
    }
}
