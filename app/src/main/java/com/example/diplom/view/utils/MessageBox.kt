package com.example.diplom.view.utils

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.diplom.viewmodel.data.MessageData
import java.time.format.DateTimeFormatter

private val borderTextWith = 170.dp

@Composable
fun MessageBox(message: MessageData) {
    var textWidth by remember { mutableStateOf(0.dp) }
    val density = LocalDensity.current

    val boxContent = @Composable {
        Text(
            text = message.text,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier
                .sizeIn(maxWidth = 190.dp),
            onTextLayout = {
                with(density) {
                    textWidth = it.size.width.toDp()
                }
            },
            style = MaterialTheme.typography.bodyMedium,
        )
        Spacer(modifier = Modifier.size(4.dp))
        Text(
            text = message.date,
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.labelMedium,
            textAlign = TextAlign.End,
            modifier = Modifier.alpha(0.5f)
        )
    }

    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = if(message.isUserSender) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .background(
                    color = MaterialTheme.colorScheme.surface,
                    shape = messageShape(message.isUserSender)
                )
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            if (textWidth <= borderTextWith) {
                Row(verticalAlignment = Alignment.Bottom) {
                    boxContent()
                }
            } else {
                Column(horizontalAlignment = Alignment.End) {
                    boxContent()
                }
            }
        }
    }
}