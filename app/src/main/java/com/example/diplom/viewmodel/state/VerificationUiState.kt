package com.example.diplom.viewmodel.state

const val VERIFICATION_CODE_LENGTH = 7

data class VerificationUiState(
    val code: String = "",
){
    val isValid =
        code.length >= VERIFICATION_CODE_LENGTH
}
