package com.example.diplom.viewmodel

import com.example.diplom.model.BackConnectionMaster
import com.example.diplom.model.SharedPreferencesManager
import com.example.diplom.model.utils.InternalNotificationManager
import com.example.diplom.navigation.Route
import com.example.diplom.viewmodel.state.AnnouncementUIState
import com.example.diplom.viewmodel.state.toAnnouncementUIState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AnnouncementViewModel(private val back: BackConnectionMaster, private val  spm: SharedPreferencesManager) : BaseViewModel() {

    private val _state = MutableStateFlow(AnnouncementUIState())
    val state: StateFlow<AnnouncementUIState> = _state.asStateFlow()

    private var announcementId: Int? = null
    private var chatId: Int? = null
    private var userId: Int? = null

    fun setAnnouncementId(id: Int) {
        announcementId = id
    }

    fun updateData() {
        announcementId?.let { id ->
            CoroutineScope(Dispatchers.IO).launch {
                back.getAnnouncement(id, onFailure = InternalNotificationManager::showError, onSuccess = { data ->
                    _state.update {
                        data?.toAnnouncementUIState(spm.userId) ?: return@getAnnouncement
                    }
                    chatId = data?.chat
                    userId = data?.creator
                })
            }
        }
    }

    fun goToChat() {
        if (chatId != null) {
            navigate(Route.RouteWithIntArgument.ChatScreen(chatId).toRoute())
        } else {
            createChat()
        }
    }

    fun createChat() {
        announcementId?.let { announcement ->
            CoroutineScope(Dispatchers.IO).launch {
                back.createChat(announcement, onFailure = {}, onSuccess = {
                    chatId = it?.chat ?: return@createChat
                    goToChat()
                })
            }
        }
    }

    fun delete() {
        CoroutineScope(Dispatchers.IO).launch {
            back.deleteAnnouncement(announcementId ?: return@launch, onFailure = {}, onSuccess = {
                navigate(
                    Route.RouteWithIntArgument.ProfileScreen().toRoute()
                )
            })
        }
    }
}