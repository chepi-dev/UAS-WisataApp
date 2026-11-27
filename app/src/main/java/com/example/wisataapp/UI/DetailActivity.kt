
package com.example.wisataapp.UI

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private lateinit var wisata: Wisata

    // Penyimpanan data favorit
    private val preferences by lazy {
        getSharedPreferences("wisata_preferences", MODE_PRIVATE)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mengambil data wisata dari MainActivity
        val dataWisata = intent.getParcelableExtra<Wisata>("EXTRA_WISATA")

        if (dataWisata == null) {
            Toast.makeText(
                this,
                "Data wisata tidak ditemukan",
                Toast.LENGTH_SHORT
            ).show()

            finish()
            return
        }

        wisata = dataWisata

        // Menampilkan data wisata
        tampilkanDetailWisata()

        // Mengatur kondisi tombol favorit
        aturTombolFavorit()

        // Tombol kembali
        binding.btnBack.setOnClickListener {
            finish()
        }

        // Tombol membuka Google Maps
        binding.btnOpenMaps.setOnClickListener {
            bukaGoogleMaps()
        }

        // Tombol membagikan lokasi
        binding.btnShareLocation.setOnClickListener {
            bagikanLokasi()
        }

        // Tombol simpan atau hapus favorit
        binding.btnToggleFavorite.setOnClickListener {
            ubahStatusFavorit()
        }
    }

    // Menampilkan informasi wisata ke halaman detail
    private fun tampilkanDetailWisata() {
        binding.ivDetailWisata.setImageResource(wisata.gambarResId)
        binding.tvDetailNama.text = wisata.nama
        binding.tvDetailLokasi.text = wisata.lokasi

        binding.tvDetailRating.text =
            "★ ${wisata.rating} (${wisata.jumlahUlasan} ulasan)"

        binding.tvDetailKategori.text = "Kategori: ${wisata.kategori}"
        binding.tvDetailHarga.text = "Harga tiket: ${wisata.hargaTiket}"
        binding.tvDetailJam.text = "Jam buka: ${wisata.jamBuka}"
        binding.tvDetailDeskripsi.text = wisata.deskripsi
    }

    // Membuka lokasi wisata di aplikasi peta
    private fun bukaGoogleMaps() {
        val lokasiUri = Uri.parse(wisata.koordinatMaps)
        val intent = Intent(Intent.ACTION_VIEW, lokasiUri)

        try {
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Aplikasi peta tidak ditemukan",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // Membagikan informasi lokasi wisata
    private fun bagikanLokasi() {
        val koordinat = wisata.koordinatMaps
            .substringAfter("geo:")
            .substringBefore("?")

        val linkMaps =
            "https://www.google.com/maps/search/?api=1&query=$koordinat"

        val teksBagikan = """
            Yuk kunjungi ${wisata.nama}!
            Lokasi: ${wisata.lokasi}
            Google Maps: $linkMaps
        """.trimIndent()

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, teksBagikan)
        }

        startActivity(
            Intent.createChooser(intent, "Bagikan lokasi wisata")
        )
    }

    // Memeriksa apakah wisata sudah tersimpan sebagai favorit
    private fun aturTombolFavorit() {
        val favoriteIds = preferences
            .getStringSet("favorite_ids", emptySet())
            ?: emptySet()

        val sudahFavorit = favoriteIds.contains(wisata.id.toString())

        binding.btnToggleFavorite.text = if (sudahFavorit) {
            "Hapus dari Favorit"
        } else {
            "Simpan ke Favorit"
        }
    }

    // Menyimpan atau menghapus wisata dari favorit
    private fun ubahStatusFavorit() {
        val favoriteIds = preferences
            .getStringSet("favorite_ids", emptySet())
            ?.toMutableSet() ?: mutableSetOf()

        val idWisata = wisata.id.toString()

        if (favoriteIds.contains(idWisata)) {
            favoriteIds.remove(idWisata)

            binding.btnToggleFavorite.text = "Simpan ke Favorit"

            Toast.makeText(
                this,
                "Wisata dihapus dari favorit",
                Toast.LENGTH_SHORT
            ).show()

        } else {
            favoriteIds.add(idWisata)

            binding.btnToggleFavorite.text = "Hapus dari Favorit"

            Toast.makeText(
                this,
                "Wisata berhasil disimpan",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Menyimpan perubahan ke SharedPreferences
        preferences.edit()
            .putStringSet("favorite_ids", favoriteIds)
            .apply()
    }
}
