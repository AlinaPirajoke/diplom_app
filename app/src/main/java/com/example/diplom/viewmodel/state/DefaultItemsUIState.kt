package com.example.diplom.viewmodel.state

import com.example.diplom.viewmodel.data.AnnouncementCardData
import com.example.diplom.viewmodel.data.ItemsType
import com.example.diplom.viewmodel.data.Settings

data class DefaultItemsUIState (
    val items: List<AnnouncementCardData> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val settings: Settings = Settings(),
    val searchQuery: String = "",
    val showSearchSettings: Boolean = false,
    val showLocationPopup: Boolean = false,
) {
    companion object {
        val testValues = DefaultItemsUIState(
            items = listOf(AnnouncementCardData.testValues, AnnouncementCardData.testValues, AnnouncementCardData.testValues)
        )
    }
}
