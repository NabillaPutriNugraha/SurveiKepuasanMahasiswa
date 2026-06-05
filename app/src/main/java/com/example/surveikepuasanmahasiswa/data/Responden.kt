package com.example.surveikepuasanmahasiswa.data

data class Responden(
    val id: Int,
    val namaFakultas: String,
    val namaUniversitas: String,
    val logoResId: Int,
    val fotoFasilitas: List<Int>,
    val deskripsi: String,
    var rating: Int = 0
)