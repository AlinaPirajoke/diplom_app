package com.example.diplom.model.data.user

import com.example.diplom.model.data.base.ServerRequest
import kotlinx.serialization.Serializable

@Serializable
data class UserRequest(
    val id: Int,
) : ServerRequest
