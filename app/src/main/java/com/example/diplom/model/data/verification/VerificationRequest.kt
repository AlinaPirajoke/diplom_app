package com.example.diplom.model.data.verification

import com.example.diplom.model.data.base.ServerRequest
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VerificationRequest(
    @SerialName("verification_code")
    val code: String,
    val id: Int
) : ServerRequest