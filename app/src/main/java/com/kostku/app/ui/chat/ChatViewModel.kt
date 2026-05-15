package com.kostku.app.ui.chat

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kostku.app.data.model.ChatMessage
import com.kostku.app.data.model.ChatRoom
import com.kostku.app.data.model.SendMessageRequest
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.util.Resource
import com.kostku.app.util.SessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import io.socket.client.IO
import io.socket.client.Socket
import kotlinx.coroutines.launch
import org.json.JSONObject
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val api: KostKuApi,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _messages = MutableLiveData<Resource<List<ChatMessage>>>()
    val messages: LiveData<Resource<List<ChatMessage>>> = _messages

    private val _chatRoom = MutableLiveData<ChatRoom?>()
    val chatRoom: LiveData<ChatRoom?> = _chatRoom

    private val _isTyping = MutableLiveData<Boolean>(false)
    val isTyping: LiveData<Boolean> = _isTyping

    val myUserId: String get() = sessionManager.getUserId() ?: ""

    private var roomId: String = ""
    private var socket: Socket? = null
    private val messagesList = mutableListOf<ChatMessage>()

    fun initChat(kostId: String, ownerId: String, existingRoomId: String) {
        if (existingRoomId.isNotEmpty()) {
            roomId = existingRoomId
            loadMessages()
            connectSocket()
        } else {
            viewModelScope.launch {
                try {
                    val response = api.startChat(mapOf(
                        "kost_id" to kostId,
                        "owner_id" to ownerId
                    ))
                    if (response.isSuccessful) {
                        val room = response.body()?.data
                        room?.let {
                            roomId = it.id
                            _chatRoom.value = it
                            loadMessages()
                            connectSocket()
                        }
                    }
                } catch (_: Exception) {}
            }
        }
    }

    private fun loadMessages() {
        viewModelScope.launch {
            _messages.value = Resource.Loading()
            try {
                val response = api.getMessages(roomId)
                if (response.isSuccessful) {
                    val msgs = response.body()?.data ?: emptyList()
                    messagesList.clear()
                    messagesList.addAll(msgs)
                    _messages.value = Resource.Success(messagesList.toList())
                    api.markAsRead(roomId)
                } else {
                    _messages.value = Resource.Error("Gagal memuat pesan")
                }
            } catch (e: Exception) {
                _messages.value = Resource.Error("Tidak ada koneksi")
            }
        }
    }

    private fun connectSocket() {
        try {
            val opts = IO.Options().apply {
                auth = mapOf("token" to sessionManager.getToken())
            }
            socket = IO.socket("wss://api.kostku.com", opts)
            socket?.let { s ->
                s.on(Socket.EVENT_CONNECT) {
                    s.emit("join_room", JSONObject().put("room_id", roomId))
                }
                s.on("new_message") { args ->
                    val data = args[0] as JSONObject
                    // Parse incoming message and add to list
                    // In production: parse JSON to ChatMessage model
                    viewModelScope.launch {
                        loadMessages() // Reload messages on new message
                    }
                }
                s.on("typing") {
                    _isTyping.postValue(true)
                    android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
                        _isTyping.postValue(false)
                    }, 2000)
                }
                s.connect()
            }
        } catch (_: Exception) {}
    }

    fun sendMessage(content: String) {
        viewModelScope.launch {
            try {
                val response = api.sendMessage(
                    SendMessageRequest(roomId = roomId, content = content)
                )
                if (response.isSuccessful) {
                    response.body()?.data?.let { msg ->
                        messagesList.add(msg)
                        _messages.value = Resource.Success(messagesList.toList())
                    }
                }
            } catch (_: Exception) {}
        }
    }

    fun sendLocation() {
        viewModelScope.launch {
            try {
                val response = api.sendMessage(
                    SendMessageRequest(
                        roomId = roomId,
                        content = "https://maps.kostku.com/loc/${myUserId}",
                        type = "location"
                    )
                )
                if (response.isSuccessful) {
                    response.body()?.data?.let { msg ->
                        messagesList.add(msg)
                        _messages.value = Resource.Success(messagesList.toList())
                    }
                }
            } catch (_: Exception) {}
        }
    }

    fun disconnect() {
        socket?.emit("leave_room", JSONObject().put("room_id", roomId))
        socket?.disconnect()
        socket = null
    }

    override fun onCleared() {
        super.onCleared()
        disconnect()
    }
}
