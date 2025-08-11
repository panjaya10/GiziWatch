package com.example.giziwatch.ui.outputdata

import android.content.Intent
import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import com.example.giziwatch.R // Mengimpor kelas R untuk mengakses resource, termasuk ID
import com.example.giziwatch.databinding.ActivityOutputDataAnakBinding
import com.example.giziwatch.ui.growthchart.GrafikPertumbuhanActivity
import com.example.giziwatch.ui.notifications.NotifikasiActivity
import com.example.giziwatch.ui.profile.ProfilActivity

/**
 * OutputDataAnakActivity.kt
 *
 * Activity ini berfungsi untuk menampilkan hasil analisis data anak.
 * Misalnya, status gizi dan saran yang relevan.
 *
 * @property binding Objek View Binding untuk mengakses elemen UI pada layout.
 */
class OutputDataAnakActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOutputDataAnakBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOutputDataAnakBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mengatur listener untuk tombol "Back" di toolbar.
        // Menggunakan OnBackPressedCallback yang lebih modern
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                finish()
            }
        })
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Menerima data dari Intent sebelumnya
        val statusGizi = intent.getStringExtra("STATUS_GIZI")
        val namaAnak = intent.getStringExtra("NAMA_ANAK")

        // Menampilkan data yang diterima.
        if (statusGizi != null) {
            binding.tvStatusGiziResult.text = statusGizi
        }
        // Asumsi saran adalah statis untuk demo
        // Menggunakan resource string untuk mengatasi peringatan hardcoded text
        binding.tvSaranText.text = getString(R.string.saran_text)

        // Mengatur listener untuk Bottom Navigation View.
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_beranda -> {
                    // Logika navigasi ke halaman Beranda
                    true
                }
                R.id.nav_riwayat -> {
                    startActivity(Intent(this, GrafikPertumbuhanActivity::class.java))
                    true
                }
                R.id.nav_notifikasi -> {
                    startActivity(Intent(this, NotifikasiActivity::class.java))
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
