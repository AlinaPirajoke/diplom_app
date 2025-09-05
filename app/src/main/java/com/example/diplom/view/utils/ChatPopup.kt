package com.example.diplom.view.utils

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import com.example.diplom.R

@Composable
fun ChatPopup(
    onMoveToAnnouncement: () -> Unit,
    onMoveToUser: () -> Unit,
    onDismiss: () -> Unit
) {
    val verticalOffset = with(LocalDensity.current) {
        140.dp.toPx().toInt()
    }

    Popup(
        onDismissRequest = onDismiss,
        alignment = Alignment.TopCenter,
        offset = IntOffset(0, verticalOffset)
    ) {
        Card(
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = defaultElevation),
            shape = MaterialTheme.shapes.small,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.background,
                contentColor = MaterialTheme.colorScheme.onBackground
            ),
            modifier = Modifier.padding(horizontal = bigHEdgePadding)
        ) {
            Column() {
                Text(
                    text = stringResource(R.string.text_label_go_to_announcement),
                    modifier = Modifier
                        .padding(smallContentPadding)
                        .clip(
                            MaterialTheme.shapes.extraSmall
                        )
                        .clickable {
                            onDismiss()
                            onMoveToAnnouncement()
                        },
                    style = MaterialTheme.typography.bodyMedium
                )
                HorizontalDivider(Modifier.align(Alignment.CenterHorizontally))
                Text(
                    text = stringResource(R.string.text_label_go_to_user),
                    modifier = Modifier
                        .padding(smallContentPadding)
                        .clip(
                            MaterialTheme.shapes.extraSmall
                        )
                        .clickable {
                            onDismiss()
                            onMoveToUser()
                        },
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}