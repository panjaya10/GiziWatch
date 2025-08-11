package com.example.giziwatch.ui.notifications

import android.os.Build
import android.os.Bundle
import android.text.Html
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import com.example.giziwatch.databinding.ActivityDetailNotifikasiBinding
import com.example.giziwatch.data.Notifikasi // Penting: Tambahkan baris impor ini

/**
 * DetailNotifikasiActivity.kt
 *
 * Activity ini menampilkan detail dari sebuah notifikasi,
 * termasuk rekomendasi yang relevan.
 */
class DetailNotifikasiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailNotifikasiBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailNotifikasiBinding.inflate(layoutInflater)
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

        // Menerima data notifikasi dari Intent dengan cara modern
        val notifikasi = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("notifikasi_data", Notifikasi::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("notifikasi_data")
        }

        if (notifikasi != null) {
            // Menampilkan data notifikasi
            binding.tvJadwalPosyandu.text = notifikasi.posyandu
            binding.tvTanggalJadwal.text = notifikasi.tanggal

            // Menampilkan rekomendasi
            binding.tvRekomendasiIsi.text = Html.fromHtml(getRekomendasiHtml(), Html.FROM_HTML_MODE_LEGACY)
        }
    }

    /**
     * Fungsi untuk mendapatkan konten rekomendasi dalam format HTML.
     * Anda bisa memuat ini dari file resource string atau dari database.
     */
    private fun getRekomendasiHtml(): String {
        return """
            <h3>Rekomendasi untuk Jadwal Posyandu Ini:</h3>
            <p>Posyandu kali ini akan berfokus pada <b>penimbangan dan pengukuran</b> untuk memantau pertumbuhan anak Anda. Berikut adalah beberapa tips persiapan:</p>
            <ul>
                <li>Pastikan anak dalam kondisi sehat dan tidak rewel.</li>
                <li>Bawalah buku KMS (Kartu Menuju Sehat) atau buku KIA.</li>
                <li>Jangan lupa bawa mainan favorit anak untuk mengalihkan perhatian.</li>
                <li>Diskusikan dengan petugas kesehatan mengenai perkembangan anak.</li>
            </ul>
            <br/>
            <p><b>Rekomendasi Gizi Tambahan:</b></p>
            <p>Anak Anda perlu mengonsumsi lebih banyak makanan yang kaya akan zat besi, seperti daging merah dan sayuran hijau, untuk mencegah anemia. Selain itu, pastikan asupan vitamin C tercukupi untuk penyerapan zat besi yang lebih baik.</p>
        """
    }
}
