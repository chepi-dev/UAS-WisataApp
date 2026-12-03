
package com.example.wisataapp.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.wisataapp.databinding.ItemDetailImageBinding

class DetailImageAdapter(
    private val gambarList: List<Int>
) : RecyclerView.Adapter<DetailImageAdapter.ImageViewHolder>() {

    inner class ImageViewHolder(
        val binding: ItemDetailImageBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ImageViewHolder {
        val binding = ItemDetailImageBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ImageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        val gambar = gambarList[position]
        holder.binding.ivDetailImage.setImageResource(gambar)
    }

    override fun getItemCount(): Int {
        return gambarList.size
    }
}
