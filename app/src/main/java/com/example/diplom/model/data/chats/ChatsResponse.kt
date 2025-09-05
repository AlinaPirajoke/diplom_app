package com.example.diplom.model.data.chats

import com.example.diplom.model.data.base.ServerResponse
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class ChatsResponse(
    val chats: List<ChatCardDataResponse>,
) : ServerResponse {

    @Serializable
    data class ChatCardDataResponse(
        val id: Int,
        @SerialName("last_message") val message: String?,
        @SerialName("last_date") val date: String?,
        val name: String,
        @SerialName("picture_url") val pictureUrl: String,
    )
}
