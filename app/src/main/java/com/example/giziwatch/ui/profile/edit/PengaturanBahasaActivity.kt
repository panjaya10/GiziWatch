package com.example.giziwatch.ui.profile.edit

import android.os.Bundle
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import com.example.giziwatch.databinding.ActivityPengaturanBahasaBinding

class PengaturanBahasaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPengaturanBahasaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPengaturanBahasaBinding.inflate(layoutInflater)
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

        // Mengatur listener untuk tombol "Simpan"
        binding.btnSaveLanguage.setOnClickListener {
            val selectedLanguageId = binding.rgLanguages.checkedRadioButtonId
            if (selectedLanguageId != -1) {
                val selectedLanguage = when (selectedLanguageId) {
                    binding.rbIndonesia.id -> "Indonesia"
                    binding.rbEnglish.id -> "English"
                    else -> "Unknown"
                }
                // Tambahkan logika untuk menyimpan pilihan bahasa
                Toast.makeText(this, "Bahasa berhasil diubah menjadi $selectedLanguage.", Toast.LENGTH_SHORT).show()
                finish() // Kembali ke halaman sebelumnya
            } else {
                Toast.makeText(this, "Silakan pilih bahasa terlebih dahulu.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
