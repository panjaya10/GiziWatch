package com.example.giziwatch.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Data class ini merepresentasikan satu item notifikasi jadwal Posyandu.
 * @property tanggal Tanggal jadwal Posyandu.
 * @property posyandu Nama Posyandu.
 * @property imageUrl URL gambar ilustrasi (untuk demo, kita akan menggunakan drawable).
 */
@Parcelize
data class Notifikasi(
    val tanggal: String,
    val posyandu: String,
    val imageUrl: String
) : Parcelable