package com.example.diplom.model

import android.content.Context
import android.net.Uri
import android.util.Log
import com.example.diplom.R
import com.example.diplom.model.data.announcement.AnnouncementRequest
import com.example.diplom.model.data.announcement.AnnouncementResponse
import com.example.diplom.model.data.auth.AuthenticationRequest
import com.example.diplom.model.data.auth.AuthenticationResponse
import com.example.diplom.model.data.base.ResponseWithCode
import com.example.diplom.model.data.base.ServerResponse
import com.example.diplom.model.data.chat.ChatRequest
import com.example.diplom.model.data.chat.ChatResponse
import com.example.diplom.model.data.chats.ChatsRequest
import com.example.diplom.model.data.chats.ChatsResponse
import com.example.diplom.model.data.checkaccess.CheckAccessRequest
import com.example.diplom.model.data.checkaccess.CheckAccessResponse
import com.example.diplom.model.data.createannouncement.CreateAnnouncementRequest
import com.example.diplom.model.data.createannouncement.CreateAnnouncementResponse
import com.example.diplom.model.data.createchat.CreateChatRequest
import com.example.diplom.model.data.createchat.CreateChatResponse
import com.example.diplom.model.data.deleteannouncement.DeleteAnnouncementRequest
import com.example.diplom.model.data.deleteannouncement.DeleteAnnouncementResponse
import com.example.diplom.model.data.notifyme.NotifyMeRequest
import com.example.diplom.model.data.notifyme.NotifyMeResponse
import com.example.diplom.model.data.registration.RegistrationRequest
import com.example.diplom.model.data.registration.RegistrationResponse
import com.example.diplom.model.data.searchannouncements.SearchAnnouncementsRequest
import com.example.diplom.model.data.searchannouncements.SearchAnnouncementsResponse
import com.example.diplom.model.data.sendfcm.UpdateFcmRequest
import com.example.diplom.model.data.sendfcm.UpdateFcmResponse
import com.example.diplom.model.data.user.UserRequest
import com.example.diplom.model.data.user.UserResponse
import com.example.diplom.model.data.verification.VerificationRequest
import com.example.diplom.model.data.verification.VerificationResponse
import com.example.diplom.model.data.sendmessage.SendMessageRequest
import com.example.diplom.model.data.sendmessage.SendMessageResponse
import com.example.diplom.model.utils.FcmHelper
import com.example.diplom.model.utils.ImageCoder
import com.example.diplom.model.utils.isSuccessfulResponseCode
import com.example.diplom.viewmodel.data.AnnouncementTag
import com.example.diplom.viewmodel.data.Coordinates
import com.example.diplom.viewmodel.data.Helper
import com.example.diplom.viewmodel.data.ItemsType
import com.example.diplom.viewmodel.data.Settings
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class BackConnectionMaster(
    private val spm: SharedPreferencesManager,
    private val imageCoder: ImageCoder,
    private val connection: ConnectionManager,
    private val context: Context
) {

    suspend fun auth(mail: String, pass: String, onSuccess: (AuthenticationResponse?) -> Unit, onFailure: (String?) -> Unit) {
        requestSafetyShell(onFailure) {
            connection.sendPostRequest<AuthenticationRequest, AuthenticationResponse>(
                "login",
                AuthenticationRequest(mail = mail, pass = pass)
            ) { result ->
                processResponse(result, {onFailure(result.errorMessage?.message)}, {
                    spm.userId = result.data?.id
                    spm.token = result.data?.token
                    spm.verified = result.data?.verified == 1
                    onSuccess(result.data)

                    FcmHelper.getFcm {
                        CoroutineScope(Dispatchers.IO).launch {
                            updateFcm(it ?: return@launch, {}, {})
                        }
                    }
                })
            }
        }
    }

    suspend fun registration(
        name: String,
        mail: String,
        pass: String,
        imageUri: Uri,
        onSuccess: (AuthenticationResponse?) -> Unit,
        onFailure: (String?) -> Unit
    ) {
        requestSafetyShell(onFailure) {
            val (image64, imageName) = imageCoder.encodeImage(imageUri)
            val request = RegistrationRequest(
                name = name,
                mail = mail,
                pass = pass,
                imageBase64 = image64,
                imageName = imageName
            )

            connection.sendPostRequest<RegistrationRequest, RegistrationResponse>(
                "create_user",
                request
            ) { result ->
                processResponse(result, {onFailure(result.errorMessage?.message)}, {
                    CoroutineScope(Dispatchers.IO).launch {
                        auth(mail, pass, onSuccess, onFailure)
                    }
                })
            }
        }
    }

    suspend fun checkAccess(onFailure: (String?) -> Unit, onSuccess: (CheckAccessResponse?) -> Unit) {
        requestSafetyShell(onFailure) {
            connection.sendGetRequest<CheckAccessRequest, CheckAccessResponse>(
                "check_access",
                CheckAccessRequest()
            ) { result ->
                processResponse(result, {onFailure(result.errorMessage?.message)}) {
                    spm.verified = true
                    onSuccess(result.data)
                }
            }
        }
    }

    suspend fun verify(code: String, onFailure: (String?) -> Unit, onSuccess: (VerificationResponse?) -> Unit) {
        requestSafetyShell(onFailure) {
            connection.sendPostRequest<VerificationRequest, VerificationResponse>(
                "verification",
                VerificationRequest(code, spm.userId?: return)
            ) { result ->
                processResponse(result, {onFailure(result.errorMessage?.message)}, { onSuccess(result.data) })

                FcmHelper.getFcm {
                    CoroutineScope(Dispatchers.IO).launch {
                        updateFcm(it ?: return@launch, {}, {})
                    }
                }
            }
        }
    }

    suspend fun getUser(
        id: Int,
        onFailure: (String?) -> Unit,
        onSuccess: (UserResponse?) -> Unit
    ) {
        requestSafetyShell(onFailure) {
            connection.sendGetRequest<UserRequest, UserResponse>(
                "get_user",
                UserRequest(id)
            ) { result ->
                processResponse(result, {onFailure(result.errorMessage?.message)}, { onSuccess(result.data) })
            }
        }
    }

    suspend fun createAnnouncement(
        title: String,
        description: String,
        tag: AnnouncementTag,
        type: ItemsType,
        location: Coordinates,
        date: Long,
        imageUri: Uri,
        reward: Int?,
        onFailure: (String?) -> Unit,
        onSuccess: (CreateAnnouncementResponse?) -> Unit
    ) {
        requestSafetyShell(onFailure) {
            val (image64, imageName) = imageCoder.encodeImage(imageUri)
            val request = CreateAnnouncementRequest(
                title = title,
                description = description,
                tag = tag.getString(),
                type = type.name,
                address = location.address,
                latitude = location.latitude,
                longitude = location.longitude,
                date = Helper.formatMillisToDateForBack(date),
                imageBase64 = image64,
                imageName = imageName,
                reward = reward
            )

            connection.sendPostRequest<CreateAnnouncementRequest, CreateAnnouncementResponse>(
                "create_announcement",
                request
            ) { result ->
                processResponse(result, {onFailure(result.errorMessage?.message)}, { onSuccess(result.data) })
            }
        }
    }

    suspend fun getAnnouncement(
        id: Int,
        onFailure: (String?) -> Unit,
        onSuccess: (AnnouncementResponse?) -> Unit
    ) {
        requestSafetyShell(onFailure) {
            connection.sendGetRequest<AnnouncementRequest, AnnouncementResponse>(
                "get_announcement",
                AnnouncementRequest(id)
            ) { result ->
                processResponse(result, {onFailure(result.errorMessage?.message)}, { onSuccess(result.data) })
            }
        }
    }

    suspend fun searchAnnouncements(
        query: String,
        settings: Settings,
        onFailure: (String?) -> Unit,
        onSuccess: (SearchAnnouncementsResponse?) -> Unit
    ) {
        requestSafetyShell(onFailure) {
            val request = SearchAnnouncementsRequest(
                query = query,
                tag = settings.tag?.getString(),
                type = settings.type?.name,
                latitude = settings.location?.latitude,
                longitude = settings.location?.longitude
            )
            connection.sendPostRequest<SearchAnnouncementsRequest, SearchAnnouncementsResponse>(
                "search_announcement",
                request
            ) { result ->
                processResponse(result, {onFailure(result.errorMessage?.message)}, { onSuccess(result.data) })
            }
        }
    }

    suspend fun getChats(
        onFailure: (String?) -> Unit,
        onSuccess: (ChatsResponse?) -> Unit
    ) {
        requestSafetyShell(onFailure) {
            connection.sendGetRequest<ChatsRequest, ChatsResponse>(
                "get_chats",
                ChatsRequest()
            ) { result ->
                processResponse(result, { onFailure(result.errorMessage?.message) }, { onSuccess(result.data) })
            }
        }
    }

    suspend fun getChat(
        id: Int,
        onFailure: (String?) -> Unit,
        onSuccess: (ChatResponse?) -> Unit
    ) {
        requestSafetyShell(onFailure) {
            connection.sendGetRequest<ChatRequest, ChatResponse>(
                "get_chat",
                ChatRequest(id)
            ) { result ->
                processResponse(result, { onFailure(result.errorMessage?.message) }, { onSuccess(result.data) })
            }
        }
    }

    suspend fun sendMessage(
        text: String,
        chat: Int,
        onFailure: (String?) -> Unit,
        onSuccess: (SendMessageResponse?) -> Unit
    ) {
        requestSafetyShell(onFailure) {
            connection.sendPostRequest<SendMessageRequest, SendMessageResponse>(
                "send_message",
                SendMessageRequest(text, chat)
            ) { result ->
                processResponse(result, { onFailure(result.errorMessage?.message) }, { onSuccess(result.data) })
            }
        }
    }

    suspend fun createChat(
        announcement: Int,
        onFailure: (String?) -> Unit,
        onSuccess: (CreateChatResponse?) -> Unit
    ) {
        requestSafetyShell(onFailure) {
            connection.sendPostRequest<CreateChatRequest, CreateChatResponse>(
                "create_chat",
                CreateChatRequest(announcement)
            ) { result ->
                processResponse(result, { onFailure(result.errorMessage?.message) }, { onSuccess(result.data) })
            }
        }
    }

    suspend fun updateFcm(
        fcm: String,
        onFailure: (String?) -> Unit,
        onSuccess: (UpdateFcmResponse?) -> Unit
    ) {
        requestSafetyShell(onFailure) {
            connection.sendPostRequest<UpdateFcmRequest, UpdateFcmResponse>(
                "update_fcm",
                UpdateFcmRequest(fcm)
            ) { result ->
                processResponse(result, { onFailure(result.errorMessage?.message) }, { onSuccess(result.data) })
            }
        }
    }

    suspend fun deleteAnnouncement(
        announcement: Int,
        onFailure: (String?) -> Unit,
        onSuccess: (DeleteAnnouncementResponse?) -> Unit
    ) {
        requestSafetyShell(onFailure) {
            connection.sendDeleteRequest<DeleteAnnouncementRequest, DeleteAnnouncementResponse>(
                "delete_announcement",
                DeleteAnnouncementRequest(announcement)
            ) { result ->
                processResponse(result, { onFailure(result.errorMessage?.message) }, { onSuccess(result.data) })
            }
        }
    }

    suspend fun notifyMe(onFailure: (String?) -> Unit, onSuccess: (NotifyMeResponse?) -> Unit) {
        requestSafetyShell(onFailure) {
            connection.sendGetRequest<NotifyMeRequest, NotifyMeResponse>(
                "notify_me",
                NotifyMeRequest()
            ) { result ->
                processResponse(result, {onFailure(result.errorMessage?.message)}) {
                    spm.verified = true
                    onSuccess(result.data)
                }
            }
        }
    }

    private fun <T : ServerResponse> processResponse(
        result: ResponseWithCode<T>,
        onFailure: () -> Unit,
        onSuccess: () -> Unit
    ) {
        if (result.code.isSuccessfulResponseCode())
            onSuccess()
        else {
            when (result.code) {
                401 -> spm.token = null
                403 -> spm.verified = false
            }
            onFailure()
        }
    }

    private inline fun requestSafetyShell(onFailure: (String) -> Unit = {}, request: () -> Unit) {
        try {
            request()
        } catch (e: Exception) {
            e.printStackTrace()
            onFailure(context.getString(R.string.message_connection_error))
        }
    }
}