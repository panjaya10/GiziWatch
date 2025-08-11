package com.example.giziwatch.ui.profile.edit

import android.os.Bundle
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import com.example.giziwatch.databinding.ActivityUbahKataSandiBinding
import com.example.giziwatch.R

class UbahKataSandiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUbahKataSandiBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUbahKataSandiBinding.inflate(layoutInflater)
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

        // Mengatur listener untuk tombol "Simpan Kata Sandi"
        binding.btnSavePassword.setOnClickListener {
            // Dapatkan input pengguna
            val oldPassword = binding.etOldPassword.text.toString()
            val newPassword = binding.etNewPassword.text.toString()
            val confirmPassword = binding.etConfirmPassword.text.toString()

            // Lakukan validasi input
            if (oldPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Semua kolom harus diisi.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (newPassword != confirmPassword) {
                Toast.makeText(this, "Kata sandi baru tidak cocok.", Toast.LENGTH_SHORT).show()
            } else {
                // Tambahkan logika untuk memperbarui kata sandi di sini
                // Misalnya, panggil API atau fungsi database
                Toast.makeText(this, "Kata sandi berhasil diubah.", Toast.LENGTH_SHORT).show()
                finish() // Kembali ke halaman sebelumnya
            }
        }
    }
}
