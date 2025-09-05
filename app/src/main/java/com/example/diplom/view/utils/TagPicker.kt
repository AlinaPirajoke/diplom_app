package com.example.diplom.view.utils

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Badge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import com.example.diplom.viewmodel.data.AnnouncementTag

@Composable
@OptIn(ExperimentalLayoutApi::class)
fun <T> MyFlow(
    onPick: (T) -> Unit,
    pickedValue: T?,
    possibleValues: List<Pair<T, String>>,
    modifier: Modifier = Modifier
) {
    FlowRow() {
        possibleValues.forEach { item ->
            Badge(
                modifier = Modifier
                    .padding(end = thinContentPadding, bottom = thinContentPadding)
                    .clip(CircleShape)
                    .clickable { onPick(item.first) }
                    .then(modifier),
                containerColor = MaterialTheme.colorScheme.surface.copy(alpha = if (pickedValue == item.first) 1f else 0.5f),
                contentColor = MaterialTheme.colorScheme.onSurface
            ) {
                Text(
                    text = item.second,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(
                        thinContentPadding
                    )
                )
            }
        }
    }
}

@Composable
fun TagPicker(
    onPick: (AnnouncementTag) -> Unit,
    pickedValue: AnnouncementTag?,
    modifier: Modifier = Modifier
) {
    MyFlow(
        onPick = onPick,
        pickedValue = pickedValue,
        possibleValues = AnnouncementTag.getTags().map { it to stringResource(id = it.toStringRes()) },
        modifier = modifier
    )
}