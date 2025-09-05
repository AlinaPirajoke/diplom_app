package com.example.diplom.model

import android.content.Context
import androidx.core.content.edit
import com.example.diplom.viewmodel.data.ERROR_ID

class SharedPreferencesManager(context: Context) {

    private val preferences = context.getSharedPreferences("preferences", Context.MODE_PRIVATE)

    var token: String?
        get() = preferences.getString(TOKEN_KEY, null)
        set(value) = preferences.edit { putString(TOKEN_KEY, value) }

    var userId: Int?
        get() = preferences.getInt(USER_ID, ERROR_ID)
        set(value) = preferences.edit { putInt(USER_ID, value ?: ERROR_ID) }

    var verified: Boolean?
        get() = preferences.getBoolean(VERIFIED, false)
        set(value) = preferences.edit { putBoolean(VERIFIED, value ?: false) }

    companion object {
        private const val TOKEN_KEY = "token"
        private const val USER_ID = "userid"
        private const val VERIFIED = "verified"
    }
}