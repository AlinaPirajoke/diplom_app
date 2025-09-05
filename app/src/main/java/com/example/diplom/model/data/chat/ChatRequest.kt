package com.example.diplom.model.data.chat

import com.example.diplom.model.data.base.ServerRequest
import kotlinx.serialization.Serializable

@Serializable
data class ChatRequest(
    val id: Int,
): ServerRequest