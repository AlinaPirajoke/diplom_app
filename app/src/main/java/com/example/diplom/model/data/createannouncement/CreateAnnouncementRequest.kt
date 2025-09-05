package com.example.diplom.model.data.createannouncement

import com.example.diplom.model.data.base.ServerRequest
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreateAnnouncementRequest(
    val title: String,
    val description: String,
    val tag: String,
    val type: String,
    val address: String,
    val latitude: Double,
    val longitude: Double,
    val reward: Int?,
    val imageBase64: String,
    val imageName: String,
    @SerialName("selected_date") val date: String,
) : ServerRequest
