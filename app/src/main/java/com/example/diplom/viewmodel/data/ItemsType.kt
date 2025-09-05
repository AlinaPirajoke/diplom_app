package com.example.diplom.viewmodel.data

sealed class ItemsType(val name: String) {
    data object Found : ItemsType("found")
    data object Lost : ItemsType("lost")

    data object None : ItemsType("idk")
}

fun String.toItemsType() =
    when(this){
        ItemsType.Found.name -> ItemsType.Found
        ItemsType.Lost.name -> ItemsType.Lost
        else -> ItemsType.None
    }