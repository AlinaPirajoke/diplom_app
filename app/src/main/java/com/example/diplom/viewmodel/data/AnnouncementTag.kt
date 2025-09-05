package com.example.diplom.viewmodel.data

sealed class AnnouncementTag {
    data object Keys : AnnouncementTag()
    data object Jewelry : AnnouncementTag()
    data object Clothing : AnnouncementTag()
    data object Docs : AnnouncementTag()
    data object Gadget : AnnouncementTag()
    data object Other : AnnouncementTag()

    fun getString(): String =
        when(this){
            is Keys -> "keys"
            is Jewelry -> "jewelry"
            is Clothing -> "clothing"
            is Docs -> "docs"
            is Gadget -> "gadget"
            is Other -> "other"
        }

    companion object {
        fun getTags() = listOf(Keys, Jewelry, Clothing, Docs, Gadget, Other)
    }
}