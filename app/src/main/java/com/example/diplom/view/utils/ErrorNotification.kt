package com.example.diplom.view.utils

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow

@Composable
fun ErrorNotification(text: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = notificationHEdgePadding,
                top = notificationVEdgePadding,
                end = notificationHEdgePadding
            ),
        colors = CardDefaults.cardColors().copy(
            contentColor = MaterialTheme.colorScheme.error,
            containerColor = MaterialTheme.colorScheme.background
        ),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = defaultElevation)
    ) {
        Box(Modifier.fillMaxWidth()) {
            Text(
                text = text,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(hEdgePadding),
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 2
            )
        }
    }
}