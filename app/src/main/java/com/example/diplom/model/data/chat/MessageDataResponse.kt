package com.example.diplom.model.data.chat

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MessageDataResponse(
    val text: String,
    @SerialName("send_date") val date: String,
    val sender: Int,
)