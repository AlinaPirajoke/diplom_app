package com.example.diplom.viewmodel.data

import com.example.diplom.model.data.announcement.ShortAnnouncementResponse

data class AnnouncementCardData (
    val id: Int,
    val title: String,
    val date: String,
    val location: String,
    val imageUrl : String,
) {
    companion object {
        val testValues = AnnouncementCardData(
            id = 123,
            title = "Кольцо",
            date = "12-04-2025",
            location = "Севастополь ул. Вакуленчука д.23",
            imageUrl = testAnnouncementPictureUrl
        )
    }
}

fun ShortAnnouncementResponse.toAnnouncementCardData() = AnnouncementCardData(
    id = id,
    title = title,
    date = date,
    location = address,
    imageUrl = pictureUrl
)
