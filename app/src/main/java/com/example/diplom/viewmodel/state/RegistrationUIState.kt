package com.example.diplom.viewmodel.state

import android.net.Uri
import androidx.core.net.toUri
import com.example.diplom.viewmodel.data.testUserAvatarUrl

data class RegistrationUIState(
    val image: Uri = Uri.EMPTY,
    val mail: String = "",
    val name: String = "",
    val pass: String = "",
    val passRepeat: String = ""
) {

    val isValid =
        name.isNotBlank() &&
                mail.isNotBlank() &&
                pass.isNotBlank() &&
                passRepeat == pass &&
                image != Uri.EMPTY

    companion object {
        val testValues = RegistrationUIState(
            image = testUserAvatarUrl.toUri()
        )
    }
}
