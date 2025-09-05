package com.example.diplom.view.utils

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import com.example.diplom.R

@Composable
fun Greeting(
    title: String,
    caption: String,
    onCaptionClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    greeting: String = stringResource(id = R.string.text_greeting),
    addition: (@Composable () -> Unit)? = null
) {
    Column(
        modifier = Modifier.padding(
            horizontal = hEdgePadding,
            vertical = smallContentPadding
        )
    ) {
        Text(
            text = greeting,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(thinContentPadding))
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(smallContentPadding))
        Text(
            text = caption,
            textDecoration = if (onCaptionClick != null) TextDecoration.Underline else TextDecoration.None,
            modifier = Modifier
                .clickable(onClick = onCaptionClick ?: {}),
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.titleSmall
        )
        addition?.let{
            Spacer(modifier = Modifier.height(smallContentPadding))
            it()
        }
    }
}