package com.example.diplom.view.utils

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import com.example.diplom.R

@Composable
fun MyFloatingActionButton(
    painter: Painter,
    onClick: () -> Unit,
    content: Color = MaterialTheme.colorScheme.onSecondary,
    container: Color = MaterialTheme.colorScheme.secondary,
    modifier: Modifier = Modifier
) {
    FloatingActionButton(
        onClick = onClick,
        containerColor = container,
        contentColor = content,
        modifier = modifier.size(fabSize),
        shape = MaterialTheme.shapes.small
    ) {
        Icon(
            painter = painter,
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .padding(thinContentPadding),
        )
    }
}

@Composable
fun CreateAnnouncementFloatingActionButton(onClick: () -> Unit){
    MyFloatingActionButton(painter = painterResource(id = R.drawable.add), onClick = onClick)
}