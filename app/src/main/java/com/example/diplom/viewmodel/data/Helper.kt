package com.example.diplom.viewmodel.data

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object Helper {

    fun formatMillisToDate(millis: Long): String {
        val date = Date(millis)
        val formatter = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
        return formatter.format(date)
    }

    fun formatMillisToDateForBack(millis: Long): String {
        val date = Date(millis)
        val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return formatter.format(date)
    }
}