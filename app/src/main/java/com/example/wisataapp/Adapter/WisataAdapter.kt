
package com.example.wisataapp.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.wisataapp.Helper.WisataImageHelper
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.databinding.ItemWisataBinding

class WisataAdapter(
    private var listWisata: List<Wisata>,
    private val onItemClick: (Wisata) -> Unit
) : RecyclerView.Adapter<WisataAdapter.WisataViewHolder>() {

    inner class WisataViewHolder(val binding: ItemWisataBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): WisataViewHolder {

        val binding = ItemWisataBinding.inflate(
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
            WisataImageHelper.tampilkanGambar(ivWisata, wisata)

            tvRating.text = wisata.rating
            tvNamaWisata.text = wisata.nama
            tvHargaTiket.text = wisata.hargaTiket
            tvLokasi.text = wisata.lokasi

            root.setOnClickListener {
                onItemClick(wisata)
            }
        }
    }

    override fun getItemCount(): Int {
        return listWisata.size
    }

    fun updateData(newList: List<Wisata>) {
        listWisata = newList
        notifyDataSetChanged()
    }
}
