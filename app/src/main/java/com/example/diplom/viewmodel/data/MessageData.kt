package com.example.diplom.viewmodel.data

import com.example.diplom.model.data.chat.MessageDataResponse

data class MessageData(
    val isUserSender: Boolean,
    val text: String,
    val date: String,
){
    companion object {
        val testValues = MessageData(isUserSender = true, text = "Привет!", date = "14-04-2025")
    }
}

fun MessageDataResponse.toMessageData(interlocutorId: Int) = MessageData(
    isUserSender = sender != interlocutorId,
    text = text,
    date = date
)
