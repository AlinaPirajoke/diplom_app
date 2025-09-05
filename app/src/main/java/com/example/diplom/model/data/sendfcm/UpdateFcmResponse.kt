package com.example.diplom.model.data.sendfcm

import com.example.diplom.model.data.base.ServerResponse
import kotlinx.serialization.Serializable

@Serializable
class UpdateFcmResponse(
    val message: String,
) : ServerResponse
