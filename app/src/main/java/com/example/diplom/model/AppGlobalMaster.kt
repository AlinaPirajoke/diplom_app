package com.example.diplom.model

import com.example.diplom.viewmodel.data.ERROR_ID

class AppGlobalMaster(private val spm: SharedPreferencesManager) {

    fun exitFromAccount(){
        spm.userId = ERROR_ID
    }
}