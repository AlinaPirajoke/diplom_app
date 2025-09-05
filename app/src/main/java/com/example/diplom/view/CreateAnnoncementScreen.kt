package com.example.diplom.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.onFocusEvent
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import com.example.diplom.R
import com.example.diplom.view.utils.AddressField
import com.example.diplom.view.utils.MyDatePickerDialog
import com.example.diplom.view.utils.MyDefaultButton
import com.example.diplom.view.utils.MyImagePicker
import com.example.diplom.view.utils.MyTextField
import com.example.diplom.view.utils.MyTextRadio
import com.example.diplom.view.utils.SelectLocationPopup
import com.example.diplom.view.utils.TagPicker
import com.example.diplom.view.utils.announcementImageHeight
import com.example.diplom.view.utils.bigContentPadding
import com.example.diplom.view.utils.contentPadding
import com.example.diplom.view.utils.hEdgePadding
import com.example.diplom.view.utils.mediumComponentHeight
import com.example.diplom.view.utils.notFieldContentPadding
import com.example.diplom.view.utils.smallContentPadding
import com.example.diplom.view.utils.superSmallContentPadding
import com.example.diplom.view.utils.vEdgePadding
import com.example.diplom.viewmodel.CreateAnnouncementViewModel
import com.example.diplom.viewmodel.data.ItemsType
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CreateAnnouncementScreen(
    paddingValues: PaddingValues,
    vm: CreateAnnouncementViewModel = koinViewModel(),
    onNavigate: (String) -> Unit = {},
) {
    val state by vm.state.collectAsState()
    val focusManager = LocalFocusManager.current

    LaunchedEffect(key1 = Unit) {
        vm.navigateTo.collect { route ->
            onNavigate(route)
        }
    }

    var showDatePicker by remember { mutableStateOf(false) }
    LaunchedEffect(key1 = showDatePicker) {
        focusManager.clearFocus()
    }
    if (showDatePicker) {
        MyDatePickerDialog(onPick = vm::onDatePick, onDismiss = { showDatePicker = false })
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(horizontal = hEdgePadding)
            .verticalScroll(rememberScrollState())
            .background(color = MaterialTheme.colorScheme.background)
    ) {
        Spacer(Modifier.height(vEdgePadding))
        Text(
            text = stringResource(id = R.string.text_title_create),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(contentPadding))

        Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
            MyTextRadio(
                text = stringResource(id = R.string.text_lost),
                onClick = { vm.onTypeChange(ItemsType.Lost) },
                active = (state.mode == ItemsType.Lost),
                modifier = Modifier.weight(1f)
            )
            VerticalDivider(
                Modifier
                    .padding(horizontal = smallContentPadding)
                    .height(mediumComponentHeight),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            MyTextRadio(
                text = stringResource(id = R.string.text_found),
                onClick = { vm.onTypeChange(ItemsType.Found) },
                active = (state.mode == ItemsType.Found),
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(modifier = Modifier.height(smallContentPadding))

        MyTextField(
            text = state.title,
            onTextChange = vm::onTitleChange,
            label = stringResource(id = R.string.field_name_title),
            inverseColors = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            onAction = { focusManager.moveFocus(FocusDirection.Down) }
        )
        Spacer(modifier = Modifier.height(smallContentPadding))

        MyTextField(
            text = state.description,
            onTextChange = vm::onDescriptionChange,
            label = stringResource(id = R.string.field_name_descr),
            inverseColors = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            onAction = { if (state.mode is ItemsType.Lost) focusManager.moveFocus(FocusDirection.Down) else focusManager.clearFocus() }
        )
        Spacer(modifier = Modifier.height(smallContentPadding))

        MyTextField(
            text = state.dateString,
            onTextChange = vm::onTitleChange,
            label = stringResource(id = R.string.field_name_date),
            inverseColors = true,
            modifier = Modifier.onFocusEvent { focusState ->
                if (focusState.isFocused) {
                    showDatePicker = true
                }
            }
        )
        Spacer(modifier = Modifier.height(notFieldContentPadding))

        AddressField(state.location, onClick = vm::showLocationPopup)
        Spacer(modifier = Modifier.height(smallContentPadding))

        if (state.mode is ItemsType.Lost) {
            MyTextField(
                text = state.reward?.toString() ?: "",
                onTextChange = vm::onRewardChange,
                label = stringResource(id = R.string.field_name_reward),
                inverseColors = true,
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Next,
                    keyboardType = KeyboardType.Number
                ),
                onAction = { focusManager.clearFocus() }
            )
            Spacer(modifier = Modifier.height(notFieldContentPadding))
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(id = R.string.field_name_photo),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(superSmallContentPadding))
            MyImagePicker(
                model = state.image, onPick = vm::onPictureChange,
                modifier = Modifier
                    .heightIn(min = announcementImageHeight / 2, max = announcementImageHeight)
                    .fillMaxWidth()
                    .clip(MaterialTheme.shapes.medium),
                tint = MaterialTheme.colorScheme.onBackground,
                ifEmpty = painterResource(id = R.drawable.attach_file)
            )
        }
        Spacer(modifier = Modifier.height(bigContentPadding))

        Text(
            text = stringResource(id = R.string.field_name_tag),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(superSmallContentPadding))
        TagPicker(onPick = vm::onTagChange, pickedValue = state.tag)
        Spacer(modifier = Modifier.height(contentPadding))

        MyDefaultButton(
            text = stringResource(id = R.string.button_create),
            onClick = vm::onCreateAnnouncement,
            modifier = Modifier.fillMaxWidth(),
            enabled = state.isValid
        )
        Spacer(Modifier.height(vEdgePadding))
    }

    if (state.showLocationPopup) {
        SelectLocationPopup(
            location = state.location,
            onLocationChange = vm::onLocationChange,
            onDismiss = vm::hideLocationPopup
        )
    }
}

