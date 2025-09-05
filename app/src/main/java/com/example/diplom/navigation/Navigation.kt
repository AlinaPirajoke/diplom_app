package com.example.diplom.navigation

import android.util.Log
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import com.example.diplom.model.BackConnectionMaster
import com.example.diplom.model.SharedPreferencesManager
import com.example.diplom.view.AnnouncementScreen
import com.example.diplom.view.AuthorizationScreen
import com.example.diplom.view.ChatScreen
import com.example.diplom.view.ChatsScreen
import com.example.diplom.view.CreateAnnouncementScreen
import com.example.diplom.view.FoundedItemsScreen
import com.example.diplom.view.LostItemsScreen
import com.example.diplom.view.ProfileScreen
import com.example.diplom.view.RegistrationScreen
import com.example.diplom.view.VerificationScreen
import com.example.diplom.view.utils.CreateAnnouncementFloatingActionButton
import com.example.diplom.view.utils.MyBottomBar
import com.example.diplom.viewmodel.data.ERROR_ID
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.koin.compose.koinInject

const val BASE_WEB_LINK = "demo://example.com/help_me_find"

@Composable
fun Navigation(
    defaultDestination: String,
    spm: SharedPreferencesManager = koinInject(),
    back: BackConnectionMaster = koinInject()
) {
    val navController = rememberNavController()

    LaunchedEffect(spm.userId, spm.token, spm.verified) {
        val process = {
            Log.i(
                "preferences",
                "id: ${spm.userId}, token: ${spm.token}, verified: ${spm.verified}"
            )

            CoroutineScope(Dispatchers.Main).launch {
                if ((spm.userId ?: ERROR_ID) <= 0 || spm.token == null) {
                    navController.navigate(Route.AuthorizationScreen.toRoute())
                    return@launch
                }
                if (spm.verified != true) {
                    navController.navigate(Route.VerificationScreen.toRoute())
                }
            }
        }
        CoroutineScope(Dispatchers.IO).launch {
            back.checkAccess(onFailure = { process() }) {
                process()
            }
        }
    }

    NavHost(navController = navController, startDestination = defaultDestination) {

        composable(
            route = Route.AuthorizationScreen.toRoute()
        ) {
            AuthorizationScreen { route ->
                navController.navigate(route)
            }
        }

        composable(
            route = Route.RegistrationScreen.toRoute()
        ) {
            RegistrationScreen { route ->
                navController.navigate(route)
            }
        }

        composable(
            route = Route.VerificationScreen.toRoute(),
            deepLinks = listOf(
                navDeepLink { uriPattern = BASE_WEB_LINK },
            )
        ) {
            VerificationScreen { route ->
                navController.navigate(route)
            }
        }

        composable(
            route = Route.FoundedItemsScreen.toRoute()
        ) {
            Scaffold(
                bottomBar = {
                    DefaultBottomBar(
                        navigate = { navController.navigate(it) },
                        navigateToFound = {})
                },
                floatingActionButton = {
                    CreateAnnouncementFloatingActionButton(
                        onClick = { navController.navigate(Route.CreateAnnouncementScreen.toRoute()) }
                    )
                },
                floatingActionButtonPosition = FabPosition.End
            ) { pv ->
                FoundedItemsScreen(paddingValues = pv) { route ->
                    navController.navigate(route)
                }
            }
        }

        composable(
            route = Route.LostItemsScreen.toRoute()
        ) {
            Scaffold(
                bottomBar = {
                    DefaultBottomBar(navigate = { navController.navigate(it) }, navigateToLost = {})
                },
                floatingActionButton = {
                    CreateAnnouncementFloatingActionButton(
                        onClick = { navController.navigate(Route.CreateAnnouncementScreen.toRoute()) }
                    )
                },
                floatingActionButtonPosition = FabPosition.End
            ) { pv ->
                LostItemsScreen(paddingValues = pv) { route ->
                    navController.navigate(route)
                }
            }
        }

        composable(
            route = Route.RouteWithIntArgument.AnnouncementScreen().toFormalRoute(),
            arguments = listOf(
                navArgument(Route.RouteWithIntArgument.AnnouncementScreen.ARG_NAME) {
                    type = NavType.IntType
                    defaultValue = ERROR_ID
                    nullable = false
                }
            )
        ) { backStackEntry ->
            Scaffold(
                bottomBar = {
                    DefaultBottomBar(navigate = { navController.navigate(it) })
                }
            ) { pv ->
                AnnouncementScreen(
                    paddingValues = pv,
                    announcementId = backStackEntry.arguments?.getInt(Route.RouteWithIntArgument.AnnouncementScreen.ARG_NAME)
                        ?: ERROR_ID
                ) { route ->
                    navController.navigate(route)
                }
            }
        }

        composable(
            route = Route.CreateAnnouncementScreen.toRoute()
        ) {
            Scaffold(
                bottomBar = {
                    DefaultBottomBar(navigate = { navController.navigate(it) })
                }
            ) { pv ->
                CreateAnnouncementScreen(paddingValues = pv) { route ->
                    navController.navigate(route)
                }
            }
        }

        composable(
            route = Route.RouteWithIntArgument.ChatScreen().toFormalRoute(),
            arguments = listOf(
                navArgument(Route.RouteWithIntArgument.ChatScreen.ARG_NAME) {
                    type = NavType.IntType
                    defaultValue = ERROR_ID
                    nullable = false
                }
            )
        ) { backStackEntry ->
            Scaffold(
                bottomBar = {
                    DefaultBottomBar(navigate = { navController.navigate(it) })
                }
            ) { pv ->
                ChatScreen(
                    paddingValues = pv,
                    chatId = backStackEntry.arguments?.getInt(Route.RouteWithIntArgument.ChatScreen.ARG_NAME)
                        ?: ERROR_ID
                ) { route ->
                    navController.navigate(route)
                }
            }
        }

        composable(
            route = Route.ChatsScreen.toRoute()
        ) {
            Scaffold(
                bottomBar = {
                    DefaultBottomBar(
                        navigate = { navController.navigate(it) },
                        navigateToChats = {})
                }
            ) { pv ->
                ChatsScreen(paddingValues = pv) { route ->
                    navController.navigate(route)
                }
            }
        }

        composable(
            route = Route.RouteWithIntArgument.ProfileScreen().toFormalRoute(),
            arguments = listOf(
                navArgument(Route.RouteWithIntArgument.ProfileScreen.ARG_NAME) {
                    type = NavType.IntType
                    defaultValue = ERROR_ID
                    nullable = false
                }
            )
        ) { backStackEntry ->
            var userId =
                backStackEntry.arguments?.getInt(Route.RouteWithIntArgument.ProfileScreen.ARG_NAME)
                    ?: ERROR_ID
            if (userId == ERROR_ID) userId = spm.userId ?: ERROR_ID

            Scaffold(
                bottomBar = {
                    DefaultBottomBar(navigate = { navController.navigate(it) })
                }
            ) { pv ->
                ProfileScreen(
                    paddingValues = pv,
                    userId = userId
                ) { route ->
                    navController.navigate(route)
                }
            }
        }
    }
}

@Composable
private fun DefaultBottomBar(
    navigate: (String) -> Unit,
    navigateToProfile: () -> Unit = {
        navigate(
            Route.RouteWithIntArgument.ProfileScreen().toRoute()
        )
    },
    navigateToLost: () -> Unit = { navigate(Route.LostItemsScreen.toRoute()) },
    navigateToFound: () -> Unit = { navigate(Route.FoundedItemsScreen.toRoute()) },
    navigateToChats: () -> Unit = { navigate(Route.ChatsScreen.toRoute()) }
) =
    MyBottomBar(
        goToProfile = navigateToProfile,
        goToLost = navigateToLost,
        goToFound = navigateToFound,
        goToChats = navigateToChats
    )