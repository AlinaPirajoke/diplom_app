package com.example.diplom.viewmodel

import com.example.diplom.model.BackConnectionMaster
import com.example.diplom.model.utils.AddressFinder
import com.example.diplom.model.utils.InternalNotificationManager
import com.example.diplom.model.utils.InternalNotificationManager.showError
import com.example.diplom.navigation.Route
import com.example.diplom.viewmodel.data.AnnouncementCardData
import com.example.diplom.viewmodel.data.Coordinates
import com.example.diplom.viewmodel.data.ItemsType
import com.example.diplom.viewmodel.data.Settings
import com.example.diplom.viewmodel.data.toAnnouncementCardData
import com.example.diplom.viewmodel.state.DefaultItemsUIState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject
import kotlin.getValue

private const val NOTIFY_DEBUG_CODE = "\$Феррис"

open class DefaultItemsViewModel(val back: BackConnectionMaster) : BaseViewModel() {

    private val _state = MutableStateFlow(DefaultItemsUIState())
    open val state: StateFlow<DefaultItemsUIState> = _state.asStateFlow()

    fun onQueryChange(query: String) {
        _state.update { state ->
            state.copy(searchQuery = query)
        }
    }

    fun onSettingsChange(newSettings: Settings) {
        _state.update { state ->
            state.copy(settings = newSettings)
        }
    }

    fun showLocationPopup() {
        _state.update { state ->
            state.copy(showLocationPopup = true)
        }
    }

    fun hideLocationPopup() {
        _state.update { state ->
            state.copy(showLocationPopup = false)
        }
    }

    fun selectLocation(coordinates: Pair<Double, Double>) {
        val updateLocation = { location: String ->
            onSettingsChange(
                state.value.settings.copy(
                    location = Coordinates(
                        coordinates.first,
                        coordinates.second,
                        location
                    )
                )
            )
        }

        AddressFinder.findAddressByCoordinates(
            coordinates.first,
            coordinates.second,
            onError = {
                updateLocation(it)
            },
            onSuccess = {
                updateLocation(it)
            }
        )
    }

    fun onAnnouncementClick(id: Int) {
        navigate(Route.RouteWithIntArgument.AnnouncementScreen(id).toRoute())
    }

    fun openSearchSettings() {
        _state.update { state ->
            state.copy(showSearchSettings = true)
        }
    }

    fun closeSearchSettings() {
        _state.update { state ->
            state.copy(showSearchSettings = false)
        }
    }

    private fun updateItems(items: List<AnnouncementCardData>) {
        _state.update { state ->
            state.copy(items = items)
        }
    }

    fun search() {
        if(state.value.searchQuery == NOTIFY_DEBUG_CODE){
            checkNotifications()
            return
        }

        CoroutineScope(Dispatchers.IO).launch {
            back.searchAnnouncements(
                query = state.value.searchQuery,
                settings = state.value.settings,
                onFailure = {
                    updateItems(emptyList())
                    InternalNotificationManager::showError
                },
                onSuccess = {
                    updateItems(it?.announcements?.map { it.toAnnouncementCardData() }
                        ?: return@searchAnnouncements)
                }
            )
        }
    }

    private fun checkNotifications(){
        CoroutineScope(Dispatchers.IO).launch {
            back.notifyMe({}, {})
        }
    }

    internal fun setType(newType: ItemsType) {
        onSettingsChange(state.value.settings.copy(type = newType))
    }
}
