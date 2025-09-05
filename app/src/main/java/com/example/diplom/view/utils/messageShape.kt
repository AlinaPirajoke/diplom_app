package com.example.diplom.view.utils

import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

@Composable
fun messageShape(isUserMessage: Boolean): Shape {
    val shape = MaterialTheme.shapes.medium
    return if (isUserMessage) {
        shape.copy(topEnd = CornerSize(0.dp))
    } else {
        shape.copy(topStart = CornerSize(0.dp))
    }
}