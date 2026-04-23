package com.example.a214592_mohamadkhairihafizi_mrnelson_lab04.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.example.a214592_mohamadkhairihafizi_mrnelson_lab04.R
import com.example.a214592_mohamadkhairihafizi_mrnelson_lab04.model.NewsItemData

class VerifiNewsViewModel : ViewModel() {
    var loggedInUser by mutableStateOf("")
        private set

    var searchQuery by mutableStateOf("")
        private set

    var currentSelectedNews by mutableStateOf<NewsItemData?>(null)
        private set

    fun login(username: String) {
        loggedInUser = username
    }

    fun logout() {
        loggedInUser = ""
    }

    fun updateSearchQuery(query: String) {
        searchQuery = query
    }

    fun selectNewsItem(item: NewsItemData) {
        currentSelectedNews = item
    }

    val allNews = listOf(
        NewsItemData(1, R.drawable.bantuan_tunai, "SAHIH (TRUE)", "Bantuan tunai e-dompet fasa 2 mula disalurkan", "Kerajaan telah mengesahkan bahawa fasa ke-2 akan mula dikreditkan pada hujung bulan ini."),
        NewsItemData(2, R.drawable.berita_tol_percuma, "PALSU (FAKE)", "Dakwaan tol percuma sempena cuti sekolah", "Kementerian Kerja Raya menafikan mesej tular mengenai pemberian tol percuma pada minggu ini."),
        NewsItemData(3, R.drawable.lalu_selat_hormuz, "SAHIH (TRUE)", "Kapal milik Malaysia dibenarkan melalui Selat Hormuz", "Kementerian Luar Negeri mengesahkan laluan kapal dagang Malaysia adalah selamat."),
        NewsItemData(4, R.drawable.harga_petrol, "PALSU (FAKE)", "Maklumat harga minyak yang menggunakan logo TV3", "Pihak TV3 menafikan grafik harga minyak tersebut dikeluarkan oleh pihak mereka."),
        NewsItemData(5, R.drawable.berita_ribut_petir, "PALSU (FAKE)", "Tular mesej amaran ribut petir di WhatsApp: Ini fakta sebenar", "MetMalaysia menyatakan mesej amaran yang tular itu adalah palsu dan disebarkan oleh pihak tidak bertanggungjawab.")
    )
}