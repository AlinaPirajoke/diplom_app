package com.example.diplom.view

import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.diplom.R
import com.example.diplom.view.utils.Greeting
import com.example.diplom.view.utils.MyDefaultButton
import com.example.diplom.view.utils.MyImagePicker
import com.example.diplom.view.utils.MyTextField
import com.example.diplom.view.utils.bigHEdgePadding
import com.example.diplom.view.utils.bigVEdgePadding
import com.example.diplom.view.utils.contentPadding
import com.example.diplom.view.utils.smallContentPadding
import com.example.diplom.view.utils.superSmallContentPadding
import com.example.diplom.view.utils.thinContentPadding
import com.example.diplom.viewmodel.RegistrationViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun RegistrationScreen(
    vm: RegistrationViewModel = koinViewModel(),
    onNavigate: (String) -> Unit = {},
) {
    val focusManager = LocalFocusManager.current
    val state by vm.state.collectAsState()

    LaunchedEffect(key1 = Unit) {
        vm.navigateTo.collect { route ->
            onNavigate(route)
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(vertical = bigVEdgePadding),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Greeting(
                title = stringResource(id = R.string.text_title_register),
                caption = stringResource(id = R.string.text_already_have_an_account),
                onCaptionClick = vm::goToAuth
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = bigHEdgePadding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                MyImagePicker(
                    model = state.image,
                    modifier = Modifier
                        .clip(CircleShape)
                        .size(140.dp),
                    onPick = vm::onAvatarChange
                )
                Spacer(modifier = Modifier.size(superSmallContentPadding))
                Text(
                    text = stringResource(
                        id = if (state.image.toString()
                                .isBlank()
                        ) R.string.field_name_picture_empty else R.string.field_name_picture_filled
                    ),
                    style = MaterialTheme.typography.titleSmall
                )
                Spacer(modifier = Modifier.size(contentPadding))

                MyTextField(
                    text = state.mail,
                    onTextChange = vm::onMailChange,
                    label = stringResource(id = R.string.field_name_mail),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next, keyboardType = KeyboardType.Email),
                    onAction = {focusManager.moveFocus(FocusDirection.Down)}
                )
                Spacer(modifier = Modifier.size(smallContentPadding))
                MyTextField(
                    text = state.name,
                    onTextChange = vm::onNameChange,
                    label = stringResource(id = R.string.field_name_name),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    onAction = {focusManager.moveFocus(FocusDirection.Down)}
                )
                Spacer(modifier = Modifier.size(smallContentPadding))
                MyTextField(
                    text = state.pass,
                    onTextChange = vm::onPassChange,
                    label = stringResource(id = R.string.field_name_pass),
                    secure = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    onAction = {focusManager.moveFocus(FocusDirection.Down)}
                )
                Spacer(modifier = Modifier.size(smallContentPadding))
                MyTextField(
                    text = state.passRepeat,
                    onTextChange = vm::onPassRepeatChange,
                    label = stringResource(id = R.string.field_name_pass_repeat),
                    secure = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    onAction = vm::onEnter
                )
            }

            MyDefaultButton(
                text = stringResource(id = R.string.button_confirm),
                onClick = vm::onEnter,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = bigHEdgePadding)
                    .padding(top = contentPadding),
                enabled = state.isValid
            )
        }
    }
}