package com.example.diplom.model.data.registration

import com.example.diplom.model.data.base.ServerResponse
import kotlinx.serialization.Serializable

@Serializable
class RegistrationResponse(
    val message: String,
) : ServerResponse
