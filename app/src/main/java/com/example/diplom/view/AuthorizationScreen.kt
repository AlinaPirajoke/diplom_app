package com.example.diplom.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import com.example.diplom.R
import com.example.diplom.view.utils.Greeting
import com.example.diplom.view.utils.MyDefaultButton
import com.example.diplom.view.utils.MyTextField
import com.example.diplom.view.utils.bigHEdgePadding
import com.example.diplom.view.utils.bigVEdgePadding
import com.example.diplom.view.utils.contentPadding
import com.example.diplom.view.utils.smallContentPadding
import com.example.diplom.viewmodel.AuthorizationViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AuthorizationScreen(
    vm: AuthorizationViewModel = koinViewModel(),
    onNavigate: (String) -> Unit = {},
) {
    val state by vm.state.collectAsState()
    val focusManager = LocalFocusManager.current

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
                .padding(vertical = bigVEdgePadding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Greeting(
                title = stringResource(id = R.string.text_title_auth),
                caption = stringResource(id = R.string.text_go_to_registration),
                onCaptionClick = vm::goToRegistration
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = bigHEdgePadding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                MyTextField(
                    text = state.mail,
                    onTextChange = vm::onMailChange,
                    label = stringResource(id = R.string.field_name_mail),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next, keyboardType = KeyboardType.Email),
                    onAction = {focusManager.moveFocus(FocusDirection.Down)}
                )
                Spacer(modifier = Modifier.size(smallContentPadding))
                MyTextField(
                    text = state.pass,
                    onTextChange = vm::onPassChange,
                    label = stringResource(id = R.string.field_name_pass),
                    secure = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    onAction = vm::onEnter
                )
            }

            MyDefaultButton(
                onClick = vm::onEnter,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = bigHEdgePadding)
                    .padding(top = contentPadding),
                text = stringResource(id = R.string.button_confirm),
                enabled = state.isValid,
            )
        }
    }
}