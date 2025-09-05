package com.example.diplom.viewmodel

import android.util.Log
import com.example.diplom.model.BackConnectionMaster
import com.example.diplom.model.utils.InternalNotificationManager
import com.example.diplom.model.utils.InternalNotificationManager.showError
import com.example.diplom.navigation.Route
import com.example.diplom.viewmodel.data.ERROR_ID
import com.example.diplom.viewmodel.data.toMessageData
import com.example.diplom.viewmodel.state.ChatUIState
import com.example.diplom.viewmodel.state.toChatUIState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private const val REQUEST_INTERVAL = 5_000L

class ChatViewModel(private val back: BackConnectionMaster) : BaseViewModel() {

    private val _state = MutableStateFlow(ChatUIState())
    val state: StateFlow<ChatUIState> = _state.asStateFlow()

    private var updatingJob: Job? = null

    private var chatId: Int = ERROR_ID
    private var interlocutorId: Int = ERROR_ID
    private var announcementId: Int = ERROR_ID

    fun updateTextField(newText: String) {
        _state.update { state ->
            state.copy(
                textFieldValue = newText
            )
        }
    }

    fun setChatId(id: Int) {
        chatId = id
    }

    fun startPeriodicUpdate() {
        if (updatingJob != null)
            return

        updatingJob = CoroutineScope(Dispatchers.Default).launch {
            while (true) {
                updateData()
                delay(REQUEST_INTERVAL)
            }
        }
    }

    fun stopPeriodicUpdate() {
        updatingJob?.cancel()
    }

    fun updateData() {
        CoroutineScope(Dispatchers.IO).launch {
            back.getChat(
                chatId,
                onFailure = InternalNotificationManager::showError,
                onSuccess = {
                    updateState(it?.toChatUIState() ?: return@getChat)
                    interlocutorId = it.interlocutorId
                    announcementId = it.announcement
                }
            )
        }
    }

    private fun updateState(newState: ChatUIState) {
        _state.update {
            newState.copy(textFieldValue = it.textFieldValue)
        }
    }

    fun showNavigationPopup(show: Boolean) {
        _state.update { state ->
            state.copy(
                showNavigationPopup = show
            )
        }
    }

    fun sendMessage() {
        val messageText = state.value.textFieldValue
        updateTextField("")
        CoroutineScope(Dispatchers.IO).launch {
            back.sendMessage(
                messageText,
                chatId,
                onFailure = {
                    updateTextField(messageText)
                },
                onSuccess = { response ->
                    _state.update { state ->
                        state.copy(
                            messages = response?.messages?.map { it.toMessageData(interlocutorId) }
                                ?: return@sendMessage,
                        )
                    }
                }
            )
        }
    }

    fun goToAnnouncement(){
        navigate(Route.RouteWithIntArgument.AnnouncementScreen(announcementId).toRoute())
    }

    fun goToUser(){
        navigate(Route.RouteWithIntArgument.ProfileScreen(interlocutorId).toRoute())
    }
}