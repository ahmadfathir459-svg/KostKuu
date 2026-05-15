package com.kostku.app.ui.search

import android.os.Bundle
import androidx.navigation.NavDirections
import com.kostku.app.R
import kotlin.Int
import kotlin.String

public class SearchFragmentDirections private constructor() {
  private data class ActionSearchToKostDetail(
    public val kostId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_search_to_kostDetail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("kostId", this.kostId)
        return result
      }
  }

  public companion object {
    public fun actionSearchToKostDetail(kostId: String): NavDirections =
        ActionSearchToKostDetail(kostId)
  }
}
