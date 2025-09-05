package com.example.diplom.model.utils

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import android.util.Base64
import androidx.core.net.toUri

class ImageCoder(context: Context) {
    private val contentResolver = context.contentResolver

    fun encodeImage(imageUri: Uri): Pair<String, String> {
        val imageName = getFileName(imageUri) ?: "image.jpg"

        // Считываем и кодируем изображение
        val imageBytes = contentResolver.openInputStream(imageUri)?.use { it.readBytes() }
            ?: throw IllegalArgumentException("Не удалось прочитать изображение")
        val base64Image = Base64.encodeToString(imageBytes, Base64.NO_WRAP)
        return base64Image to imageName
    }

    fun getFileName(uri: Uri): String? {
        val cursor = contentResolver.query(uri, null, null, null, null) ?: return null
        val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
        cursor.moveToFirst()
        val name = if (nameIndex >= 0) cursor.getString(nameIndex) else null
        cursor.close()
        return name
    }
}