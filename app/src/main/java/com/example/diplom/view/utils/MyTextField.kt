package com.example.diplom.view.utils

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import com.example.diplom.R

@Composable
fun myTextSelectionColors() = TextSelectionColors(
    handleColor = MaterialTheme.colorScheme.onSurface,
    backgroundColor = MaterialTheme.colorScheme.secondary
)

@Composable
fun myTextFieldColors() = OutlinedTextFieldDefaults.colors().copy(
    focusedTextColor = MaterialTheme.colorScheme.onSurface,
    unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
    errorTextColor = MaterialTheme.colorScheme.error,

    unfocusedContainerColor = MaterialTheme.colorScheme.primary,
    focusedContainerColor = MaterialTheme.colorScheme.primary,
    errorContainerColor = MaterialTheme.colorScheme.primary,

    focusedLabelColor = MaterialTheme.colorScheme.onSurface,
    unfocusedLabelColor = MaterialTheme.colorScheme.onSurface,
    errorLabelColor = MaterialTheme.colorScheme.error,

    unfocusedIndicatorColor = MaterialTheme.colorScheme.onSurface,
    focusedIndicatorColor = MaterialTheme.colorScheme.onSurface,
    errorIndicatorColor = MaterialTheme.colorScheme.error,

    unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
    focusedPlaceholderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),

    focusedTrailingIconColor = MaterialTheme.colorScheme.onSurface,
    unfocusedTrailingIconColor = MaterialTheme.colorScheme.onSurface,

    cursorColor = MaterialTheme.colorScheme.onSurface,
    textSelectionColors = myTextSelectionColors()
)

@Composable
fun myTextFieldInverseColors() = OutlinedTextFieldDefaults.colors().copy(
    focusedTextColor = MaterialTheme.colorScheme.primary,
    unfocusedTextColor = MaterialTheme.colorScheme.primary,
    errorTextColor = MaterialTheme.colorScheme.error,

    unfocusedContainerColor = MaterialTheme.colorScheme.onSurface,
    focusedContainerColor = MaterialTheme.colorScheme.onSurface,
    errorContainerColor = MaterialTheme.colorScheme.primary,

    focusedLabelColor = MaterialTheme.colorScheme.primary,
    unfocusedLabelColor = MaterialTheme.colorScheme.primary,
    errorLabelColor = MaterialTheme.colorScheme.error,

    unfocusedIndicatorColor = MaterialTheme.colorScheme.primary,
    focusedIndicatorColor = MaterialTheme.colorScheme.primary,
    errorIndicatorColor = MaterialTheme.colorScheme.error,

    unfocusedPlaceholderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
    focusedPlaceholderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),

    focusedTrailingIconColor = MaterialTheme.colorScheme.primary,
    unfocusedTrailingIconColor = MaterialTheme.colorScheme.primary,

    cursorColor = MaterialTheme.colorScheme.primary,
    textSelectionColors = myTextSelectionColors()
)

@Composable
fun MyTextField(
    text: String,
    onTextChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true,
    inverseColors: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    onAction: () -> Unit = {},
    secure: Boolean = false
) {
    var rawHide by remember { mutableStateOf(true) }
    var hideText by remember(rawHide, secure) { mutableStateOf(secure && rawHide) }

    val trailingIcon = @Composable {
        Icon(
            painter = painterResource(R.drawable.pass),
            contentDescription = null,
            modifier = modifier.clickable { rawHide = !rawHide }
        )
    }

    OutlinedTextField(
        value = text,
        onValueChange = onTextChange,
        modifier = modifier
            .fillMaxWidth()
            .height(biggerComponentHeight),
        label = {
            Text(text = label)
        },
        singleLine = singleLine,
        colors = if (inverseColors) myTextFieldInverseColors() else myTextFieldColors(),
        shape = MaterialTheme.shapes.small,
        keyboardOptions = keyboardOptions,
        keyboardActions = KeyboardActions { onAction() },
        trailingIcon = if (secure) trailingIcon else null,
        visualTransformation = if (hideText) PasswordVisualTransformation() else VisualTransformation.None
    )
}