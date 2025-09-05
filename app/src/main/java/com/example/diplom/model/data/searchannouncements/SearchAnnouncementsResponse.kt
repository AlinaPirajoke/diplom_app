package com.example.diplom.model.data.searchannouncements

import com.example.diplom.model.data.announcement.ShortAnnouncementResponse
import com.example.diplom.model.data.base.ServerResponse
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class SearchAnnouncementsResponse(
    val announcements: List<ShortAnnouncementResponse>,
): ServerResponse