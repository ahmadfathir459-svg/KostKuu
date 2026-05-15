package com.kostku.app.ui.pemilik.kelola

import android.os.Bundle
import androidx.navigation.NavDirections
import com.kostku.app.R
import kotlin.Int
import kotlin.String

public class KelolaKamarFragmentDirections private constructor() {
  private data class ActionKelolaToForm(
    public val kamarId: String = "",
  ) : NavDirections {
    public override val actionId: Int = R.id.action_kelola_to_form

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("kamarId", this.kamarId)
        return result
      }
  }

  public companion object {
    public fun actionKelolaToForm(kamarId: String = ""): NavDirections = ActionKelolaToForm(kamarId)
  }
}
