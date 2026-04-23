package com.example.a214592_mohamadkhairihafizi_mrnelson_lab04.model

import androidx.compose.ui.graphics.Color

data class NewsItemData(
    val id: Int,
    val imageRes: Int,
    val status: String,
    //val statusColor: Color,
    val title: String,
    val description: String = "Sila klik pautan untuk membaca artikel penuh mengenai berita ini untuk memastikan kesahihannya."
)