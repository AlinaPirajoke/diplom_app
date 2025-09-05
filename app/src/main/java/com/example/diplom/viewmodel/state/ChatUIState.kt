package com.example.diplom.viewmodel.state

import com.example.diplom.model.data.chat.ChatResponse
import com.example.diplom.viewmodel.data.MessageData
import com.example.diplom.viewmodel.data.testInterlocutorAvatarUrl
import com.example.diplom.viewmodel.data.testInterlocutorName
import com.example.diplom.viewmodel.data.toMessageData

data class ChatUIState(
    val interlocutorName: String = "",
    val interlocutorAvatarUrl: String = "",
    val messages: List<MessageData> = emptyList(),
    val textFieldValue: String = "",
    val showNavigationPopup: Boolean = false
) {
    companion object {
        val testValues = ChatUIState(
            interlocutorName = testInterlocutorName,
            interlocutorAvatarUrl = testInterlocutorAvatarUrl,
            messages = listOf(
                MessageData.testValues,
                MessageData.testValues.copy(isUserSender = false)
            ),
        )
    }
}

fun ChatResponse.toChatUIState() = ChatUIState(
    interlocutorName = name,
    interlocutorAvatarUrl = picture,
    messages = messages.map { it.toMessageData(interlocutorId) }
)
