package com.kostku.app.ui.pemilik.inbox

import android.os.Bundle
import androidx.navigation.NavDirections
import com.kostku.app.R
import kotlin.Int
import kotlin.String

public class InboxPemilikFragmentDirections private constructor() {
  private data class ActionInboxToChat(
    public val kostId: String = "",
    public val ownerId: String = "",
    public val roomId: String = "",
  ) : NavDirections {
    public override val actionId: Int = R.id.action_inbox_to_chat

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("kostId", this.kostId)
        result.putString("ownerId", this.ownerId)
        result.putString("roomId", this.roomId)
        return result
      }
  }

  public companion object {
    public fun actionInboxToChat(
      kostId: String = "",
      ownerId: String = "",
      roomId: String = "",
    ): NavDirections = ActionInboxToChat(kostId, ownerId, roomId)
  }
}
