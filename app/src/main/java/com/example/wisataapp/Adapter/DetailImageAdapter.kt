
package com.example.wisataapp.Adapter

import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.wisataapp.databinding.ItemDetailImageBinding
import java.io.File

class DetailImageAdapter(
    private val gambarPaths: List<String>,
    private val gambarList: List<Int>
) : RecyclerView.Adapter<DetailImageAdapter.ImageViewHolder>() {

    private val daftarFotoGaleri = gambarPaths.filter {
        it.isNotBlank() && File(it).exists()
    }

    private val menggunakanFotoGaleri = daftarFotoGaleri.isNotEmpty()

    val jumlahGambar: Int
        get() {
            return if (menggunakanFotoGaleri) {
                daftarFotoGaleri.size
            } else {
                gambarList.size
            }
        }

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

    override fun onBindViewHolder(
        holder: ImageViewHolder,
        position: Int
    ) {

        if (menggunakanFotoGaleri) {

            val fileFoto = File(daftarFotoGaleri[position])

            holder.binding.ivDetailImage.setImageURI(
                Uri.fromFile(fileFoto)
            )

        } else if (gambarList.isNotEmpty()) {

            holder.binding.ivDetailImage.setImageResource(
                gambarList[position]
            )
        }
    }

    override fun getItemCount(): Int {
        return jumlahGambar
    }
}
