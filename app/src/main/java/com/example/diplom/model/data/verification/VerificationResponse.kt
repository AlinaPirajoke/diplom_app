package com.example.diplom.model.data.verification

import com.example.diplom.model.data.base.ServerResponse
import kotlinx.serialization.Serializable

@Serializable
class VerificationResponse(
    val message: String,
) : ServerResponse
