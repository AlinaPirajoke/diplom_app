package com.example.diplom.viewmodel.state

import com.example.diplom.model.data.user.UserResponse
import com.example.diplom.viewmodel.data.AnnouncementCardData
import com.example.diplom.viewmodel.data.testUserAvatarUrl
import com.example.diplom.viewmodel.data.testUserMail
import com.example.diplom.viewmodel.data.testUserName
import com.example.diplom.viewmodel.data.toAnnouncementCardData

data class ProfileUIState(
    val avatarUrl: String = "",
    val name: String = "",
    val mail: String = "",
    val announcements: List<AnnouncementCardData> = listOf(),
    val isCurrentUser: Boolean = false
) {
    companion object {
        val testValues = ProfileUIState(
            avatarUrl = testUserAvatarUrl,
            name = testUserName,
            mail = testUserMail,
            announcements = listOf(
                AnnouncementCardData.testValues,
                AnnouncementCardData.testValues,
                AnnouncementCardData.testValues
            )
        )
    }
}

fun UserResponse.toProfileUIState() = ProfileUIState(
    avatarUrl = pictureUrl,
    name = name,
    mail = mail,
    announcements = announcements.map {
        it.toAnnouncementCardData()
    }
)