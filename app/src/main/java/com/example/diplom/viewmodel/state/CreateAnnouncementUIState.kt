package com.example.diplom.viewmodel.state

import android.net.Uri
import com.example.diplom.viewmodel.data.AnnouncementTag
import com.example.diplom.viewmodel.data.Coordinates
import com.example.diplom.viewmodel.data.ItemsType

data class CreateAnnouncementUIState(
    val title: String = "",
    val description: String = "",
    val date: Long? = null,
    val dateString: String = "",
    val location: Coordinates? = null,
    val reward: Int? = null,
    val image: Uri = Uri.EMPTY,
    val mode: ItemsType = ItemsType.None,
    val tag: AnnouncementTag? = null,
    val showLocationPopup: Boolean = false,
) {

    val isValid =
        title.isNotBlank() &&
                description.isNotBlank() &&
                dateString.isNotBlank() &&
                image != Uri.EMPTY &&
                tag != null &&
                mode !is ItemsType.None &&
                location?.address?.isNotBlank() == true

    companion object {
        val testValues = CreateAnnouncementUIState()
    }
}
