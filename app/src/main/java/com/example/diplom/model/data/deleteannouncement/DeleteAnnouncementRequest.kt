package com.example.diplom.model.data.deleteannouncement

import com.example.diplom.model.data.base.ServerRequest
import kotlinx.serialization.Serializable

@Serializable
data class DeleteAnnouncementRequest(
    val id: Int,
) : ServerRequest
