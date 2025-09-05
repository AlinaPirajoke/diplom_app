package com.example.diplom.viewmodel.data

data class Settings(
    val type: ItemsType? = null,
    val tag: AnnouncementTag? = null,
    val location: Coordinates? = null,
    val date: Long = 0,
    val dateString: String = ""
)
