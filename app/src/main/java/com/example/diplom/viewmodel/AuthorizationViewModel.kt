package com.example.diplom.viewmodel

import com.example.diplom.model.BackConnectionMaster
import com.example.diplom.model.utils.InternalNotificationManager
import com.example.diplom.model.utils.InternalNotificationManager.showError
import com.example.diplom.navigation.Route
import com.example.diplom.viewmodel.state.AuthUIState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AuthorizationViewModel(private val back: BackConnectionMaster): BaseViewModel() {

    private val _state = MutableStateFlow(AuthUIState())
    val state: StateFlow<AuthUIState> = _state.asStateFlow()

    fun onMailChange(newMail: String){
        _state.update { state ->
            state.copy(
                mail = newMail
            )
        }
    }

    fun onPassChange(newPass: String){
        _state.update { state ->
            state.copy(
                pass = newPass
            )
        }
    }

    fun onEnter(){
        with(CoroutineScope(Dispatchers.IO)){
            launch {
                back.auth(
                    state.value.mail,
                    state.value.pass,
                    onSuccess = { navigate(Route.FoundedItemsScreen.toRoute()) },
                    onFailure = InternalNotificationManager::showError
                )
            }
        }
    }

    fun goToRegistration(){
        navigate(Route.RegistrationScreen.toRoute())
    }
}