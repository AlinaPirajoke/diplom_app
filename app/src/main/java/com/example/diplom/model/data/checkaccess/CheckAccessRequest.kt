package com.example.diplom.model.data.checkaccess

import com.example.diplom.model.data.base.ServerRequest
import kotlinx.serialization.Serializable

@Serializable
class CheckAccessRequest(
    val favAnime: String = "rezero"
) : ServerRequest
