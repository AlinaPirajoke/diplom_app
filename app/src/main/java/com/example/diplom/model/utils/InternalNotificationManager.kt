package com.example.diplom.model.utils

object InternalNotificationManager {
    private var onReceiveErrorNotification: ((String) -> Unit)? = null

    fun registerErrorNotificationCallback(callback: (String) -> Unit) {
        onReceiveErrorNotification = callback
    }

    fun showError(text: String?) {
        onReceiveErrorNotification?.invoke(text ?: return)
    }
}