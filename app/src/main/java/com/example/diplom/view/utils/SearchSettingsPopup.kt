package com.example.diplom.view.utils

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusEvent
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.window.Popup
import com.example.diplom.R
import com.example.diplom.viewmodel.data.Helper
import com.example.diplom.viewmodel.data.Settings

@Composable
fun SearchSettingsPopup(
    settings: Settings,
    onSettingsChange: (Settings) -> Unit,
    onLocationOpen: () -> Unit,
    onDismiss: () -> Unit
) {
    val focusManager = LocalFocusManager.current
    var showDatePicker by remember { mutableStateOf(false) }
    LaunchedEffect(key1 = showDatePicker) {
        focusManager.clearFocus()
    }

    ShadowBackground()

    if (showDatePicker) {
        MyDatePickerDialog(onPick = {
            it?.let {
                onSettingsChange(
                    settings.copy(
                        date = it,
                        dateString = Helper.formatMillisToDate(it)
                    )
                )
            }
        }, onDismiss = { showDatePicker = false })
    }

    Popup(onDismissRequest = onDismiss, alignment = Alignment.Center) {
        Surface(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = contentPadding),
            tonalElevation = defaultElevation,
            shadowElevation = defaultElevation,
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.background
        )
        {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(horizontal = hEdgePadding, vertical = vEdgePadding)
            ) {
                Text(
                    text = stringResource(id = R.string.field_name_tag),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(superSmallContentPadding))
                TagPicker(
                    onPick = { onSettingsChange(settings.copy(tag = it)) },
                    pickedValue = settings.tag
                )
                Spacer(modifier = Modifier.height(notFieldContentPadding))

                AddressField(settings.location, onLocationOpen)
                Spacer(modifier = Modifier.height(smallContentPadding))

                MyTextField(
                    text = settings.dateString,
                    onTextChange = {},
                    label = stringResource(id = R.string.field_name_date),
                    inverseColors = true,
                    modifier = Modifier.onFocusEvent { focusState ->
                        if (focusState.isFocused) {
                            showDatePicker = true
                        }
                    }
                )
            }
        }
    }
}