package com.example.giziwatch.ui.inputdata

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.giziwatch.R
import com.example.giziwatch.data.Anak
import com.example.giziwatch.databinding.ActivityInputDataAnakBinding
import com.example.giziwatch.ui.outputdata.OutputDataAnakActivity
import com.example.giziwatch.ui.notifications.NotifikasiActivity
import com.example.giziwatch.ui.growthchart.GrafikPertumbuhanActivity
import com.example.giziwatch.ui.profile.ProfilActivity
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.floor

/**
 * InputDataAnakActivity.kt
 *
 * Activity ini bertanggung jawab untuk mengelola formulir input data anak
 * dan menyimpannya ke Firebase Firestore.
 */
class InputDataAnakActivity : AppCompatActivity() {

    private lateinit var binding: ActivityInputDataAnakBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore
    private var selectedGender: String? = null
    private var tanggalLahir: Date? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityInputDataAnakBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inisialisasi Firebase
        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        binding.toolbar.setNavigationOnClickListener {
            onBackPressed()
        }

        binding.tilBirthdate.setEndIconOnClickListener {
            showDatePicker()
        }

        binding.btnMale.setOnClickListener {
            selectGender("Male")
        }
        binding.btnFemale.setOnClickListener {
            selectGender("Female")
        }

        binding.btnSubmit.setOnClickListener {
            handleSubmit()
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_beranda -> true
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

        binding.bottomNavigation.selectedItemId = R.id.nav_beranda
    }

    private fun showDatePicker() {
        val datePicker = MaterialDatePicker.Builder.datePicker()
            .setTitleText("Pilih tanggal lahir")
            .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
            .build()

        datePicker.show(supportFragmentManager, "DATE_PICKER")

        datePicker.addOnPositiveButtonClickListener { selection ->
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            binding.etBirthdate.setText(sdf.format(selection))
            tanggalLahir = Date(selection)
        }
    }

    private fun selectGender(gender: String) {
        selectedGender = gender
        binding.btnMale.isSelected = (gender == "Male")
        binding.btnFemale.isSelected = (gender == "Female")
    }

    private fun handleSubmit() {
        val name = binding.etChildName.text.toString().trim()
        val beratText = binding.etWeight.text.toString().trim().replace(',', '.')
        val tinggiText = binding.etHeight.text.toString().trim().replace(',', '.')
        val userId = auth.currentUser?.uid

        val weight = beratText.toDoubleOrNull()
        val height = tinggiText.toDoubleOrNull()

        if (name.isEmpty() || tanggalLahir == null || weight == null || height == null || selectedGender.isNullOrEmpty() || userId == null) {
            Toast.makeText(this, "Mohon lengkapi semua data.", Toast.LENGTH_SHORT).show()
        } else {
            // Logika perhitungan status gizi (disederhanakan untuk demo)
            val usiaBulan = hitungUsiaDalamBulan(tanggalLahir!!)
            val statusGizi = hitungStatusGizi(weight, height, usiaBulan, selectedGender!!)
            val saran = getSaranBerdasarkanStatus(statusGizi)

            // Simpan data ke Firestore
            val anak = Anak(
                nama = name,
                tanggalLahir = tanggalLahir,
                berat = weight,
                tinggi = height,
                jenisKelamin = selectedGender!!,
                userId = userId
            )

            db.collection("anak")
                .add(anak)
                .addOnSuccessListener {
                    Toast.makeText(this, "Data anak berhasil disimpan!", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this, OutputDataAnakActivity::class.java)
                    intent.putExtra("NAMA_ANAK", name)
                    intent.putExtra("STATUS_GIZI", statusGizi)
                    intent.putExtra("SARAN_GIZI", saran)
                    startActivity(intent)
                }
                .addOnFailureListener { e ->
                    Toast.makeText(this, "Gagal menyimpan data: ${e.message}", Toast.LENGTH_SHORT).show()
                }
        }
    }

    /**
     * Menghitung usia anak dalam bulan dari tanggal lahir.
     */
    private fun hitungUsiaDalamBulan(tanggalLahir: Date): Int {
        val today = Calendar.getInstance()
        val birthDate = Calendar.getInstance()
        birthDate.time = tanggalLahir

        var years = today.get(Calendar.YEAR) - birthDate.get(Calendar.YEAR)
        var months = today.get(Calendar.MONTH) - birthDate.get(Calendar.MONTH)
        if (months < 0 || (months == 0 && today.get(Calendar.DAY_OF_MONTH) < birthDate.get(Calendar.DAY_OF_MONTH))) {
            years--
            months += 12
        }
        return years * 12 + months
    }

    /**
     * Menghitung status gizi berdasarkan berat, tinggi, usia, dan gender.
     * Logika ini disederhanakan dan menggunakan dummy data.
     */
    private fun hitungStatusGizi(berat: Double, tinggi: Double, usiaBulan: Int, gender: String): String {
        // Logika Z-score yang sebenarnya akan diimplementasikan di sini
        // Contoh: Ambil rata-rata dan standar deviasi dari data WHO
        // val zScoreBBperU = (berat - rataRataBerat) / standarDeviasiBerat

        // Untuk demo, kita kembalikan status statis
        return "Normal"
    }

    /**
     * Mengembalikan saran berdasarkan status gizi.
     * Logika ini disederhanakan untuk demo.
     */
    private fun getSaranBerdasarkanStatus(statusGizi: String): String {
        return when (statusGizi) {
            "Gizi Kurang", "Gizi Buruk" -> "Saran: Tingkatkan asupan protein dan karbohidrat. Konsultasikan dengan ahli gizi."
            "Gizi Lebih", "Obesitas" -> "Saran: Jaga pola makan seimbang dan tingkatkan aktivitas fisik."
            else -> "Saran: Pertahankan pola makan sehat dan seimbang. Rutin periksa ke dokter anak."
        }
    }
}
