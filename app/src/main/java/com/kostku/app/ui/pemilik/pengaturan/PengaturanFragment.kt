package com.kostku.app.ui.pemilik.pengaturan

import android.content.Intent
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.kostku.app.databinding.FragmentPengaturanBinding
import com.kostku.app.ui.auth.AuthActivity
import com.kostku.app.util.SessionManager
import com.kostku.app.util.toast
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class PengaturanFragment : Fragment() {
    private var _b: FragmentPengaturanBinding? = null
    private val b get() = _b!!

    @Inject lateinit var sessionManager: SessionManager

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentPengaturanBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        b.tvNameHeader.text = sessionManager.getUserName() ?: "Pemilik"
        b.tvEmailHeader.text = sessionManager.getUserEmail() ?: ""

        b.menuEditProfil.setOnClickListener { toast("Edit Profil Pemilik") }
        b.menuInfoKos.setOnClickListener { toast("Informasi Kost") }
        b.menuNotifSetting.setOnClickListener { toast("Pengaturan Notifikasi") }
        b.menuVerifikasi.setOnClickListener { toast("Verifikasi Akun") }
        b.menuBantuan.setOnClickListener { toast("Pusat Bantuan & FAQ") }
        b.menuKebijakan.setOnClickListener { toast("Kebijakan Privasi") }
        b.menuTentang.setOnClickListener { toast("KostKu v2.0 — Platform Manajemen Kost Terbaik") }

        b.switchNotifChat.setOnCheckedChangeListener { _, checked ->
            toast(if (checked) "Notifikasi pesan diaktifkan" else "Notifikasi pesan dinonaktifkan")
        }
        b.switchNotifTagihan.setOnCheckedChangeListener { _, checked ->
            toast(if (checked) "Notifikasi tagihan diaktifkan" else "Notifikasi tagihan dinonaktifkan")
        }
        b.switchNotifSurvei.setOnCheckedChangeListener { _, checked ->
            toast(if (checked) "Notifikasi survei diaktifkan" else "Notifikasi survei dinonaktifkan")
        }

        b.btnLogout.setOnClickListener {
            androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setTitle("Keluar")
                .setMessage("Yakin ingin keluar dari akun pemilik?")
                .setPositiveButton("Ya, Keluar") { _, _ ->
                    lifecycleScope.launch {
                        sessionManager.clearSession()
                        startActivity(Intent(requireContext(), AuthActivity::class.java).apply {
                            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        })
                    }
                }
                .setNegativeButton("Batal", null).show()
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
