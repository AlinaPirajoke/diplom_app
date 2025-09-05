package com.example.diplom.viewmodel

import androidx.core.text.isDigitsOnly
import com.example.diplom.model.BackConnectionMaster
import com.example.diplom.model.utils.InternalNotificationManager
import com.example.diplom.navigation.Route
import com.example.diplom.viewmodel.state.VerificationUiState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class VerificationViewModel(private val back: BackConnectionMaster) : BaseViewModel() {

    private val _state = MutableStateFlow(VerificationUiState())
    val state: StateFlow<VerificationUiState> = _state.asStateFlow()

    private fun isCodeValid(code: String) = code.isDigitsOnly()

    private fun isStateValid(): Boolean {
        return state.value.code.isNotBlank()
    }

    fun onCodeChange(newCode: String) {
        if (!isCodeValid(newCode))
            return

        _state.update { state ->
            state.copy(
                code = newCode
            )
        }
    }

    fun onEnter() {
        if (!isStateValid())
            return

        CoroutineScope(Dispatchers.IO).launch {
            back.verify(
                code = state.value.code,
                onFailure = InternalNotificationManager::showError
            ) {
                navigate(Route.LostItemsScreen.toRoute())
            }
        }
    }

    fun onGoBack(){
        navigate(Route.RegistrationScreen.toRoute())
    }
}