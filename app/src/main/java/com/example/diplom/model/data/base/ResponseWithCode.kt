package com.example.diplom.model.data.base

data class ResponseWithCode<T: ServerResponse>(
    val code: Int,
    var errorMessage: MessageResponse? = null,
    var data: T? = null,
)
