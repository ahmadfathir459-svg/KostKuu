package com.kostku.app.ui.pemilik.ulasan

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.*
import com.kostku.app.data.model.Review
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.databinding.FragmentUlasanBinding
import com.kostku.app.databinding.ItemUlasanBinding
import com.kostku.app.util.*
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.lifecycle.HiltViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class UlasanFragment : Fragment() {
    private var _b: FragmentUlasanBinding? = null
    private val b get() = _b!!
    private val vm: UlasanViewModel by viewModels()

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentUlasanBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter = UlasanAdapter { ulasan, reply ->
            vm.reply(ulasan.id, reply)
        }
        b.rvUlasan.layoutManager = LinearLayoutManager(context)
        b.rvUlasan.adapter = adapter
        vm.ulasan.observe(viewLifecycleOwner) { r ->
            when (r) {
                is Resource.Loading -> b.progressBar.visible()
                is Resource.Success -> {
                    b.progressBar.gone(); adapter.submitList(r.data)
                    b.tvEmpty.visibility = if (r.data.isEmpty()) View.VISIBLE else View.GONE
                    val avg = if (r.data.isNotEmpty()) r.data.map { it.rating }.average() else 0.0
                    b.tvAvgRating.text = String.format("%.1f ⭐ (${r.data.size} ulasan)", avg)
                }
                is Resource.Error -> { b.progressBar.gone(); toast(r.message) }
            }
        }
        vm.replyResult.observe(viewLifecycleOwner) { msg -> if (msg.isNotBlank()) toast(msg) }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

class UlasanAdapter(private val onReply: (Review, String) -> Unit) :
    ListAdapter<Review, UlasanAdapter.VH>(object : DiffUtil.ItemCallback<Review>() {
        override fun areItemsTheSame(o: Review, n: Review) = o.id == n.id
        override fun areContentsTheSame(o: Review, n: Review) = o == n
    }) {
    inner class VH(val b: ItemUlasanBinding) : RecyclerView.ViewHolder(b.root)
    override fun onCreateViewHolder(p: ViewGroup, v: Int) =
        VH(ItemUlasanBinding.inflate(LayoutInflater.from(p.context), p, false))

    override fun onBindViewHolder(h: VH, pos: Int) {
        val r = getItem(pos)
        h.b.tvName.text = r.user.name
        h.b.tvComment.text = r.comment
        h.b.tvRating.text = "⭐".repeat(r.rating.toInt())
        h.b.tvDate.text = r.createdAt.toDisplayDate()
        h.b.btnReply.setOnClickListener {
            val reply = h.b.etReply.text.toString().trim()
            if (reply.isNotEmpty()) onReply(r, reply)
            else h.b.etReply.error = "Tulis balasan dulu"
        }
    }
}

@HiltViewModel
class UlasanViewModel @Inject constructor(private val api: KostKuApi) :
    androidx.lifecycle.ViewModel() {
    private val _ulasan = androidx.lifecycle.MutableLiveData<Resource<List<Review>>>()
    val ulasan: androidx.lifecycle.LiveData<Resource<List<Review>>> = _ulasan
    private val _replyResult = androidx.lifecycle.MutableLiveData<String>()
    val replyResult: androidx.lifecycle.LiveData<String> = _replyResult

    init {
        viewModelScope.launch {
            _ulasan.value = Resource.Loading()
            try {
                val r = api.getMyUlasan()
                _ulasan.value = if (r.isSuccessful) Resource.Success(r.body()?.data ?: emptyList())
                else Resource.Error("Gagal memuat ulasan")
            } catch (e: Exception) { _ulasan.value = Resource.Error("Tidak ada koneksi") }
        }
    }

    fun reply(ulasanId: String, text: String) {
        viewModelScope.launch {
            try {
                api.replyUlasan(ulasanId, mapOf("reply" to text))
                _replyResult.value = "✅ Balasan berhasil dikirim"
            } catch (_: Exception) { _replyResult.value = "Gagal mengirim balasan" }
        }
    }
}
