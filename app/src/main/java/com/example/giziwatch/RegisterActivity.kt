package com.example.giziwatch.ui.register

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.giziwatch.databinding.ActivityRegisterBinding
import com.example.giziwatch.ui.login.LoginActivity
import com.google.firebase.auth.FirebaseAuth // Import Firebase Auth

/**
 * RegisterActivity.kt
 *
 * Activity ini bertanggung jawab untuk mengelola pendaftaran pengguna baru
 * menggunakan Firebase Authentication.
 *
 * @property binding Objek View Binding untuk mengakses elemen UI pada layout.
 */
class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var auth: FirebaseAuth // Inisialisasi Firebase Auth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance() // Dapatkan instance Firebase Auth

        // Pastikan ID di layout XML Anda adalah 'btnRegister'
        binding.btnRegister.setOnClickListener {
            performRegistration()
        }
    }

    /**
     * Fungsi untuk melakukan pendaftaran pengguna.
     * Menggunakan Firebase Auth untuk membuat akun baru.
     */
    private fun performRegistration() {
        // Pastikan ID di layout XML Anda adalah 'etEmail' dan 'etPassword'
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Email dan password tidak boleh kosong.", Toast.LENGTH_SHORT).show()
        } else {
            // Menggunakan Firebase Auth untuk membuat pengguna baru
            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        // Pendaftaran berhasil, arahkan pengguna ke halaman login
                        Toast.makeText(this, "Pendaftaran berhasil!", Toast.LENGTH_SHORT).show()
                        val intent = Intent(this, LoginActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        // Pendaftaran gagal, tampilkan pesan error
                        Toast.makeText(this, "Pendaftaran gagal: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                }
        }
    }
}
