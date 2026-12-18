
package com.example.wisataapp.UI.admin

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Data.local.WisataDao
import com.example.wisataapp.Helper.WisataImageHelper
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.R
import java.io.File
import java.text.NumberFormat
import java.util.Locale

class AdminManageWisataActivity : AppCompatActivity() {

    private lateinit var dao: WisataDao
    private lateinit var layoutDaftar: LinearLayout
    private lateinit var etCari: EditText

    private lateinit var btnSemua: Button
    private lateinit var btnNature: Button
    private lateinit var btnCulture: Button
    private lateinit var btnAdventure: Button

    private var semuaWisata = listOf<Wisata>()
    private var kategoriDipilih = "Semua"
    private var kataKunci = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_manage_wisata)

        dao = WisataDao(this)

        layoutDaftar = findViewById(R.id.layoutDaftarWisataAdmin)
        etCari = findViewById(R.id.etCariWisataAdmin)

        btnSemua = findViewById(R.id.btnSemuaKategori)
        btnNature = findViewById(R.id.btnNature)
        btnCulture = findViewById(R.id.btnCulture)
        btnAdventure = findViewById(R.id.btnAdventure)

        // Tombol kembali
        findViewById<ImageButton>(R.id.btnKembaliWisataAdmin)
            .setOnClickListener {
                finish()
            }

        // Tombol tambah wisata
        findViewById<Button>(R.id.btnTambahWisataAdmin)
            .setOnClickListener {
                startActivity(
                    Intent(this, FormWisataActivity::class.java)
                )
            }

        // Pilihan kategori
        btnSemua.setOnClickListener {
            pilihKategori("Semua")
        }

        btnNature.setOnClickListener {
            pilihKategori("Nature")
        }

        btnCulture.setOnClickListener {
            pilihKategori("Culture")
        }

        btnAdventure.setOnClickListener {
            pilihKategori("Adventure")
        }

        // Pencarian wisata
        etCari.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
                kataKunci = s.toString()
                tampilkanWisata()
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        updateTampilanKategori()
        muatDataWisata()
    }

    override fun onResume() {
        super.onResume()

        if (::dao.isInitialized) {
            muatDataWisata()
        }
    }

    private fun muatDataWisata() {
        semuaWisata = dao.getAllWisata()
        tampilkanWisata()
    }

    // Mengganti kategori yang dipilih
    private fun pilihKategori(kategori: String) {
        kategoriDipilih = kategori

        updateTampilanKategori()
        tampilkanWisata()
    }

    // Mengatur warna tombol kategori
    private fun updateTampilanKategori() {

        val warnaAktif = getColor(R.color.emerald_primary)
        val warnaTidakAktif = getColor(R.color.white)

        val warnaTeksAktif = Color.WHITE
        val warnaTeksTidakAktif = getColor(R.color.text_primary)

        val daftarTombol = listOf(
            btnSemua,
            btnNature,
            btnCulture,
            btnAdventure
        )

        // Semua tombol dibuat tidak aktif
        for (tombol in daftarTombol) {
            tombol.backgroundTintList =
                ColorStateList.valueOf(warnaTidakAktif)

            tombol.setTextColor(warnaTeksTidakAktif)
        }

        // Menentukan tombol yang sedang dipilih
        val tombolAktif = when (kategoriDipilih) {
            "Nature" -> btnNature
            "Culture" -> btnCulture
            "Adventure" -> btnAdventure
            else -> btnSemua
        }

        // Memberikan warna hijau pada tombol aktif
        tombolAktif.backgroundTintList =
            ColorStateList.valueOf(warnaAktif)

        tombolAktif.setTextColor(warnaTeksAktif)
    }

    // Menampilkan wisata berdasarkan kategori dan pencarian
    private fun tampilkanWisata() {

        layoutDaftar.removeAllViews()

        val hasilFilter = semuaWisata.filter { wisata ->

            val cocokKategori =
                kategoriDipilih == "Semua" ||
                        wisata.kategori.equals(kategoriDipilih, true)

            val cocokPencarian =
                wisata.nama.contains(kataKunci, true) ||
                        wisata.lokasi.contains(kataKunci, true)

            cocokKategori && cocokPencarian
        }

        if (hasilFilter.isEmpty()) {

            val kosong = TextView(this)
            kosong.text = "Destinasi wisata tidak ditemukan."
            kosong.textSize = 13f
            kosong.setTextColor(Color.GRAY)
            kosong.gravity = Gravity.CENTER
            kosong.setPadding(0, dp(35), 0, dp(35))

            layoutDaftar.addView(kosong)
            return
        }

        for (wisata in hasilFilter) {
            buatKartuWisata(wisata)
        }
    }

    // Membuat kartu wisata
    private fun buatKartuWisata(wisata: Wisata) {

        val kartu = LinearLayout(this)
        kartu.orientation = LinearLayout.VERTICAL
        kartu.setPadding(dp(10), dp(10), dp(10), dp(10))

        val background = GradientDrawable()
        background.setColor(Color.WHITE)
        background.cornerRadius = dp(16).toFloat()
        background.setStroke(dp(1), Color.rgb(238, 235, 224))
        kartu.background = background

        val baris = LinearLayout(this)
        baris.orientation = LinearLayout.HORIZONTAL
        baris.gravity = Gravity.CENTER_VERTICAL

        // Foto wisata
        val gambar = ImageView(this)
        gambar.layoutParams = LinearLayout.LayoutParams(
            dp(75),
            dp(75)
        )
        gambar.scaleType = ImageView.ScaleType.CENTER_CROP

        WisataImageHelper.tampilkanGambar(gambar, wisata)

        baris.addView(gambar)

        // Informasi wisata
        val informasi = LinearLayout(this)
        informasi.orientation = LinearLayout.VERTICAL
        informasi.setPadding(dp(10), 0, 0, 0)

        val nama = TextView(this)
        nama.text = wisata.nama
        nama.textSize = 13f
        nama.setTextColor(Color.rgb(31, 42, 34))
        nama.setTypeface(null, Typeface.BOLD)

        val lokasi = TextView(this)
        lokasi.text = wisata.lokasi
        lokasi.textSize = 10f
        lokasi.setTextColor(Color.GRAY)

        val kategori = TextView(this)
        kategori.text = when (wisata.kategori.lowercase()) {
            "nature" -> "Alam"
            "culture" -> "Budaya"
            "adventure" -> "Petualangan"
            else -> wisata.kategori
        }
        kategori.textSize = 10f
        kategori.setTextColor(Color.rgb(20, 83, 45))

        val harga = TextView(this)
        harga.text = formatHarga(wisata.hargaTiket)
        harga.textSize = 11f
        harga.setTextColor(Color.rgb(20, 83, 45))
        harga.setTypeface(null, Typeface.BOLD)

        informasi.addView(nama)
        informasi.addView(lokasi)
        informasi.addView(kategori)
        informasi.addView(harga)

        baris.addView(
            informasi,
            LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
            )
        )

        kartu.addView(baris)

        // Tombol edit dan hapus
        val barisTombol = LinearLayout(this)
        barisTombol.orientation = LinearLayout.HORIZONTAL
        barisTombol.setPadding(0, dp(10), 0, 0)

        val btnEdit = Button(this)
        btnEdit.text = "Edit"
        btnEdit.isAllCaps = false
        btnEdit.textSize = 11f
        btnEdit.backgroundTintList =
            ColorStateList.valueOf(Color.rgb(225, 243, 231))
        btnEdit.setTextColor(Color.rgb(20, 83, 45))

        val btnHapus = Button(this)
        btnHapus.text = "Hapus"
        btnHapus.isAllCaps = false
        btnHapus.textSize = 11f
        btnHapus.backgroundTintList =
            ColorStateList.valueOf(Color.rgb(255, 225, 225))
        btnHapus.setTextColor(Color.rgb(170, 40, 40))

        barisTombol.addView(
            btnEdit,
            LinearLayout.LayoutParams(0, dp(42), 1f)
        )

        barisTombol.addView(
            btnHapus,
            LinearLayout.LayoutParams(0, dp(42), 1f)
        )

        kartu.addView(barisTombol)

        val parameter = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        parameter.setMargins(0, 0, 0, dp(12))
        layoutDaftar.addView(kartu, parameter)

        // Aksi edit
        btnEdit.setOnClickListener {

            val intent = Intent(
                this,
                FormWisataActivity::class.java
            )

            intent.putExtra("EXTRA_WISATA_ID", wisata.id)
            startActivity(intent)
        }

        // Aksi hapus
        btnHapus.setOnClickListener {
            konfirmasiHapus(wisata)
        }
    }

    // Format harga menjadi Rupiah
    private fun formatHarga(harga: Any?): String {

        val angkaHarga: Long? = when (harga) {

            is Number -> harga.toLong()

            is String -> {
                val angkaSaja = harga.filter {
                    it.isDigit()
                }

                angkaSaja.toLongOrNull()
            }

            else -> null
        }

        if (angkaHarga == null) {
            return "Harga belum tersedia"
        }

        val formatRupiah = NumberFormat.getCurrencyInstance(
            Locale("id", "ID")
        )

        formatRupiah.maximumFractionDigits = 0
        formatRupiah.minimumFractionDigits = 0

        return formatRupiah.format(angkaHarga)
    }

    // Konfirmasi hapus wisata
    private fun konfirmasiHapus(wisata: Wisata) {

        AlertDialog.Builder(this)
            .setTitle("Hapus Destinasi")
            .setMessage(
                "Apakah kamu yakin ingin menghapus ${wisata.nama}?"
            )
            .setNegativeButton("Batal", null)
            .setPositiveButton("Hapus") { _, _ ->

                val hasil = dao.deleteWisata(wisata.id)

                if (hasil > 0) {

                    // Hapus foto lokal jika ada
                    val pathFoto = wisata.gambarPath

                    if (!pathFoto.isNullOrEmpty()) {

                        val fileFoto = File(pathFoto)

                        if (fileFoto.exists()) {
                            fileFoto.delete()
                        }
                    }

                    muatDataWisata()

                    Toast.makeText(
                        this,
                        "Destinasi berhasil dihapus",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            .show()
    }

    private fun dp(nilai: Int): Int {
        return (
                nilai * resources.displayMetrics.density
                ).toInt()
    }
}
