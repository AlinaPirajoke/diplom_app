package com.example.diplom.view

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import coil.compose.AsyncImage
import com.example.diplom.R
import com.example.diplom.view.utils.MyDefaultButton
import com.example.diplom.view.utils.announcementImageHeight
import com.example.diplom.view.utils.contentPadding
import com.example.diplom.view.utils.hEdgePadding
import com.example.diplom.view.utils.mediumComponentSize
import com.example.diplom.view.utils.smallContentPadding
import com.example.diplom.view.utils.thinContentPadding
import com.example.diplom.view.utils.vEdgePadding
import com.example.diplom.viewmodel.AnnouncementViewModel
import com.example.diplom.viewmodel.data.ItemsType
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AnnouncementScreen(
    paddingValues: PaddingValues,
    announcementId: Int,
    vm: AnnouncementViewModel = koinViewModel(),
    onNavigate: (String) -> Unit = {},
) {
    val state by vm.state.collectAsState()

    LaunchedEffect(key1 = Unit) {
        vm.navigateTo.collect { route ->
            onNavigate(route)
        }
    }

    LaunchedEffect(Unit) {
        vm.setAnnouncementId(announcementId)
        vm.updateData()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(vertical = vEdgePadding, horizontal = hEdgePadding)
            .scrollable(rememberScrollState(), Orientation.Vertical)
            .background(color = MaterialTheme.colorScheme.background)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        )
        {
            Text(
                text = state.title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            if (state.canDelete) {
                Spacer(modifier = Modifier.width(smallContentPadding))
                MyDefaultButton(
                    painter = painterResource(id = R.drawable.delete),
                    backgroundColor = MaterialTheme.colorScheme.error,
                    onClick = vm::delete,
                    modifier = Modifier.size(mediumComponentSize)
                )
            }
        }

        Spacer(modifier = Modifier.height(contentPadding))

        AsyncImage(
            model = state.pictureUrl,
            contentDescription = null,
            modifier = Modifier
                .heightIn(max = announcementImageHeight)
                .clip(MaterialTheme.shapes.medium)
                .align(Alignment.CenterHorizontally),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(smallContentPadding))
        Text(
            text = state.date,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(thinContentPadding))
        Text(
            text = state.address,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(smallContentPadding))

        Text(
            text = state.description,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        if(state.type is ItemsType.Lost) {
            Spacer(modifier = Modifier.height(smallContentPadding))
            Text(
                text = state.reward?.let { stringResource(R.string.text_label_reward, it) }
                    ?: stringResource(R.string.text_label_no_reward),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground)
        }
        Spacer(modifier = Modifier.height(contentPadding))

        if(!state.isCurrentUserCreator) {
            MyDefaultButton(
                text = stringResource(id = R.string.button_recall),
                onClick = vm::goToChat,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}