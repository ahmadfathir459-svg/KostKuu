package com.kostku.app.ui.booking

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.kostku.app.databinding.FragmentBookingBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint
import java.util.Calendar

@AndroidEntryPoint
class BookingFragment : Fragment() {

    private var _binding: FragmentBookingBinding? = null
    private val binding get() = _binding!!
    private val viewModel: BookingViewModel by viewModels()
    private val args: BookingFragmentArgs by navArgs()

    private var selectedDate = ""
    private var selectedTime = ""

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentBookingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        binding.btnBack.setOnClickListener { findNavController().popBackStack() }

        // Date picker
        binding.btnPickDate.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    selectedDate = "$year-${(month + 1).toString().padStart(2, '0')}-${day.toString().padStart(2, '0')}"
                    binding.tvSelectedDate.text = "$day/${month + 1}/$year"
                    binding.tvSelectedDate.setTextColor(requireContext().getColor(com.kostku.app.R.color.text_primary))
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).also {
                it.datePicker.minDate = System.currentTimeMillis() + 86400000 // tomorrow
            }.show()
        }

        // Time chips
        val timeChips = listOf(
            binding.chip9 to "09:00",
            binding.chip10 to "10:00",
            binding.chip11 to "11:00",
            binding.chip13 to "13:00",
            binding.chip14 to "14:00",
            binding.chip15 to "15:00",
            binding.chip16 to "16:00"
        )
        timeChips.forEach { (chip, time) ->
            chip.setOnClickListener {
                timeChips.forEach { (c, _) -> c.isChecked = false }
                chip.isChecked = true
                selectedTime = time
            }
        }

        // Submit
        binding.btnJadwalkan.setOnClickListener {
            val notes = binding.etNotes.text.toString()
            when {
                selectedDate.isEmpty() -> toast("Pilih tanggal survei terlebih dahulu")
                selectedTime.isEmpty() -> toast("Pilih jam survei terlebih dahulu")
                else -> viewModel.createBooking(args.kostId, selectedDate, selectedTime, notes)
            }
        }
    }

    private fun observeViewModel() {
        viewModel.bookingState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.btnJadwalkan.isEnabled = false
                    binding.progressBar.visible()
                }
                is Resource.Success -> {
                    binding.btnJadwalkan.isEnabled = true
                    binding.progressBar.gone()
                    toast("✅ Jadwal survei berhasil dibuat! Tunggu konfirmasi pemilik.")
                    findNavController().popBackStack()
                }
                is Resource.Error -> {
                    binding.btnJadwalkan.isEnabled = true
                    binding.progressBar.gone()
                    toast(resource.message)
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
