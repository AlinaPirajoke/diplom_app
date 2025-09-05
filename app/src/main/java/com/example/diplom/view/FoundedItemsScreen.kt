package com.example.diplom.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.diplom.navigation.Route
import com.example.diplom.viewmodel.AnnouncementViewModel
import com.example.diplom.viewmodel.FoundItemsViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun FoundedItemsScreen(
    paddingValues: PaddingValues,
    vm: FoundItemsViewModel = koinViewModel(),
    onNavigate: (String) -> Unit = {},
){
    DefaultItemsScreen(paddingValues, vm, onNavigate)
}


