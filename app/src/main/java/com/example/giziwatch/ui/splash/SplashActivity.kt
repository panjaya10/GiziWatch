package com.example.giziwatch.ui.splash

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.giziwatch.databinding.ActivitySplashBinding
import com.example.giziwatch.ui.login.LoginActivity
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * SplashActivity.kt
 *
 * Activity ini berfungsi sebagai layar pembuka (splash screen) untuk aplikasi.
 * Layar ini akan menampilkan logo dan nama aplikasi selama beberapa detik
 * sebelum mengarahkan pengguna ke halaman login.
 *
 * @property binding Objek View Binding untuk mengakses elemen UI pada layout.
 */
class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Menggunakan View Binding untuk mengikat layout dengan kode.
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Menggunakan lifecycleScope untuk meluncurkan coroutine yang aman untuk lifecycle Activity.
        // Ini memastikan tugas dijalankan hanya saat Activity aktif.
        lifecycleScope.launch {
            // Memberikan jeda selama 3000 milidetik (3 detik) sebelum navigasi.
            // Anda bisa menyesuaikan durasi jeda ini sesuai kebutuhan.
            delay(3000)

            // Membuat Intent untuk berpindah dari SplashActivity ke LoginActivity.
            val intent = Intent(this@SplashActivity, LoginActivity::class.java)
            startActivity(intent)

            // Mengakhiri (finish) SplashActivity agar pengguna tidak bisa kembali ke layar ini
            // dengan menekan tombol "Back".
            finish()
        }
    }
}
