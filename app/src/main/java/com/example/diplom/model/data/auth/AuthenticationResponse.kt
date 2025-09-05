package com.example.diplom.model.data.auth

import com.example.diplom.model.data.base.ServerResponse
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class AuthenticationResponse(
    val id: Int,
    val token: String,
    @SerialName("is_verified") val verified: Int,
): ServerResponse