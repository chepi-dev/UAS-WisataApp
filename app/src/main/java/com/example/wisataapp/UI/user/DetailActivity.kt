
package com.example.wisataapp.UI.user

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import com.example.wisataapp.Adapter.DetailImageAdapter
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private lateinit var wisata: Wisata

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
        binding.tvDetailKategori.text = wisata.kategori
        binding.tvDetailLokasi.text = wisata.lokasi
        binding.tvDetailLokasiMaps.text = wisata.lokasi

        binding.tvDetailRating.text =
            "★ ${wisata.rating} (${wisata.jumlahUlasan} ulasan)"

        binding.tvDetailJam.text = wisata.jamBuka
        binding.tvDetailHarga.text = wisata.hargaTiket
        binding.tvDetailHargaBottom.text = wisata.hargaTiket
        binding.tvDetailDeskripsi.text = wisata.deskripsi
    }

    // Menampilkan galeri gambar
    private fun tampilkanGaleri() {
        val daftarGambar = wisata.gambarResIds

        binding.rvDetailImages.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        binding.rvDetailImages.adapter = DetailImageAdapter(daftarGambar)

        val snapHelper = PagerSnapHelper()
        snapHelper.attachToRecyclerView(binding.rvDetailImages)

        binding.tvImageCounter.text = "1 / ${daftarGambar.size}"
    }

    // Mengatur tombol favorit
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
                Toast.makeText(this, "Dihapus dari favorit", Toast.LENGTH_SHORT).show()
            } else {
                favoriteIds.add(id)
                Toast.makeText(this, "Ditambahkan ke favorit", Toast.LENGTH_SHORT).show()
            }

            preferences.edit()
                .putStringSet(favoriteKey, favoriteIds)
                .apply()

            perbaruiIkonFavorit(favoriteIds)
        }
    }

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

    // Mengatur semua tombol
    private fun aturTombol() {

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnOpenMaps.setOnClickListener {
            try {
                val intent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(wisata.koordinatMaps)
                )
                startActivity(intent)
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(
                    this,
                    "Tidak dapat membuka lokasi",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        binding.btnShareLocation.setOnClickListener {
            val teks = """
                Yuk kunjungi ${wisata.nama}!
                Lokasi: ${wisata.lokasi}
                ${wisata.koordinatMaps}
            """.trimIndent()

            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, teks)

            startActivity(
                Intent.createChooser(intent, "Bagikan wisata melalui")
            )
        }

        // Membuka halaman pemesanan tiket
        // Membuka halaman pemesanan tiket (Wajib Login)
        binding.btnBookTicket.setOnClickListener {
            val sessionManager = com.example.wisataapp.Data.SessionManager(this)
            val emailAktif = sessionManager.getUserEmail()

            if (!sessionManager.isLoggedIn() || emailAktif.isEmpty() || emailAktif == "tamu@jelantara.id") {
                androidx.appcompat.app.AlertDialog.Builder(this)
                    .setTitle("Login Diperlukan")
                    .setMessage("Silakan login atau daftar akun terlebih dahulu agar riwayat pemesanan dan e-ticket tersimpan pada akun Anda.")
                    .setPositiveButton("Login Sekarang") { _, _ ->
                        val intentLogin = Intent(this, com.example.wisataapp.UI.auth.LoginActivity::class.java)
                        startActivity(intentLogin)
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
}
