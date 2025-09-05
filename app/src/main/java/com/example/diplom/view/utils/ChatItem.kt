package com.example.diplom.view.utils

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.diplom.viewmodel.data.ShortChatData

@Composable
fun ChatItem(shortChatData: ShortChatData, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(chatItemHeight)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .clip(MaterialTheme.shapes.medium)
                .clickable(onClick = onClick)
                .padding(horizontal = vEdgePadding),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = shortChatData.picture,
                contentDescription = null,
                modifier = Modifier
                    .clip(CircleShape)
                    .size(smallAvatarSize),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(smallContentPadding))
            Column {
                Text(
                    text = shortChatData.title,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    overflow = TextOverflow.Clip
                )
                Spacer(modifier = Modifier.height(thinContentPadding))
                Text(
                    text = shortChatData.lastMessage,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    overflow = TextOverflow.Clip
                )
                Spacer(modifier = Modifier.height(thinContentPadding))
                Text(
                    text = shortChatData.date,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
                )
            }
        }
        HorizontalDivider(
            Modifier
                .fillMaxWidth(),
            color = MaterialTheme.colorScheme.secondary
        )
    }
}