package com.kostku.app.ui.home

import android.os.Bundle
import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.kostku.app.R
import kotlin.Int
import kotlin.String

public class HomeFragmentDirections private constructor() {
  private data class ActionHomeToKostDetail(
    public val kostId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_home_to_kostDetail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("kostId", this.kostId)
        return result
      }
  }

  public companion object {
    public fun actionHomeToSearch(): NavDirections =
        ActionOnlyNavDirections(R.id.action_home_to_search)

    public fun actionHomeToKostDetail(kostId: String): NavDirections =
        ActionHomeToKostDetail(kostId)

    public fun actionHomeToNotification(): NavDirections =
        ActionOnlyNavDirections(R.id.action_home_to_notification)
  }
}
