package com.kostku.app.ui.pemilik.kelola

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.kostku.app.databinding.FragmentKamarFormBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class KamarFormFragment : Fragment() {

    private var _binding: FragmentKamarFormBinding? = null
    private val binding get() = _binding!!
    private val viewModel: KamarFormViewModel by viewModels()
    private val args: KamarFormFragmentArgs by navArgs()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?) =
        FragmentKamarFormBinding.inflate(inflater, container, false).also { _binding = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        observeViewModel()

        if (args.kamarId.isNotBlank()) {
            binding.tvTitle.text = "Edit Kamar"
            viewModel.loadKamar(args.kamarId)
        } else {
            binding.tvTitle.text = "Tambah Kamar Baru"
        }
    }

    private fun setupUI() {
        binding.btnBack.setOnClickListener { findNavController().popBackStack() }

        // Facilities checkboxes
        val facilityMap = mapOf(
            binding.cbAC to "AC",
            binding.cbWifi to "WiFi",
            binding.cbKmDalam to "KM Dalam",
            binding.cbParkir to "Parkir Motor",
            binding.cbParkirMobil to "Parkir Mobil",
            binding.cbDapur to "Dapur",
            binding.cbLemari to "Lemari",
            binding.cbKasur to "Kasur",
            binding.cbMeja to "Meja Belajar",
            binding.cbTV to "TV",
            binding.cbLaundry to "Laundry"
        )

        // Photo upload
        binding.btnAddPhoto.setOnClickListener { toast("Pilih foto dari galeri atau kamera") }
        binding.btnAddVideo.setOnClickListener { toast("Upload video tur kamar") }

        binding.btnSimpan.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val address = binding.etAddress.text.toString().trim()
            val priceStr = binding.etPrice.text.toString().trim()
            val sizeStr = binding.etSize.text.toString().trim()
            val desc = binding.etDescription.text.toString().trim()
            val type = when {
                binding.rbPutra.isChecked -> "putra"
                binding.rbPutri.isChecked -> "putri"
                else -> "campur"
            }
            val facilities = facilityMap.filter { it.key.isChecked }.values.toList()

            when {
                title.isEmpty() -> binding.etTitle.error = "Nama kamar wajib diisi"
                address.isEmpty() -> binding.etAddress.error = "Alamat wajib diisi"
                priceStr.isEmpty() -> binding.etPrice.error = "Harga wajib diisi"
                sizeStr.isEmpty() -> binding.etSize.error = "Ukuran kamar wajib diisi"
                else -> {
                    val data = mapOf<String, Any>(
                        "title" to title,
                        "address" to address,
                        "price" to priceStr.toLong(),
                        "size" to sizeStr.toInt(),
                        "type" to type,
                        "description" to desc,
                        "facilities" to facilities
                    )
                    if (args.kamarId.isNotBlank()) viewModel.updateKamar(args.kamarId, data)
                    else viewModel.addKamar(data)
                }
            }
        }
    }

    private fun observeViewModel() {
        viewModel.saveState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> { binding.btnSimpan.isEnabled = false; binding.progressBar.visible() }
                is Resource.Success -> {
                    binding.btnSimpan.isEnabled = true
                    binding.progressBar.gone()
                    toast("✅ Kamar berhasil disimpan!")
                    findNavController().popBackStack()
                }
                is Resource.Error -> {
                    binding.btnSimpan.isEnabled = true
                    binding.progressBar.gone()
                    toast(resource.message)
                }
            }
        }

        viewModel.existingKamar.observe(viewLifecycleOwner) { kost ->
            kost?.let {
                binding.etTitle.setText(it.title)
                binding.etAddress.setText(it.address)
                binding.etPrice.setText(it.price.toString())
                binding.etSize.setText(it.size.toString())
                binding.etDescription.setText(it.description)
                when (it.type) {
                    "putra" -> binding.rbPutra.isChecked = true
                    "putri" -> binding.rbPutri.isChecked = true
                    else -> binding.rbCampur.isChecked = true
                }
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
