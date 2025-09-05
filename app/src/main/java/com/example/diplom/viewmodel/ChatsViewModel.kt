package com.example.diplom.viewmodel

import com.example.diplom.model.BackConnectionMaster
import com.example.diplom.model.utils.InternalNotificationManager
import com.example.diplom.navigation.Route
import com.example.diplom.viewmodel.state.ChatsUIState
import com.example.diplom.viewmodel.state.toChatsUIState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ChatsViewModel(private val back: BackConnectionMaster) : BaseViewModel() {

    private val _state = MutableStateFlow(ChatsUIState())
    val state: StateFlow<ChatsUIState> = _state.asStateFlow()

    fun goToChat(chatId: Int) {
        navigate(Route.RouteWithIntArgument.ChatScreen(chatId).toRoute())
    }

    fun updateData() {
        CoroutineScope(Dispatchers.IO).launch {
            back.getChats(
                onFailure = InternalNotificationManager::showError,
                onSuccess = {
                    updateState(it?.toChatsUIState() ?: return@getChats)
                })
        }
    }

    private fun updateState(newState: ChatsUIState) {
        _state.update {
            newState
        }
    }
}