package com.example.wisataapp.Model

data class Order(
    val bookingCode: String,
    val userEmail: String,
    val namaPemesan: String = "",
    val wisataId: Int,
    val wisataNama: String,
    val wisataLokasi: String,
    val gambarResId: Int,
    val tanggalKunjungan: String,
    val jumlahTiket: Int,
    val totalBayar: Long,
    val metodeBayar: String,
    val status: String = "Aktif",
    val rating: Float = 0f,
    val ulasan: String = "",
    val gambarPath: String? = null
)