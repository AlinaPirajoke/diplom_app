package com.example.diplom.view.utils

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip

@Composable
fun MyTextRadio(
    text: String,
    onClick: () -> Unit,
    active: Boolean,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = Modifier
            .height(mediumComponentHeight)
            .clip(MaterialTheme.shapes.medium)
            .clickable { onClick() }
            .then(modifier)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = if (active) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onSurfaceVariant.copy(
                alpha = 0.5f
            ),
            modifier = Modifier.align(Alignment.Center).padding(horizontal = smallContentPadding)
        )
    }
}