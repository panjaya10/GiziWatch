package com.example.giziwatch.data

import com.google.firebase.firestore.DocumentId // Tambahkan impor ini
import java.util.Date

/**
 * Data class ini merepresentasikan data anak yang akan disimpan di Firestore.
 * @property id ID dokumen dari Firestore.
 * @property nama Nama anak.
 * @property tanggalLahir Tanggal lahir anak.
 * @property berat Berat badan anak.
 * @property tinggi Tinggi badan anak.
 * @property jenisKelamin Jenis kelamin anak.
 * @property userId ID pengguna yang memiliki data anak ini.
 */
data class Anak(
    @DocumentId val id: String = "",
    val nama: String = "",
    val tanggalLahir: Date? = null,
    val berat: Double = 0.0,
    val tinggi: Double = 0.0,
    val jenisKelamin: String = "",
    val userId: String = ""
)
