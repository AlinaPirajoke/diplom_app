package com.example.diplom.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import com.example.diplom.R
import com.example.diplom.view.utils.AnnouncementCard
import com.example.diplom.view.utils.MyFieldPlusButton
import com.example.diplom.view.utils.SearchSettingsPopup
import com.example.diplom.view.utils.SelectLocationPopup
import com.example.diplom.view.utils.hEdgePadding
import com.example.diplom.view.utils.smallContentPadding
import com.example.diplom.view.utils.thinContentPadding
import com.example.diplom.view.utils.vEdgePadding
import com.example.diplom.viewmodel.DefaultItemsViewModel
import com.example.diplom.viewmodel.FoundItemsViewModel
import com.example.diplom.viewmodel.LostItemsViewModel
import com.example.diplom.viewmodel.data.ItemsType

@Composable
fun DefaultItemsScreen(
    paddingValues: PaddingValues,
    baseVm: DefaultItemsViewModel,
    onNavigate: (String) -> Unit
) {
    val mode by remember {
        mutableStateOf(
            when (baseVm) {
                is FoundItemsViewModel -> ItemsType.Found
                is LostItemsViewModel -> ItemsType.Lost
                else -> ItemsType.None
            }
        )
    }
    val vm = when (mode) {
        ItemsType.Found -> baseVm as FoundItemsViewModel
        ItemsType.Lost -> baseVm as LostItemsViewModel
        else -> return
    }

    val state by vm.state.collectAsState()
    LaunchedEffect(key1 = Unit) {
        vm.navigateTo.collect { route ->
            onNavigate(route)
        }
    }

    LaunchedEffect(Unit) {
        vm.search()
    }

    Column(
        modifier = Modifier
            .padding(paddingValues)
            .padding(top = vEdgePadding)
    ) {
        Text(
            modifier = Modifier.padding(start = hEdgePadding, end = hEdgePadding),
            text = stringResource(if (mode == ItemsType.Found) R.string.text_title_found else R.string.text_title_lost),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(thinContentPadding))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = hEdgePadding, end = hEdgePadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                MyFieldPlusButton(
                    fieldValue = state.searchQuery,
                    onTextChange = vm::onQueryChange,
                    fieldLabel = stringResource(id = R.string.field_name_search),
                    buttonPainter = painterResource(id = R.drawable.search_settings),
                    onButtonPressed = vm::openSearchSettings,
                    justifyEdgePadding = false,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    onAction = vm::search
                )
                Spacer(modifier = Modifier.height(smallContentPadding))
            }
            items(state.items) { announcement ->
                AnnouncementCard(
                    data = announcement,
                    onClick = { vm.onAnnouncementClick(announcement.id) },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(smallContentPadding))
            }
        }
    }

    if(state.showSearchSettings) {
        SearchSettingsPopup(
            settings = state.settings,
            onSettingsChange = vm::onSettingsChange,
            onDismiss = vm::closeSearchSettings,
            onLocationOpen = vm::showLocationPopup
        )
    }

    if(state.showLocationPopup) {
        SelectLocationPopup(
            location = state.settings.location,
            onLocationChange = vm::selectLocation,
            onDismiss = vm::hideLocationPopup
        )
    }
}
