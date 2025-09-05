package com.example.diplom.viewmodel

import android.net.Uri
import com.example.diplom.model.BackConnectionMaster
import com.example.diplom.model.utils.InternalNotificationManager
import com.example.diplom.model.utils.InternalNotificationManager.showError
import com.example.diplom.navigation.Route
import com.example.diplom.viewmodel.data.ItemsType
import com.example.diplom.viewmodel.state.RegistrationUIState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RegistrationViewModel(private val back: BackConnectionMaster): BaseViewModel() {

    private val _state = MutableStateFlow(RegistrationUIState())
    val state: StateFlow<RegistrationUIState> = _state.asStateFlow()

    fun onMailChange(newMail: String){
        _state.update { state ->
            state.copy(
                mail = newMail
            )
        }
    }

    fun onNameChange(newName: String){
        _state.update { state ->
            state.copy(
                name = newName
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

    fun onPassRepeatChange(newPass: String){
        _state.update { state ->
            state.copy(
                passRepeat = newPass
            )
        }
    }

    fun onAvatarChange(newAvatar: Uri){
        _state.update { state ->
            state.copy(
                image = newAvatar
            )
        }
    }

    fun onEnter(){
        with(CoroutineScope(Dispatchers.IO)){
            launch {
                state.value.run {
                    back.registration(
                        name = name,
                        mail = mail,
                        pass = pass,
                        imageUri = image,
                        onSuccess = { navigate(Route.VerificationScreen.toRoute()) },
                        onFailure = InternalNotificationManager::showError
                    )
                }
            }
        }
    }

    fun goToAuth(){
        navigate(Route.AuthorizationScreen.toRoute())
    }
}