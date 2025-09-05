package com.example.diplom.model.data.notifyme

import com.example.diplom.model.data.base.ServerResponse
import kotlinx.serialization.Serializable

@Serializable
class NotifyMeResponse(
    val message: String,
) : ServerResponse
