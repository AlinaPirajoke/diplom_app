package com.example.diplom.di

import com.example.diplom.model.AppGlobalMaster
import com.example.diplom.model.ConnectionManager
import com.example.diplom.model.BackConnectionMaster
import com.example.diplom.model.SharedPreferencesManager
import com.example.diplom.model.utils.ImageCoder
import com.example.diplom.viewmodel.AnnouncementViewModel
import com.example.diplom.viewmodel.AuthorizationViewModel
import com.example.diplom.viewmodel.ChatViewModel
import com.example.diplom.viewmodel.ChatsViewModel
import com.example.diplom.viewmodel.CreateAnnouncementViewModel
import com.example.diplom.viewmodel.FoundItemsViewModel
import com.example.diplom.viewmodel.LostItemsViewModel
import com.example.diplom.viewmodel.ProfileViewModel
import com.example.diplom.viewmodel.RegistrationViewModel
import com.example.diplom.viewmodel.VerificationViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.module.Module
import org.koin.dsl.module

val appModule = module {
    model()
    viewmodel()
}

private fun Module.model(){
    single<SharedPreferencesManager> {
        SharedPreferencesManager(get())
    }
    single<ConnectionManager> {
        ConnectionManager(get())
    }
    single<BackConnectionMaster> {
        BackConnectionMaster(get(), get(), get(), get())
    }
    single<ImageCoder> {
        ImageCoder(get())
    }
    single<AppGlobalMaster> {
        AppGlobalMaster(get())
    }
}

private fun Module.viewmodel(){
    viewModel<AnnouncementViewModel> {
        AnnouncementViewModel(get(), get())
    }
    viewModel<AuthorizationViewModel> {
        AuthorizationViewModel(get())
    }
    viewModel<ChatsViewModel> {
        ChatsViewModel(get())
    }
    viewModel<ChatViewModel> {
        ChatViewModel(get())
    }
    viewModel<CreateAnnouncementViewModel> {
        CreateAnnouncementViewModel(get())
    }
    viewModel<FoundItemsViewModel> {
        FoundItemsViewModel(get())
    }
    viewModel<LostItemsViewModel> {
        LostItemsViewModel(get())
    }
    viewModel<ProfileViewModel> {
        ProfileViewModel(get(), get(), get())
    }
    viewModel<RegistrationViewModel> {
        RegistrationViewModel(get())
    }
    viewModel<VerificationViewModel> {
        VerificationViewModel(get())
    }
}