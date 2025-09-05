package com.example.diplom.model.data.createchat

import com.example.diplom.model.data.base.ServerRequest
import kotlinx.serialization.Serializable

@Serializable
data class CreateChatRequest(
    val announcement: Int,
): ServerRequest