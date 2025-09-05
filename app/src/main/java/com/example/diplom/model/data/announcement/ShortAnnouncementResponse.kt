package com.example.diplom.model.data.announcement

import com.example.diplom.model.data.base.ServerResponse
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ShortAnnouncementResponse(
    val id: Int,
    val title: String,
    val tag: String,
    val address: String,
    @SerialName("image_url") val pictureUrl: String,
    @SerialName("selected_date") val date: String,
    @SerialName("user_name") val userName: String,
    @SerialName("user_picture") val userAvatarUrl: String,
) : ServerResponse
