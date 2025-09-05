package com.example.diplom.view.utils

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

private const val SHADOW_FACTOR = 0.3f

@Composable
fun ShadowBackground() =
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.DarkGray.copy(alpha = SHADOW_FACTOR))
            .clickable {},
        contentAlignment = Alignment.Center
    ) {}