package com.kostku.app.ui.pemilik.kelola

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class KamarFormFragmentArgs(
  public val kamarId: String = "",
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("kamarId", this.kamarId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("kamarId", this.kamarId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): KamarFormFragmentArgs {
      bundle.setClassLoader(KamarFormFragmentArgs::class.java.classLoader)
      val __kamarId : String?
      if (bundle.containsKey("kamarId")) {
        __kamarId = bundle.getString("kamarId")
        if (__kamarId == null) {
          throw IllegalArgumentException("Argument \"kamarId\" is marked as non-null but was passed a null value.")
        }
      } else {
        __kamarId = ""
      }
      return KamarFormFragmentArgs(__kamarId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): KamarFormFragmentArgs {
      val __kamarId : String?
      if (savedStateHandle.contains("kamarId")) {
        __kamarId = savedStateHandle["kamarId"]
        if (__kamarId == null) {
          throw IllegalArgumentException("Argument \"kamarId\" is marked as non-null but was passed a null value")
        }
      } else {
        __kamarId = ""
      }
      return KamarFormFragmentArgs(__kamarId)
    }
  }
}
