package com.example.diplom.viewmodel.data

import com.example.diplom.model.data.chats.ChatsResponse

data class ShortChatData(
    val id: Int,
    val picture: String,
    val title: String,
    val lastMessage: String,
    val date: String,
){
    companion object {
        val testValues = ShortChatData(
            id = 123,
            picture = testInterlocutorAvatarUrl,
            title = testInterlocutorName,
            lastMessage = "Привет!",
            date = "14-04-2025"
        )
    }
}

fun ChatsResponse.ChatCardDataResponse.toShortChatData() = ShortChatData(
    id = id,
    picture = pictureUrl,
    title = name,
    lastMessage = message ?: "",
    date = date ?: ""
)

