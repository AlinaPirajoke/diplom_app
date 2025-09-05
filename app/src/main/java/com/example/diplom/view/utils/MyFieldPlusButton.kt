package com.example.diplom.view.utils

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp

@Composable
fun MyFieldPlusButton(
    fieldValue: String,
    onTextChange: (String) -> Unit,
    fieldLabel: String,
    buttonPainter: Painter,
    onButtonPressed: () -> Unit,
    modifier: Modifier = Modifier,
    justifyEdgePadding: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Send),
    onAction: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(if (justifyEdgePadding) fieldPlusButtonContentPadding else 0.dp)
            .then(modifier),
        horizontalArrangement = Arrangement.SpaceBetween
    )
    {
        MyTextField(
            modifier = Modifier.weight(1f),
            text = fieldValue,
            onTextChange = onTextChange,
            label = fieldLabel,
            inverseColors = true,
            keyboardOptions = keyboardOptions,
            onAction = onAction
        )
        MyDefaultButton(
            modifier = Modifier
                .size(biggerComponentHeight)
                .padding(
                    start = fieldPlusButtonContentPadding,
                    top = fieldPlusButtonContentPadding
                ),
            painter = buttonPainter,
            onClick = onButtonPressed
        )
    }
}