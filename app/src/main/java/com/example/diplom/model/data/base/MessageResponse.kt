package com.example.diplom.model.data.base

import kotlinx.serialization.Serializable

@Serializable
data class MessageResponse(
    val message: String
) : ServerResponse