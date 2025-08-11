package com.example.giziwatch.ui.notifications

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.giziwatch.data.Notifikasi
import com.example.giziwatch.databinding.ItemNotifikasiBinding

/**
 * NotifikasiAdapter.kt
 *
 * Adapter ini berfungsi untuk mengikat data Notifikasi ke dalam tampilan item
 * di RecyclerView.
 *
 * @property notifikasiList Daftar data notifikasi yang akan ditampilkan.
 */
class NotifikasiAdapter(private val notifikasiList: List<Notifikasi>) :
    RecyclerView.Adapter<NotifikasiAdapter.NotifikasiViewHolder>() {

    class NotifikasiViewHolder(val binding: ItemNotifikasiBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotifikasiViewHolder {
        val binding = ItemNotifikasiBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return NotifikasiViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NotifikasiViewHolder, position: Int) {
        val notifikasi = notifikasiList[position]
        holder.binding.tvTanggal.text = notifikasi.tanggal
        holder.binding.tvPosyandu.text = notifikasi.posyandu

        Glide.with(holder.itemView.context)
            .load(notifikasi.imageUrl)
            .into(holder.binding.ivIllustration)

        // Mengatur listener untuk tombol "Lihat Detail"
        holder.binding.btnLihatDetail.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailNotifikasiActivity::class.java)
            // Mengirim seluruh objek notifikasi ke halaman detail
            intent.putExtra("notifikasi_data", notifikasi)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = notifikasiList.size
}
