package com.example.diplom.model.data.chats

import com.example.diplom.model.data.base.ServerRequest
import kotlinx.serialization.Serializable

@Serializable
data class ChatsRequest(
    val favAnime: String = "houseki no kuni"
): ServerRequest