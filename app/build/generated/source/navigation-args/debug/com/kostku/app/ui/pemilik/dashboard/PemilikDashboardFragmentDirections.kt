package com.kostku.app.ui.pemilik.dashboard

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.kostku.app.R

public class PemilikDashboardFragmentDirections private constructor() {
  public companion object {
    public fun actionDashboardToKelola(): NavDirections =
        ActionOnlyNavDirections(R.id.action_dashboard_to_kelola)

    public fun actionDashboardToPenyewa(): NavDirections =
        ActionOnlyNavDirections(R.id.action_dashboard_to_penyewa)

    public fun actionDashboardToPembayaran(): NavDirections =
        ActionOnlyNavDirections(R.id.action_dashboard_to_pembayaran)

    public fun actionDashboardToInbox(): NavDirections =
        ActionOnlyNavDirections(R.id.action_dashboard_to_inbox)

    public fun actionDashboardToUlasan(): NavDirections =
        ActionOnlyNavDirections(R.id.action_dashboard_to_ulasan)

    public fun actionDashboardToPengaturan(): NavDirections =
        ActionOnlyNavDirections(R.id.action_dashboard_to_pengaturan)
  }
}
