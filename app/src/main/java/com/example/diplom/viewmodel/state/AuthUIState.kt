package com.example.diplom.viewmodel.state

data class AuthUIState(
    val mail: String = "",
    val pass: String = "",
) {
    val isValid =
        mail.isNotBlank() &&
                pass.isNotBlank()
}
