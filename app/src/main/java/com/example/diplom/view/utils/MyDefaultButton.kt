package com.example.diplom.view.utils

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import com.example.diplom.ui.theme.DISABLED_ALPHA_VALUE

@Composable
fun muDefaultButtonColors(
    container: Color = MaterialTheme.colorScheme.secondary,
    content: Color = MaterialTheme.colorScheme.onSecondary
) = ButtonDefaults.buttonColors().copy(
    containerColor = container,
    contentColor = content,
    disabledContentColor = content.copy(alpha = DISABLED_ALPHA_VALUE),
    disabledContainerColor = container.copy(alpha = DISABLED_ALPHA_VALUE)
)

@Composable
fun MyDefaultButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    backgroundColor: Color = MaterialTheme.colorScheme.secondary,
    contentColor: Color = MaterialTheme.colorScheme.onSecondary,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .height(biggerComponentHeight),
        shape = MaterialTheme.shapes.small,
        colors = muDefaultButtonColors(),
        enabled = enabled
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier
                .padding(thinContentPadding)
        )
    }
}

@Composable
fun MyDefaultButton(
    painter: Painter,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    backgroundColor: Color = MaterialTheme.colorScheme.secondary,
    contentColor: Color = MaterialTheme.colorScheme.onSecondary,
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .height(biggerComponentHeight)
            .then(modifier),
        shape = MaterialTheme.shapes.small,
        colors = muDefaultButtonColors(container = backgroundColor, content = contentColor),
        contentPadding = PaddingValues(superSmallContentPadding)
    ) {
        Icon(
            painter = painter,
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
        )
    }
}