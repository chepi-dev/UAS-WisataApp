
package com.example.wisataapp.Helper

import android.net.Uri
import android.widget.ImageView
import com.example.wisataapp.Model.Wisata
import java.io.File

object WisataImageHelper {

    fun tampilkanGambar(
        imageView: ImageView,
        wisata: Wisata
    ) {

        // Mengambil foto pertama dari daftar galeri
        val pathFoto = if (wisata.gambarPaths.isNotEmpty()) {
            wisata.gambarPaths.first()
        } else {
            wisata.gambarPath
        }

        if (!pathFoto.isNullOrEmpty()) {

            val fileFoto = File(pathFoto)

            if (fileFoto.exists()) {

                imageView.setImageURI(Uri.fromFile(fileFoto))

            } else {

                imageView.setImageResource(wisata.gambarResId)
            }

        } else {

            imageView.setImageResource(wisata.gambarResId)
        }
    }
}
