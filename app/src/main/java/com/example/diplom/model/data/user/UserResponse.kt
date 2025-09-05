package com.example.diplom.model.data.user

import com.example.diplom.model.data.announcement.ShortAnnouncementResponse
import com.example.diplom.model.data.base.ServerResponse
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserResponse(
    val name: String,
    val mail: String,
    val announcements: List<ShortAnnouncementResponse>,
    @SerialName("picture_url") val pictureUrl: String,
) : ServerResponse

