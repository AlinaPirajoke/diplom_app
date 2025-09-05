package com.example.diplom.view.utils

import androidx.compose.runtime.Composable
import com.example.diplom.R
import com.example.diplom.viewmodel.data.AnnouncementTag

@Composable
fun AnnouncementTag.toStringRes() =
    when (this) {
        is AnnouncementTag.Other -> R.string.text_tag_other
        is AnnouncementTag.Keys -> R.string.text_tag_keys
        is AnnouncementTag.Docs -> R.string.text_tag_docs
        is AnnouncementTag.Gadget -> R.string.text_tag_gadget
        is AnnouncementTag.Jewelry -> R.string.text_tag_jewelry
        is AnnouncementTag.Clothing -> R.string.text_tag_clothing
    }
