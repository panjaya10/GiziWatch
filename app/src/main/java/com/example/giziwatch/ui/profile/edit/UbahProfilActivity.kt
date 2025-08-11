package com.example.giziwatch.ui.profile.edit

import android.os.Bundle
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import com.example.giziwatch.R
import com.example.giziwatch.databinding.ActivityUbahProfilBinding

class UbahProfilActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUbahProfilBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUbahProfilBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Menggunakan OnBackPressedCallback untuk menangani tombol kembali
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                finish()
            }
        })

        // Mengatur listener untuk tombol "Back" di toolbar.
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Mengatur listener untuk tombol "Simpan Perubahan"
        binding.btnSave.setOnClickListener {
            // Dapatkan input pengguna
            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()

            // Lakukan validasi sederhana
            if (name.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Nama dan email tidak boleh kosong.", Toast.LENGTH_SHORT).show()
            } else {
                // Tambahkan logika untuk memperbarui profil di sini
                // Misalnya, panggil API atau fungsi database
                Toast.makeText(this, "Profil berhasil diubah.", Toast.LENGTH_SHORT).show()
                finish() // Kembali ke halaman sebelumnya
            }
        }
    }
}
