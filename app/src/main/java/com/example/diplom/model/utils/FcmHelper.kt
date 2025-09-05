package com.example.diplom.model.utils

import android.util.Log
import com.google.firebase.messaging.FirebaseMessaging

object FcmHelper {
    fun getFcm(onComplete: (String?) -> Unit) {
        FirebaseMessaging.getInstance().token
            .addOnCompleteListener { task ->
                if (!task.isSuccessful) {
                    Log.w("FCM", "Fetching FCM registration token failed", task.exception)
                    onComplete(null)
                    return@addOnCompleteListener
                }

                val token = task.result
                Log.d("FCM", "FCM Token: $token")
                onComplete(token)
            }
    }
}