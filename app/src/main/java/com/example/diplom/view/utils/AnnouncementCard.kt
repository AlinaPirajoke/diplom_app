package com.example.diplom.view.utils

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import coil.compose.AsyncImage
import com.example.diplom.viewmodel.data.AnnouncementCardData

private const val locationLabelFraction = 0.75f
private const val dateLabelFraction = 1f - 0.75f

@Composable
fun AnnouncementCard(
    data: AnnouncementCardData,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = Modifier
            .heightIn(min = announcementCardMinHeight)
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .then(modifier),
        color = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(smallContentPadding),
        ) {
            Text(text = data.title, style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(thinContentPadding))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                AsyncImage(
                    model = data.imageUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .size(announcementCardImageSize)
                        .clip(MaterialTheme.shapes.small),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(thinContentPadding))
                Column(modifier = Modifier) {
                    Text(
                        text = data.location,
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier.heightIn(max = announcementCardImageSize * locationLabelFraction),
                        overflow = TextOverflow.Clip,
                    )
                    Spacer(modifier = Modifier.height(smallContentPadding))
                    Text(
                        text = data.date,
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier.heightIn(max = announcementCardImageSize * dateLabelFraction),
                        overflow = TextOverflow.Clip,
                    )
                }
            }
        }
    }
}