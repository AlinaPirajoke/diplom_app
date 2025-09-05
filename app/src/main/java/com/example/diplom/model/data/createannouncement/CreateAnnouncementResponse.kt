package com.example.diplom.model.data.createannouncement

import com.example.diplom.model.data.base.ServerResponse
import kotlinx.serialization.Serializable

@Serializable
data class CreateAnnouncementResponse(
    val id: Int? = null,
): ServerResponse
