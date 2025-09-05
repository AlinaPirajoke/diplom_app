package com.example.diplom.viewmodel.state

import com.example.diplom.model.data.chats.ChatsResponse
import com.example.diplom.viewmodel.data.ShortChatData
import com.example.diplom.viewmodel.data.toShortChatData

data class ChatsUIState(
    val chats: List<ShortChatData> = emptyList()
){
    companion object {
        val testValues = ChatsUIState(listOf(ShortChatData.testValues, ShortChatData.testValues, ShortChatData.testValues))
    }
}

fun ChatsResponse.toChatsUIState() = ChatsUIState(
    chats = chats.map { it.toShortChatData() }
)
