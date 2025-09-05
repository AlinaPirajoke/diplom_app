package com.example.diplom.viewmodel

import android.net.Uri
import androidx.core.text.isDigitsOnly
import com.example.diplom.model.BackConnectionMaster
import com.example.diplom.model.utils.AddressFinder
import com.example.diplom.model.utils.InternalNotificationManager
import com.example.diplom.navigation.Route
import com.example.diplom.viewmodel.data.AnnouncementTag
import com.example.diplom.viewmodel.data.Coordinates
import com.example.diplom.viewmodel.data.Helper
import com.example.diplom.viewmodel.data.ItemsType
import com.example.diplom.viewmodel.state.CreateAnnouncementUIState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CreateAnnouncementViewModel(private val back: BackConnectionMaster) : BaseViewModel() {

    private val _state = MutableStateFlow(CreateAnnouncementUIState())
    val state: StateFlow<CreateAnnouncementUIState> = _state.asStateFlow()

    fun onTitleChange(newTitle: String) {
        _state.update { state ->
            state.copy(
                title = newTitle
            )
        }
    }

    fun onDescriptionChange(newDescription: String) {
        _state.update { state ->
            state.copy(
                description = newDescription
            )
        }
    }

    fun onDatePick(date: Long?) {
        date?.let {
            _state.update { state ->
                state.copy(
                    dateString = Helper.formatMillisToDate(date),
                    date = date
                )
            }
        }
    }

    fun onLocationChange(newLocation: Pair<Double, Double>) {
        AddressFinder.findAddressByCoordinates(
            newLocation.first,
            newLocation.second,
            onError = {
                updateLocation(newLocation.first, newLocation.second, it)
            },
            onSuccess = {
                updateLocation(newLocation.first, newLocation.second, it)
            }
        )
    }

    private fun updateLocation(latitude: Double, longitude: Double, address: String) {
        _state.update { state ->
            state.copy(
                location = Coordinates(latitude, longitude, address),
            )
        }
    }

    fun onPictureChange(newPicture: Uri) {
        _state.update { state ->
            state.copy(
                image = newPicture
            )
        }
    }

    fun onRewardChange(newReward: String) {

        if (newReward.isBlank()){
            _state.update { state ->
                state.copy(
                    reward = null
                )
            }
            return
        }

        if (!newReward.isDigitsOnly() && newReward.toInt() < 0)
            return

        _state.update { state ->
            state.copy(
                reward = newReward.toInt()
            )
        }
    }

    fun onTypeChange(newType: ItemsType) {
        _state.update { state ->
            state.copy(
                mode = newType
            )
        }
    }

    fun onTagChange(newTag: AnnouncementTag) {
        _state.update { state ->
            state.copy(
                tag = newTag
            )
        }
    }

    fun showLocationPopup() {
        _state.update { state ->
            state.copy(
                showLocationPopup = true
            )
        }
    }

    fun hideLocationPopup() {
        _state.update { state ->
            state.copy(
                showLocationPopup = false
            )
        }
    }

    fun onCreateAnnouncement() {
        CoroutineScope(Dispatchers.IO).launch {
            with(state.value) {
                if (tag != null && date != null) {
                    back.createAnnouncement(
                        title = title,
                        description = description,
                        tag = tag,
                        type = mode,
                        location = location ?: return@launch,
                        date = date,
                        imageUri = image,
                        reward = reward,
                        onFailure = InternalNotificationManager::showError,
                        onSuccess = {
                            navigate(
                                Route.RouteWithIntArgument.ProfileScreen().toRoute()
                            )
                        }
                    )
                }
            }
        }
    }
}