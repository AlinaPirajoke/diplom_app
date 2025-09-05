package com.example.diplom.model.data.notifyme

import com.example.diplom.model.data.base.ServerRequest
import kotlinx.serialization.Serializable

@Serializable
class NotifyMeRequest(
    val favAnime: String = "mushoku tensei"
) : ServerRequest
