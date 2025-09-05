package com.example.diplom.model.data.sendmessage

import com.example.diplom.model.data.base.ServerRequest
import kotlinx.serialization.Serializable

@Serializable
data class SendMessageRequest(
    val text: String,
    val chat: Int
): ServerRequest