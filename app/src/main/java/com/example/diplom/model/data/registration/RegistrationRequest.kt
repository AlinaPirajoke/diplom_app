package com.example.diplom.model.data.registration

import com.example.diplom.model.data.base.ServerRequest
import kotlinx.serialization.Serializable

@Serializable
data class RegistrationRequest(
    val name: String,
    val mail: String,
    val pass: String,
    val imageBase64 : String,
    val imageName: String
) : ServerRequest
