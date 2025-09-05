package com.example.diplom.model.data.announcement

import com.example.diplom.model.data.base.ServerResponse
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AnnouncementResponse(
    val id: Int,
    val title: String,
    val description: String,
    val tag: String,
    val address: String,
    val latitude: Double,
    val longitude: Double,
    val reward: Int?,
    val type: String,
    val chat: Int?,
    val creator: Int,
    @SerialName("image_url") val pictureUrl: String,
    @SerialName("selected_date") val date: String,
    @SerialName("user_name") val userName: String,
    @SerialName("user_picture") val userAvatarUrl: String,
    @SerialName("can_delete") val canDelete: Boolean,
) : ServerResponse

