package com.example.diplom

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.diplom.model.BackConnectionMaster
import com.example.diplom.model.SharedPreferencesManager
import com.example.diplom.model.utils.InternalNotificationManager
import com.example.diplom.navigation.Navigation
import com.example.diplom.navigation.Route
import com.example.diplom.ui.theme.DIPLOMTheme
import com.example.diplom.view.utils.ErrorNotification
import com.google.firebase.FirebaseApp
import com.google.firebase.messaging.FirebaseMessaging
import com.yandex.mapkit.MapKitFactory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject

private const val NOTIFICATION_TIME = 5000L

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MapKitFactory.setApiKey("cdd18703-185e-4a95-93e3-a5cd8521efb2")
        MapKitFactory.initialize(this)
        FirebaseApp.initializeApp(this)

        val spm = SharedPreferencesManager(this)
        val idOk = (spm.userId ?: -1) > 0
        val tokenOk = spm.token != null
        val allOk = idOk && tokenOk

        enableEdgeToEdge()
        setContent {
            DIPLOMTheme {
                var notification by remember { mutableStateOf<String?>(null) }
                var showNotification by remember { mutableStateOf(false) }
                LaunchedEffect(Unit) {
                    InternalNotificationManager.registerErrorNotificationCallback {
                        CoroutineScope(Dispatchers.IO).launch {
                            notification = it
                            showNotification = true
                            delay(NOTIFICATION_TIME)
                            showNotification = false
                        }
                    }
                }
                Navigation(defaultDestination = if (allOk) Route.LostItemsScreen.toRoute() else Route.AuthorizationScreen.toRoute())

                if (showNotification){
                    notification?.let {
                        ErrorNotification(it)
                    }
                }
            }
        }
    }
}