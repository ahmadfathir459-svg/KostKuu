package com.kostku.app.ui.detail

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class KostDetailFragmentArgs(
  public val kostId: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("kostId", this.kostId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("kostId", this.kostId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): KostDetailFragmentArgs {
      bundle.setClassLoader(KostDetailFragmentArgs::class.java.classLoader)
      val __kostId : String?
      if (bundle.containsKey("kostId")) {
        __kostId = bundle.getString("kostId")
        if (__kostId == null) {
          throw IllegalArgumentException("Argument \"kostId\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"kostId\" is missing and does not have an android:defaultValue")
      }
      return KostDetailFragmentArgs(__kostId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): KostDetailFragmentArgs {
      val __kostId : String?
      if (savedStateHandle.contains("kostId")) {
        __kostId = savedStateHandle["kostId"]
        if (__kostId == null) {
          throw IllegalArgumentException("Argument \"kostId\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"kostId\" is missing and does not have an android:defaultValue")
      }
      return KostDetailFragmentArgs(__kostId)
    }
  }
}
