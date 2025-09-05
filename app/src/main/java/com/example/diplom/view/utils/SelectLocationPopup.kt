package com.example.diplom.view.utils

import android.graphics.Bitmap
import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Popup
import androidx.core.graphics.drawable.toBitmap
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.diplom.R
import com.example.diplom.viewmodel.data.Coordinates
import com.yandex.mapkit.Animation
import com.yandex.mapkit.MapKitFactory
import com.yandex.mapkit.geometry.Point
import com.yandex.mapkit.map.CameraPosition
import com.yandex.mapkit.map.InputListener
import com.yandex.mapkit.map.Map
import com.yandex.mapkit.mapview.MapView
import com.yandex.runtime.image.ImageProvider

@Composable
fun SelectLocationPopup(
    location: Coordinates?,
    onLocationChange: (Pair<Double, Double>) -> Unit,
    onDismiss: () -> Unit
) {
    ShadowBackground()
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val mapView = remember { MapView(context) }
    val placemarkCollection = remember(mapView) {
        mapView.map.mapObjects.addCollection()
    }

    val addPlacemark = remember{
        fun(point: Point) {
            placemarkCollection.clear()
            placemarkCollection.addPlacemark().apply {
                geometry = point
                setIcon(ImageProvider.fromBitmap(context.getDrawable(R.drawable.pin)?.toBitmap()))
            }

            mapView.map.move(
                CameraPosition(point, 15.5f, 0f, 0f),
                Animation(Animation.Type.SMOOTH, 1f),
                null
            )
        }
    }

    val inputListener = remember {
        object : InputListener {
            override fun onMapTap(map: Map, point: Point) {
                onLocationChange(point.latitude to point.longitude)

                placemarkCollection.clear()
                addPlacemark(point)
            }

            override fun onMapLongTap(map: Map, point: Point) {}
        }
    }

    DisposableEffect(mapView) {
        mapView.map.addInputListener(inputListener)
        onDispose {
            mapView.map.removeInputListener(inputListener)
        }
    }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_START -> {
                    MapKitFactory.getInstance().onStart()
                    mapView.onStart()
                }
                Lifecycle.Event.ON_STOP -> {
                    mapView.onStop()
                    MapKitFactory.getInstance().onStop()
                }
                else -> {}
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    LaunchedEffect(location?.latitude, location?.longitude) {
        location?.let {
            addPlacemark(Point(it.latitude, it.longitude))
        }
    }

    Popup(onDismissRequest = onDismiss, alignment = Alignment.Center) {
        Surface(
            Modifier
                .fillMaxSize()
                .padding(contentPadding),
            tonalElevation = defaultElevation,
            shadowElevation = defaultElevation,
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.background
        ) {
            Box(Modifier.fillMaxSize()) {
                AndroidView(
                    factory = { mapView },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(superSmallContentPadding)
                        .clip(MaterialTheme.shapes.small)
                )

                Icon(
                    painter = painterResource(R.drawable.close),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = contentPadding, end = contentPadding)
                        .clickable(onClick = onDismiss)
                )
            }
        }
    }
}
