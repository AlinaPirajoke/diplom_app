package com.example.diplom.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import com.example.diplom.R
import com.example.diplom.view.utils.Greeting
import com.example.diplom.view.utils.MyDefaultButton
import com.example.diplom.view.utils.MyTextField
import com.example.diplom.view.utils.bigContentPadding
import com.example.diplom.view.utils.bigHEdgePadding
import com.example.diplom.view.utils.bigVEdgePadding
import com.example.diplom.view.utils.contentPadding
import com.example.diplom.view.utils.mediumComponentSize
import com.example.diplom.view.utils.smallContentPadding
import com.example.diplom.viewmodel.VerificationViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun VerificationScreen(
    vm: VerificationViewModel = koinViewModel(),
    onNavigate: (String) -> Unit = {},
) {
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
                .padding(vertical = bigVEdgePadding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Greeting(
                title = stringResource(id = R.string.text_title_verification),
                caption = stringResource(id = R.string.text_caption_verification),
                onCaptionClick = null
            ){
                Text(
                    text = stringResource(id = R.string.text_caption_verification_go_back),
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier
                        .clickable(onClick = vm::onGoBack ),
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.titleSmall
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = bigHEdgePadding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                MyTextField(
                    text = state.code,
                    onTextChange = vm::onCodeChange,
                    label = stringResource(id = R.string.field_name_code),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done),
                    onAction = vm::onEnter
                )
                Spacer(Modifier.height(bigContentPadding))
            }

            MyDefaultButton(
                onClick = vm::onEnter,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = bigHEdgePadding)
                    .padding(top = contentPadding),
                text = stringResource(id = R.string.button_confirm)
            )
        }
    }
}