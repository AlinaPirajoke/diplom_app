package com.example.diplom.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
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
import com.example.diplom.view.utils.AnnouncementCard
import com.example.diplom.view.utils.bigAvatarSize
import com.example.diplom.view.utils.bigContentPadding
import com.example.diplom.view.utils.contentPadding
import com.example.diplom.view.utils.hEdgePadding
import com.example.diplom.view.utils.smallComponentSize
import com.example.diplom.view.utils.smallContentPadding
import com.example.diplom.view.utils.vEdgePadding
import com.example.diplom.viewmodel.ProfileViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ProfileScreen(
    paddingValues: PaddingValues,
    userId: Int,
    vm: ProfileViewModel = koinViewModel(),
    onNavigate: (String) -> Unit = {},
) {

    val state by vm.state.collectAsState()

    LaunchedEffect(key1 = Unit) {
        vm.navigateTo.collect { route ->
            onNavigate(route)
        }
    }

    LaunchedEffect(key1 = Unit) {
        vm.setUserId(userId)
        vm.updateData()
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(top = vEdgePadding, start = hEdgePadding, end = hEdgePadding),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Top
            ) {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = stringResource(id = if (state.isCurrentUser) R.string.text_title_profile else R.string.text_title_profile_foreign),
                        style = MaterialTheme.typography.titleLarge,
                    )
                    Icon(
                        modifier = Modifier
                            .size(smallComponentSize)
                            .clip(MaterialTheme.shapes.small)
                            .clickable(onClick = vm::exit),
                        contentDescription = null,
                        painter = painterResource(R.drawable.exit),
                        tint = MaterialTheme.colorScheme.error
                    )
                }
                Spacer(modifier = Modifier.height(bigContentPadding))

                AsyncImage(
                    model = state.avatarUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .clip(CircleShape)
                        .size(bigAvatarSize)
                        .align(Alignment.CenterHorizontally),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(contentPadding))

                Text(text = state.name, style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(smallContentPadding))
                Text(text = state.mail, style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(contentPadding))

                Text(
                    text = stringResource(id = if (state.isCurrentUser) R.string.text_user_announcement else R.string.text_user_announcement_foreign),
                    style = MaterialTheme.typography.titleLarge,
                )
                Spacer(modifier = Modifier.height(smallContentPadding))
            }
        }
        items(state.announcements) { announcement ->
            AnnouncementCard(
                data = announcement,
                onClick = { vm.onAnnouncementClick(announcement.id) },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(smallContentPadding))
        }
    }
}