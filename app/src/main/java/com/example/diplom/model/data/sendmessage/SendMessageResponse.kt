package com.example.diplom.model.data.sendmessage

import com.example.diplom.model.data.base.ServerResponse
import com.example.diplom.model.data.chat.MessageDataResponse
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class SendMessageResponse(
    val messages: List<MessageDataResponse>,
): ServerResponse
