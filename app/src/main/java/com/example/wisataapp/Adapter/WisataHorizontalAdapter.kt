
package com.example.wisataapp.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.wisataapp.Helper.WisataImageHelper
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.databinding.ItemWisataHorizontalBinding
import java.text.NumberFormat
import java.util.Locale

class WisataHorizontalAdapter(
    private var listWisata: List<Wisata>,
    private val onItemClick: (Wisata) -> Unit
) : RecyclerView.Adapter<WisataHorizontalAdapter.WisataViewHolder>() {

    inner class WisataViewHolder(
        val binding: ItemWisataHorizontalBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): WisataViewHolder {

        val binding = ItemWisataHorizontalBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return WisataViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: WisataViewHolder,
        position: Int
    ) {

        val wisata = listWisata[position]

        with(holder.binding) {

            WisataImageHelper.tampilkanGambar(
                ivRecommendation,
                wisata
            )

            tvRecommendationName.text = wisata.nama
            tvRecommendationLocation.text = wisata.lokasi
            tvRecommendationPrice.text = formatHarga(wisata.hargaTiket)

            // Menampilkan rating wisata
            tvRecommendationRating.text = wisata.rating

            root.setOnClickListener {
                onItemClick(wisata)
            }
        }
    }

    private fun formatHarga(harga: Any?): String {

        val angkaHarga = when (harga) {
            is Number -> harga.toLong()
            else -> harga.toString()
                .filter { it.isDigit() }
                .toLongOrNull()
        }

        if (angkaHarga == null) {
            return "Harga belum tersedia"
        }

        val formatRupiah = NumberFormat.getNumberInstance(
            Locale("id", "ID")
        )

        return "Rp ${formatRupiah.format(angkaHarga)}"
    }

    override fun getItemCount(): Int {
        return listWisata.size
    }

    // Memperbarui daftar wisata
    fun updateData(newList: List<Wisata>) {
        listWisata = newList
        notifyDataSetChanged()
    }
}
