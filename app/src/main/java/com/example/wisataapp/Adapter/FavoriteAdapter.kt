
package com.example.wisataapp.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.wisataapp.Helper.WisataImageHelper
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.R

class FavoriteAdapter(
    private var daftarWisata: List<Wisata>,
    private val onItemClick: (Wisata) -> Unit,
    private val onFavoriteClick: (Wisata) -> Unit
) : RecyclerView.Adapter<FavoriteAdapter.FavoriteViewHolder>() {

    class FavoriteViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val ivFavoriteImage: ImageView =
            itemView.findViewById(R.id.iv_favorite_image)

        val tvFavoriteName: TextView =
            itemView.findViewById(R.id.tv_favorite_name)

        val tvFavoritePrice: TextView =
            itemView.findViewById(R.id.tv_favorite_price)

        val tvFavoriteRating: TextView =
            itemView.findViewById(R.id.tv_favorite_rating)

        val tvFavoriteHeart: TextView =
            itemView.findViewById(R.id.tv_favorite_heart)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FavoriteViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_favorite, parent, false)

        return FavoriteViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: FavoriteViewHolder,
        position: Int
    ) {
        val wisata = daftarWisata[position]

        WisataImageHelper.tampilkanGambar(
            holder.ivFavoriteImage,
            wisata
        )

        holder.tvFavoriteName.text = wisata.nama
        holder.tvFavoritePrice.text = wisata.hargaTiket
        holder.tvFavoriteRating.text = "★ ${wisata.rating}"

        holder.itemView.setOnClickListener {
            onItemClick(wisata)
        }

        holder.tvFavoriteHeart.setOnClickListener {
            onFavoriteClick(wisata)
        }
    }

    override fun getItemCount(): Int {
        return daftarWisata.size
    }

    fun updateData(dataBaru: List<Wisata>) {
        daftarWisata = dataBaru
        notifyDataSetChanged()
    }
}
