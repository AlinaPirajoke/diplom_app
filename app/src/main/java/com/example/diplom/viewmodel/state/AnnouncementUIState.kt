package com.example.diplom.viewmodel.state

import com.example.diplom.model.data.announcement.AnnouncementResponse
import com.example.diplom.viewmodel.data.ItemsType
import com.example.diplom.viewmodel.data.testAnnouncementPictureUrl
import com.example.diplom.viewmodel.data.testInterlocutorName
import com.example.diplom.viewmodel.data.toItemsType

data class AnnouncementUIState(
    val canDelete: Boolean = false,
    val title: String = "",
    val description: String = "",
    val date: String = "",
    val address: String = "",
    val pictureUrl: String = "",
    val creatorName: String = "",
    val type: ItemsType = ItemsType.None,
    val creatorAvatarUrl: String = "",
    val reward: Int? = null,
    val isCurrentUserCreator: Boolean = false
){
    companion object {
        val testValues = AnnouncementUIState(
            canDelete = true,
            title = "Кольцо",
            description = "Потерялось кольцо, помогите найти. Потерялось кольцо, помогите найти. Потерялось кольцо, помогите найти. Потерялось кольцо, помогите найти. Потерялось кольцо, помогите найти. Потерялось кольцо, помогите найти. Потерялось кольцо, помогите найти.",
            date = "12-04-2025",
            address = "Севастополь",
            pictureUrl = testAnnouncementPictureUrl,
            creatorName = testInterlocutorName,
            creatorAvatarUrl = testInterlocutorName
        )
    }
}

fun AnnouncementResponse.toAnnouncementUIState(currentUserId: Int?) = AnnouncementUIState(
    canDelete = canDelete,
    title = title,
    description = description,
    date = date,
    address = address,
    pictureUrl = pictureUrl,
    creatorName = userName,
    creatorAvatarUrl = userAvatarUrl,
    reward = reward,
    type = type.toItemsType(),
    isCurrentUserCreator = creator == currentUserId
)
