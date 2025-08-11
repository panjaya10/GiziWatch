package com.example.giziwatch.ui.notifications

import android.content.Intent
import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.giziwatch.R // Mengimpor kelas R untuk mengakses resource, termasuk ID
import com.example.giziwatch.data.Notifikasi // Menggunakan nama kelas yang benar: Notifikasi
import com.example.giziwatch.databinding.ActivityNotifikasiBinding
import com.example.giziwatch.ui.profile.ProfilActivity
import com.example.giziwatch.ui.growthchart.GrafikPertumbuhanActivity

/**
 * NotifikasiActivity.kt
 *
 * Activity ini menampilkan daftar notifikasi jadwal Posyandu menggunakan RecyclerView.
 *
 * @property binding Objek View Binding untuk mengakses elemen UI pada layout.
 */
class NotifikasiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNotifikasiBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNotifikasiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mengatur listener untuk tombol "Back" di toolbar.
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                finish()
            }
        })
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Contoh data notifikasi yang sudah benar.
        // Setiap item adalah objek Notifikasi, bukan Notification.
        val notifikasiList = listOf(
            Notifikasi("12 Mei 2024", "Posyandu Sehat Ceria", "placeholder_url_1"),
            Notifikasi("12 April 2024", "Posyandu Sehat Ceria", "placeholder_url_2")
        )

        // Mengatur RecyclerView
        binding.rvNotifikasi.layoutManager = LinearLayoutManager(this)
        binding.rvNotifikasi.adapter = NotifikasiAdapter(notifikasiList)

        // Mengatur listener untuk Bottom Navigation View.
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_beranda -> {
                    // StartActivity(Intent(this, MainActivity::class.java))
                    true
                }
                R.id.nav_riwayat -> {
                    startActivity(Intent(this, GrafikPertumbuhanActivity::class.java))
                    true
                }
                R.id.nav_notifikasi -> {
                    // Halaman ini sudah aktif
                    true
                }
                R.id.nav_profil -> {
                    startActivity(Intent(this, ProfilActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}
