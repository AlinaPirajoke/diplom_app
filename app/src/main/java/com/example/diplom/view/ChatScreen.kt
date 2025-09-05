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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import coil.compose.AsyncImage
import com.example.diplom.R
import com.example.diplom.view.utils.ChatPopup
import com.example.diplom.view.utils.MessageBox
import com.example.diplom.view.utils.MyFieldPlusButton
import com.example.diplom.view.utils.contentPadding
import com.example.diplom.view.utils.hEdgePadding
import com.example.diplom.view.utils.smallAvatarSize
import com.example.diplom.view.utils.smallContentPadding
import com.example.diplom.view.utils.vEdgePadding
import com.example.diplom.viewmodel.ChatViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ChatScreen(
    paddingValues: PaddingValues,
    chatId: Int,
    vm: ChatViewModel = koinViewModel(),
    onNavigate: (String) -> Unit = {},
) {
    val state by vm.state.collectAsState()
    val chatScrollState = rememberLazyListState()

    LaunchedEffect(key1 = Unit) {
        vm.navigateTo.collect { route ->
            onNavigate(route)
        }
    }

    LaunchedEffect(key1 = state.messages) {
        chatScrollState.scrollToItem(state.messages.size)
    }

    DisposableEffect(Unit) {
        vm.setChatId(chatId)
        vm.startPeriodicUpdate()
        onDispose {
            vm.stopPeriodicUpdate()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .clickable { vm.showNavigationPopup(true) }
                .padding(
                    top = vEdgePadding,
                    bottom = contentPadding,
                    start = hEdgePadding,
                    end = hEdgePadding
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = state.interlocutorAvatarUrl,
                contentDescription = null,
                modifier = Modifier
                    .clip(CircleShape)
                    .size(smallAvatarSize),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(smallContentPadding))
            Text(
                text = state.interlocutorName,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        LazyColumn(
            Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = hEdgePadding), verticalArrangement = Arrangement.Bottom,
            state = chatScrollState
        ) {
            item { Spacer(modifier = Modifier.height(smallContentPadding)) }
            items(state.messages) { message ->
                MessageBox(message = message)
                Spacer(modifier = Modifier.height(smallContentPadding))
            }
        }
        MyFieldPlusButton(
            fieldValue = state.textFieldValue,
            onTextChange = vm::updateTextField,
            fieldLabel = "",
            buttonPainter = painterResource(id = R.drawable.send),
            onButtonPressed = vm::sendMessage,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
            onAction = vm::sendMessage
        )
    }

    if (state.showNavigationPopup) {
        ChatPopup(
            onMoveToUser = vm::goToUser,
            onMoveToAnnouncement = vm::goToAnnouncement,
            onDismiss = { vm.showNavigationPopup(false) }
        )
    }
}