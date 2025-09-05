package com.example.diplom.viewmodel

import com.example.diplom.model.AppGlobalMaster
import com.example.diplom.model.BackConnectionMaster
import com.example.diplom.model.SharedPreferencesManager
import com.example.diplom.model.utils.InternalNotificationManager
import com.example.diplom.navigation.Route
import com.example.diplom.viewmodel.state.ProfileUIState
import com.example.diplom.viewmodel.state.toProfileUIState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val back: BackConnectionMaster,
    private val app: AppGlobalMaster,
    private val spm: SharedPreferencesManager
) :
    BaseViewModel() {

    private var userId: Int? = null

    private val _state = MutableStateFlow(ProfileUIState())
    val state: StateFlow<ProfileUIState> = _state.asStateFlow()

    fun onAnnouncementClick(id: Int) {
        navigate(Route.RouteWithIntArgument.AnnouncementScreen(id).toRoute())
    }

    fun setUserId(id: Int) {
        userId = id
        updateIsCurrentUser()
    }

    fun updateData() {
        userId?.let { id ->
            CoroutineScope(Dispatchers.IO).launch {
                back.getUser(
                    id,
                    onFailure = InternalNotificationManager::showError,
                    onSuccess = { data ->
                        _state.update {
                            data?.toProfileUIState() ?: return@getUser
                        }
                    })
                updateIsCurrentUser()
            }
        }
    }

    private fun updateIsCurrentUser(){
        val isCurrentUser = userId == spm.userId
        _state.update { state ->
            state.copy(
                isCurrentUser = isCurrentUser
            )
        }
    }

    fun exit() {
        app.exitFromAccount()
        navigate(Route.AuthorizationScreen.toRoute())
    }
}