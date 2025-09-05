package com.example.diplom.model.data.auth

import com.example.diplom.model.data.base.ServerRequest
import kotlinx.serialization.Serializable

@Serializable
data class AuthenticationRequest(
    val mail: String,
    val pass: String
): ServerRequest