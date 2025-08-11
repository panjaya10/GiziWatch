package com.example.giziwatch.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.giziwatch.databinding.ActivityLoginBinding
import com.example.giziwatch.ui.inputdata.InputDataAnakActivity
import com.example.giziwatch.ui.register.RegisterActivity // Asumsikan ada RegisterActivity

/**
 * LoginActivity.kt
 *
 * Activity ini bertanggung jawab untuk mengelola proses login pengguna.
 * Di sini, pengguna akan memasukkan email dan password mereka.
 *
 * @property binding Objek View Binding untuk mengakses elemen UI pada layout.
 */
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mengatur aksi ketika tombol "Masuk" diklik.
        binding.btnLogin.setOnClickListener {
            performLogin()
        }

        // Mengatur aksi ketika teks "Belum punya akun?" diklik.
        // Di sini kita akan mengarahkan pengguna ke halaman pendaftaran (RegisterActivity).
        binding.tvRegisterLink.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }

    /**
     * Fungsi untuk melakukan validasi input dan proses login.
     * Logika otentikasi nyata (misalnya dengan Firebase Auth) akan ditambahkan di sini.
     */
    private fun performLogin() {
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()

        // Contoh validasi sederhana: memeriksa apakah email dan password tidak kosong.
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Email dan password tidak boleh kosong.", Toast.LENGTH_SHORT).show()
        } else {
            // Logika otentikasi di sini. Untuk saat ini, kita akan
            // menganggap login berhasil dan berpindah ke InputDataAnakActivity.
            Toast.makeText(this, "Login berhasil!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, InputDataAnakActivity::class.java)
            // Tambahkan flag agar pengguna tidak bisa kembali ke halaman login setelah masuk.
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
