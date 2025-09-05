package com.example.diplom.model.data.createchat

import com.example.diplom.model.data.base.ServerResponse
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class CreateChatResponse(
    @SerialName("id")
    val chat: Int,
): ServerResponse
