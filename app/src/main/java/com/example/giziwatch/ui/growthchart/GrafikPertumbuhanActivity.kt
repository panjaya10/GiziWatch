package com.example.giziwatch.ui.growthchart

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.giziwatch.R
import com.example.giziwatch.data.Anak
import com.example.giziwatch.databinding.ActivityGrafikPertumbuhanBinding
import com.example.giziwatch.ui.notifications.NotifikasiActivity
import com.example.giziwatch.ui.profile.ProfilActivity
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

/**
 * GrafikPertumbuhanActivity.kt
 *
 * Activity ini menampilkan grafik pertumbuhan anak menggunakan library MPAndroidChart.
 */
class GrafikPertumbuhanActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGrafikPertumbuhanBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore
    private val daftarAnak = mutableListOf<Anak>()
    private val namaAnak = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGrafikPertumbuhanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inisialisasi Firebase
        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                finish()
            }
        })
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Ambil data anak dari Firestore
        fetchDataAnak()

        // Mengatur listener untuk Bottom Navigation View.
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_beranda -> true
                R.id.nav_riwayat -> true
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

    private fun fetchDataAnak() {
        val userId = auth.currentUser?.uid
        if (userId != null) {
            db.collection("anak")
                .whereEqualTo("userId", userId)
                .get()
                .addOnSuccessListener { result ->
                    for (document in result) {
                        val anak = document.toObject(Anak::class.java)
                        daftarAnak.add(anak)
                        namaAnak.add(anak.nama)
                    }
                    setupSpinner()
                    loadGrowthChart()
                }
                .addOnFailureListener { exception ->
                    Log.w("GrafikPertumbuhan", "Error getting documents: ", exception)
                }
        }
    }

    private fun setupSpinner() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, namaAnak)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerChild.adapter = adapter
    }

    private fun loadGrowthChart() {
        // Logika untuk memuat data grafik dari daftarAnak
        // Untuk demo, kita masih menggunakan data statis
        val lineEntries: ArrayList<Entry> = ArrayList()
        lineEntries.add(Entry(0f, 90f))
        lineEntries.add(Entry(1f, 92f))
        lineEntries.add(Entry(2f, 91f))

        val lineDataSet = LineDataSet(lineEntries, "Tinggi Badan")
        lineDataSet.color = ContextCompat.getColor(this, R.color.green_primary)
        lineDataSet.valueTextColor = ContextCompat.getColor(this, R.color.black)
        lineDataSet.valueTextSize = 10f
        lineDataSet.setDrawFilled(true)
        lineDataSet.fillColor = ContextCompat.getColor(this, R.color.green_primary)
        lineDataSet.mode = LineDataSet.Mode.CUBIC_BEZIER

        val dataSets: ArrayList<ILineDataSet> = ArrayList()
        dataSets.add(lineDataSet)

        val data = LineData(dataSets)

        binding.growthChart.description.isEnabled = false
        binding.growthChart.legend.isEnabled = false
        binding.growthChart.data = data
        binding.growthChart.invalidate()
    }
}
