package com.example.diplom.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.diplom.view.utils.ChatItem
import com.example.diplom.view.utils.contentPadding
import com.example.diplom.view.utils.hEdgePadding
import com.example.diplom.view.utils.vEdgePadding
import com.example.diplom.viewmodel.ChatsViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ChatsScreen(
    paddingValues: PaddingValues,
    vm: ChatsViewModel = koinViewModel(),
    onNavigate: (String) -> Unit = {},
) {
    val state by vm.state.collectAsState()

    LaunchedEffect(key1 = Unit) {
        vm.navigateTo.collect { route ->
            onNavigate(route)
        }
    }

    LaunchedEffect(Unit) {
        vm.updateData()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(start = hEdgePadding, end = hEdgePadding),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        LazyColumn(
            verticalArrangement = Arrangement.Top,
            modifier = Modifier
                .fillMaxSize(),

            ) {
            item { Spacer(Modifier.height(vEdgePadding)) }
            items(state.chats) { chat ->
                ChatItem(shortChatData = chat) {
                    vm.goToChat(chat.id)
                }
            }
        }
    }
}