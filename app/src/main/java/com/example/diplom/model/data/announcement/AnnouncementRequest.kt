package com.example.diplom.model.data.announcement

import com.example.diplom.model.data.base.ServerRequest
import kotlinx.serialization.Serializable

@Serializable
data class AnnouncementRequest(
    val id: Int,
) : ServerRequest
