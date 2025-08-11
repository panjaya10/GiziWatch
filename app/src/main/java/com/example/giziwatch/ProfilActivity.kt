package com.example.giziwatch.ui.profile

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import com.example.giziwatch.R
import com.example.giziwatch.databinding.ActivityProfilBinding
import com.example.giziwatch.ui.growthchart.GrafikPertumbuhanActivity
import com.example.giziwatch.ui.notifications.NotifikasiActivity
import com.example.giziwatch.ui.login.LoginActivity
import com.example.giziwatch.ui.profile.edit.UbahProfilActivity
import com.example.giziwatch.ui.profile.edit.UbahKataSandiActivity
import com.example.giziwatch.ui.profile.edit.PengaturanBahasaActivity


/**
 * ProfilActivity.kt
 *
 * Activity ini menampilkan informasi profil pengguna dan opsi pengaturan akun.
 *
 * @property binding Objek View Binding untuk mengakses elemen UI pada layout.
 */
class ProfilActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfilBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfilBinding.inflate(layoutInflater)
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

        // Mengatur listener untuk opsi-opsi pengaturan akun.
        binding.llUbahProfil.setOnClickListener {
            val intent = Intent(this, UbahProfilActivity::class.java)
            startActivity(intent)
        }

        binding.llUbahKataSandi.setOnClickListener {
            val intent = Intent(this, UbahKataSandiActivity::class.java)
            startActivity(intent)
        }

        binding.llNotifikasi.setOnClickListener {
            val intent = Intent(this, NotifikasiActivity::class.java)
            startActivity(intent)
        }

        binding.llBahasa.setOnClickListener {
            val intent = Intent(this, PengaturanBahasaActivity::class.java)
            startActivity(intent)
        }

        // Mengatur listener untuk tombol "Keluar".
        binding.btnKeluar.setOnClickListener {
            Toast.makeText(this, getString(R.string.logout_success_toast), Toast.LENGTH_SHORT).show()
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // Mengatur listener untuk Bottom Navigation View.
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_beranda -> {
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
                    true
                }
                else -> false
            }
        }
    }
}
