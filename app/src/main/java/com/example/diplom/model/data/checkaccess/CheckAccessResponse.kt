package com.example.diplom.model.data.checkaccess

import com.example.diplom.model.data.base.ServerResponse
import kotlinx.serialization.Serializable

@Serializable
class CheckAccessResponse(
    val message: String,
) : ServerResponse
