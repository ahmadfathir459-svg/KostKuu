package com.kostku.app.ui.chat

import android.os.Bundle
import androidx.navigation.NavDirections
import com.kostku.app.R
import kotlin.Int
import kotlin.String

public class ChatListFragmentDirections private constructor() {
  private data class ActionChatListToChatDetail(
    public val kostId: String,
    public val ownerId: String,
    public val roomId: String = "",
  ) : NavDirections {
    public override val actionId: Int = R.id.action_chatList_to_chatDetail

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
    public fun actionChatListToChatDetail(
      kostId: String,
      ownerId: String,
      roomId: String = "",
    ): NavDirections = ActionChatListToChatDetail(kostId, ownerId, roomId)
  }
}
