package com.kostku.app.ui.chat

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class ChatDetailFragmentArgs(
  public val kostId: String,
  public val ownerId: String,
  public val roomId: String = "",
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("kostId", this.kostId)
    result.putString("ownerId", this.ownerId)
    result.putString("roomId", this.roomId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("kostId", this.kostId)
    result.set("ownerId", this.ownerId)
    result.set("roomId", this.roomId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): ChatDetailFragmentArgs {
      bundle.setClassLoader(ChatDetailFragmentArgs::class.java.classLoader)
      val __kostId : String?
      if (bundle.containsKey("kostId")) {
        __kostId = bundle.getString("kostId")
        if (__kostId == null) {
          throw IllegalArgumentException("Argument \"kostId\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"kostId\" is missing and does not have an android:defaultValue")
      }
      val __ownerId : String?
      if (bundle.containsKey("ownerId")) {
        __ownerId = bundle.getString("ownerId")
        if (__ownerId == null) {
          throw IllegalArgumentException("Argument \"ownerId\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"ownerId\" is missing and does not have an android:defaultValue")
      }
      val __roomId : String?
      if (bundle.containsKey("roomId")) {
        __roomId = bundle.getString("roomId")
        if (__roomId == null) {
          throw IllegalArgumentException("Argument \"roomId\" is marked as non-null but was passed a null value.")
        }
      } else {
        __roomId = ""
      }
      return ChatDetailFragmentArgs(__kostId, __ownerId, __roomId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): ChatDetailFragmentArgs {
      val __kostId : String?
      if (savedStateHandle.contains("kostId")) {
        __kostId = savedStateHandle["kostId"]
        if (__kostId == null) {
          throw IllegalArgumentException("Argument \"kostId\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"kostId\" is missing and does not have an android:defaultValue")
      }
      val __ownerId : String?
      if (savedStateHandle.contains("ownerId")) {
        __ownerId = savedStateHandle["ownerId"]
        if (__ownerId == null) {
          throw IllegalArgumentException("Argument \"ownerId\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"ownerId\" is missing and does not have an android:defaultValue")
      }
      val __roomId : String?
      if (savedStateHandle.contains("roomId")) {
        __roomId = savedStateHandle["roomId"]
        if (__roomId == null) {
          throw IllegalArgumentException("Argument \"roomId\" is marked as non-null but was passed a null value")
        }
      } else {
        __roomId = ""
      }
      return ChatDetailFragmentArgs(__kostId, __ownerId, __roomId)
    }
  }
}
