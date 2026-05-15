package com.kostku.app.ui.detail

import android.os.Bundle
import androidx.navigation.NavDirections
import com.kostku.app.R
import kotlin.Int
import kotlin.String

public class KostDetailFragmentDirections private constructor() {
  private data class ActionDetailToChat(
    public val kostId: String,
    public val ownerId: String,
    public val roomId: String = "",
  ) : NavDirections {
    public override val actionId: Int = R.id.action_detail_to_chat

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("kostId", this.kostId)
        result.putString("ownerId", this.ownerId)
        result.putString("roomId", this.roomId)
        return result
      }
  }

  private data class ActionDetailToBooking(
    public val kostId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_detail_to_booking

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("kostId", this.kostId)
        return result
      }
  }

  private data class ActionDetailToDetail(
    public val kostId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_detail_to_detail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("kostId", this.kostId)
        return result
      }
  }

  public companion object {
    public fun actionDetailToChat(
      kostId: String,
      ownerId: String,
      roomId: String = "",
    ): NavDirections = ActionDetailToChat(kostId, ownerId, roomId)

    public fun actionDetailToBooking(kostId: String): NavDirections = ActionDetailToBooking(kostId)

    public fun actionDetailToDetail(kostId: String): NavDirections = ActionDetailToDetail(kostId)
  }
}
