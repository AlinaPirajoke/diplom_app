package com.example.diplom.navigation

import com.example.diplom.viewmodel.data.ERROR_ID

sealed class Route(
    val name: String
) {
    data object FoundedItemsScreen : Route(Names.FOUNDED)
    data object LostItemsScreen : Route(Names.LOST)
    data object RegistrationScreen : Route(Names.REGISTRATION)
    data object AuthorizationScreen : Route(Names.AUTHORIZATION)
    data object CreateAnnouncementScreen : Route(Names.CREATE_ANNOUNCEMENT)
    data object ChatsScreen : Route(Names.CHATS)
    data object VerificationScreen : Route(Names.VERIFICATION)

    sealed class RouteWithIntArgument(
        val argument: Int?,
        val argName: String,
        name: String
    ) : Route(name) {
        class ProfileScreen(argument: Int? = null) :
            RouteWithIntArgument(
                name = Names.PROFILE,
                argName = ARG_NAME,
                argument = argument
            ) {
            companion object {
                const val ARG_NAME = "userId"
            }
        }

        class ChatScreen(argument: Int? = null) :
            RouteWithIntArgument(
                name = Names.CHAT,
                argName = ARG_NAME,
                argument = argument
            ) {
            companion object {
                const val ARG_NAME = "chatId"
            }
        }

        class AnnouncementScreen(argument: Int? = null) : RouteWithIntArgument(
            name = Names.ANNOUNCEMENT,
            argName = ARG_NAME,
            argument = argument
        ) {
            companion object {
                const val ARG_NAME = "announcementId"
            }
        }

        override fun toRoute() =
            "$name?$argName=${argument ?: ERROR_ID}"

        fun toFormalRoute() =
            "$name?$argName={$argName}"
    }

    open fun toRoute() = name

    private object Names {
        const val FOUNDED = "founded_items_screen"
        const val LOST = "lost_items_screen"
        const val REGISTRATION = "registration_screen"
        const val AUTHORIZATION = "authorization_screen"
        const val PROFILE = "profile_screen"
        const val ANNOUNCEMENT = "announcement_screen"
        const val CREATE_ANNOUNCEMENT = "create_announcement_screen"
        const val CHAT = "chat_screen"
        const val CHATS = "chats_screen"
        const val VERIFICATION = "mail_verification"
    }
}