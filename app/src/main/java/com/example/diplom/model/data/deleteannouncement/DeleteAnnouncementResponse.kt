package com.example.diplom.model.data.deleteannouncement

import com.example.diplom.model.data.base.ServerResponse
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DeleteAnnouncementResponse(
    val message: String
) : ServerResponse

