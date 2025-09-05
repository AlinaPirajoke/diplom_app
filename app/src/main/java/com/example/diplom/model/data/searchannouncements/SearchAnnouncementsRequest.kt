package com.example.diplom.model.data.searchannouncements

import com.example.diplom.model.data.base.ServerRequest
import kotlinx.serialization.Serializable

@Serializable
data class
SearchAnnouncementsRequest(
    val query: String?,
    val tag: String?,
    val type: String?,
    val latitude: Double?,
    val longitude: Double?,
): ServerRequest