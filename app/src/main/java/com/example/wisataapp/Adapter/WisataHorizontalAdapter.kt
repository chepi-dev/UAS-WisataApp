
package com.example.wisataapp.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.databinding.ItemWisataHorizontalBinding

class WisataHorizontalAdapter(
    private val listWisata: List<Wisata>,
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

            ivRecommendation.setImageResource(wisata.gambarResId)
            tvRecommendationName.text = wisata.nama
            tvRecommendationLocation.text = wisata.lokasi
            tvRecommendationPrice.text = wisata.hargaTiket

            root.setOnClickListener {
                onItemClick(wisata)
            }
        }
    }

    override fun getItemCount(): Int {
        return listWisata.size
    }
}
