
package com.example.wisataapp.UI.user

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.example.wisataapp.Adapter.DetailImageAdapter
import com.example.wisataapp.Data.SessionManager
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.UI.auth.LoginActivity
import com.example.wisataapp.databinding.ActivityDetailBinding
import java.util.Locale

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private lateinit var wisata: Wisata
    private lateinit var adapterGambar: DetailImageAdapter

    private val preferencesName = "wisata_preferences"
    private val favoriteKey = "favorite_ids"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mengambil data wisata
        if (Build.VERSION.SDK_INT >= 33) {
            wisata = intent.getParcelableExtra(
                "EXTRA_WISATA",
                Wisata::class.java
            ) ?: run {
                finish()
                return
            }
        } else {
            @Suppress("DEPRECATION")
            wisata = intent.getParcelableExtra("EXTRA_WISATA") ?: run {
                finish()
                return
            }
        }

        tampilkanInformasi()
        tampilkanGaleri()
        aturFavorit()
        aturTombol()
    }

    // Menampilkan informasi wisata
    private fun tampilkanInformasi() {
        binding.tvDetailNama.text = wisata.nama

        binding.tvDetailKategori.text =
            kategoriIndonesia(wisata.kategori)

        binding.tvDetailLokasi.text = wisata.lokasi
        binding.tvDetailLokasiMaps.text = wisata.lokasi

        binding.tvDetailRating.text =
            "★ ${wisata.rating} (${wisata.jumlahUlasan} ulasan)"

        binding.tvDetailJam.text = wisata.jamBuka
        binding.tvDetailHarga.text = wisata.hargaTiket
        binding.tvDetailHargaBottom.text = wisata.hargaTiket
        binding.tvDetailDeskripsi.text = wisata.deskripsi

        val ratingAngka = wisata.rating
            .toString()
            .replace(",", ".")
            .trim()
            .toFloatOrNull() ?: 0f

        binding.tvDetailRatingBig.text =
            String.format(Locale.US, "%.1f", ratingAngka)

        binding.rbDetailRating.rating = ratingAngka

        binding.tvDetailUlasanCount.text =
            "Berdasarkan ${wisata.jumlahUlasan} ulasan pengunjung"
    }

    // Mengubah kategori database menjadi bahasa Indonesia
    private fun kategoriIndonesia(kategori: String): String {
        return when (kategori.trim().lowercase()) {
            "nature", "alam" -> "Alam"
            "culture", "budaya" -> "Budaya"
            "adventure", "petualangan" -> "Petualangan"
            "culinary", "kuliner" -> "Kuliner"
            else -> kategori
        }
    }

    // Menampilkan galeri gambar wisata
    private fun tampilkanGaleri() {
        val daftarFoto = if (wisata.gambarPaths.isNotEmpty()) {
            wisata.gambarPaths
        } else {
            val fotoPertama = wisata.gambarPath

            if (!fotoPertama.isNullOrEmpty()) {
                arrayListOf(fotoPertama)
            } else {
                arrayListOf()
            }
        }

        adapterGambar = DetailImageAdapter(
            daftarFoto,
            wisata.gambarResIds
        )

        binding.rvDetailImages.layoutManager =
            LinearLayoutManager(
                this,
                LinearLayoutManager.HORIZONTAL,
                false
            )

        binding.rvDetailImages.adapter = adapterGambar

        val snapHelper = PagerSnapHelper()
        snapHelper.attachToRecyclerView(binding.rvDetailImages)

        binding.tvImageCounter.text =
            "1 / ${adapterGambar.jumlahGambar}"

        binding.rvDetailImages.addOnScrollListener(
            object : RecyclerView.OnScrollListener() {
                override fun onScrolled(
                    recyclerView: RecyclerView,
                    dx: Int,
                    dy: Int
                ) {
                    super.onScrolled(recyclerView, dx, dy)

                    val layoutManager =
                        recyclerView.layoutManager as LinearLayoutManager

                    var posisi =
                        layoutManager.findFirstCompletelyVisibleItemPosition()

                    if (posisi == RecyclerView.NO_POSITION) {
                        posisi = layoutManager.findFirstVisibleItemPosition()
                    }

                    if (posisi != RecyclerView.NO_POSITION) {
                        binding.tvImageCounter.text =
                            "${posisi + 1} / ${adapterGambar.jumlahGambar}"
                    }
                }
            }
        )
    }

    // Mengatur fitur favorit
    private fun aturFavorit() {
        val preferences = getSharedPreferences(
            preferencesName,
            MODE_PRIVATE
        )

        val favoriteIds = preferences
            .getStringSet(favoriteKey, emptySet())
            ?.toMutableSet() ?: mutableSetOf()

        perbaruiIkonFavorit(favoriteIds)

        binding.btnToggleFavorite.setOnClickListener {
            val id = wisata.id.toString()

            if (favoriteIds.contains(id)) {
                favoriteIds.remove(id)
                Toast.makeText(
                    this,
                    "Dihapus dari favorit",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                favoriteIds.add(id)
                Toast.makeText(
                    this,
                    "Ditambahkan ke favorit",
                    Toast.LENGTH_SHORT
                ).show()
            }

            preferences.edit()
                .putStringSet(favoriteKey, favoriteIds)
                .apply()

            perbaruiIkonFavorit(favoriteIds)
        }
    }

    // Memperbarui ikon favorit
    private fun perbaruiIkonFavorit(favoriteIds: Set<String>) {
        if (favoriteIds.contains(wisata.id.toString())) {
            binding.btnToggleFavorite.setImageResource(
                android.R.drawable.btn_star_big_on
            )
        } else {
            binding.btnToggleFavorite.setImageResource(
                android.R.drawable.btn_star_big_off
            )
        }
    }

    // Mengatur seluruh tombol
    private fun aturTombol() {

        // Tombol kembali
        binding.btnBack.setOnClickListener {
            finish()
        }

        // Membuka lokasi wisata di Google Maps
        binding.btnOpenMaps.setOnClickListener {
            bukaLokasiMaps()
        }

        // Membagikan informasi lokasi wisata
        binding.btnShareLocation.setOnClickListener {
            val teks = """
                Yuk kunjungi ${wisata.nama}!
                Lokasi: ${wisata.lokasi}
                geo:${wisata.koordinatMaps}
            """.trimIndent()

            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, teks)

            startActivity(
                Intent.createChooser(
                    intent,
                    "Bagikan wisata melalui"
                )
            )
        }

        // Melakukan pemesanan tiket
        binding.btnBookTicket.setOnClickListener {
            val sessionManager = SessionManager(this)

            if (!sessionManager.isLoggedIn() || sessionManager.isGuest()) {
                AlertDialog.Builder(this)
                    .setTitle("Login Diperlukan")
                    .setMessage(
                        "Silakan login atau daftar akun terlebih dahulu " +
                                "agar riwayat pemesanan dan e-ticket tersimpan " +
                                "pada akun Anda."
                    )
                    .setPositiveButton("Login Sekarang") { _, _ ->
                        startActivity(
                            Intent(this, LoginActivity::class.java)
                        )
                    }
                    .setNegativeButton("Batal", null)
                    .show()

                return@setOnClickListener
            }

            val intent = Intent(this, BookingActivity::class.java)
            intent.putExtra("EXTRA_WISATA", wisata)
            startActivity(intent)
        }
    }

    // Membuka lokasi berdasarkan koordinat wisata
    private fun bukaLokasiMaps() {
        try {
            val koordinat = wisata.koordinatMaps
                .trim()
                .removePrefix("geo:")
                .trim()

            if (koordinat.isNotEmpty() && koordinat.contains(",")) {

                val bagian = koordinat.split(",")

                val latitude = bagian[0].trim().toDoubleOrNull()
                val longitude = bagian[1].trim().toDoubleOrNull()

                if (
                    latitude != null &&
                    longitude != null &&
                    latitude in -90.0..90.0 &&
                    longitude in -180.0..180.0
                ) {
                    val urlMaps =
                        "https://www.google.com/maps/search/?api=1&query=$latitude,$longitude"

                    val intent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse(urlMaps)
                    )

                    startActivity(intent)

                } else {
                    bukaMapsDenganNama()
                }

            } else {
                bukaMapsDenganNama()
            }

        } catch (e: ActivityNotFoundException) {
            Toast.makeText(
                this,
                "Tidak dapat membuka Google Maps",
                Toast.LENGTH_SHORT
            ).show()
        } catch (e: Exception) {
            bukaMapsDenganNama()
        }
    }

    // Alternatif jika koordinat tidak tersedia
    private fun bukaMapsDenganNama() {
        try {
            val lokasiTujuan = "${wisata.nama}, ${wisata.lokasi}"

            val urlMaps =
                "https://www.google.com/maps/search/?api=1&query=${Uri.encode(lokasiTujuan)}"

            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(urlMaps)
            )

            startActivity(intent)

        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Tidak dapat membuka lokasi",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
