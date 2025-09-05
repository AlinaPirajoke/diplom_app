package com.example.diplom.viewmodel

import com.example.diplom.model.BackConnectionMaster
import com.example.diplom.viewmodel.data.ItemsType

class FoundItemsViewModel(back: BackConnectionMaster): DefaultItemsViewModel(back) {

    init {
        setType(ItemsType.Found)
    }
}