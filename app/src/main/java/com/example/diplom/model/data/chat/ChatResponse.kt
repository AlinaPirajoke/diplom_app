package com.example.diplom.model.data.chat

import com.example.diplom.model.data.base.ServerResponse
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class ChatResponse(
    val messages: List<MessageDataResponse>,
    @SerialName("interlocutor_id") val interlocutorId: Int,
    val name: String,
    val picture: String,
    val announcement: Int,
): ServerResponse
