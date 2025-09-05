package com.example.diplom.model.data.sendfcm

import com.example.diplom.model.data.base.ServerRequest
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class UpdateFcmRequest(
    @SerialName("fcm_token") val fcm: String
) : ServerRequest
