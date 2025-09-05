package com.example.diplom.view.utils

import android.net.Uri
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.diplom.R

@Composable
fun MyImagePicker(
    model: Uri?,
    onPick: (Uri) -> Unit,
    modifier: Modifier = Modifier,
    ifEmpty: Painter = painterResource(id = R.drawable.empty_avatar),
    tint: Color = MaterialTheme.colorScheme.onSurface
) {
    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) {
        if (it != null) {
            Log.d("PhotoPicker", "Selected URI: $it")
            onPick(it)
        } else {
            Log.d("PhotoPicker", "No media selected")
        }
    }

    val modelIsEmpty by remember(model) { mutableStateOf(model.toString().isEmpty()) }

    if (modelIsEmpty) {
        Icon(
            painter = ifEmpty,
            contentDescription = null,
            modifier = Modifier
                .then(modifier)
                .clickable {
                    photoPicker.launch(
                        PickVisualMediaRequest(
                            ActivityResultContracts.PickVisualMedia.ImageOnly
                        )
                    )
                },
            tint = tint
        )
    } else {
        AsyncImage(
            contentDescription = null,
            modifier = Modifier
                .then(modifier)
                .clickable {
                    photoPicker.launch(
                        PickVisualMediaRequest(
                            ActivityResultContracts.PickVisualMedia.ImageOnly
                        )
                    )
                },
            model = ImageRequest.Builder(LocalContext.current)
                .data(model)
                .crossfade(enable = true)
                .build(),
            contentScale = ContentScale.Crop
        )
    }
}