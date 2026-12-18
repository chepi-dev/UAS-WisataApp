
package com.example.wisataapp.UI.admin

import android.app.Activity
import android.content.Intent
import android.graphics.Rect
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.RadioGroup
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Data.local.WisataDao
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.R
import java.io.File

class FormWisataActivity : AppCompatActivity() {

    private lateinit var dao: WisataDao

    private lateinit var ivFoto: ImageView
    private lateinit var tvJudul: TextView

    private lateinit var etNama: EditText
    private lateinit var etLokasi: EditText
    private lateinit var etHarga: EditText
    private lateinit var etRating: EditText
    private lateinit var etJamBuka: EditText
    private lateinit var etKoordinat: EditText
    private lateinit var etDeskripsi: EditText

    private lateinit var rgKategori: RadioGroup
    private lateinit var scrollForm: ScrollView

    private var gambarTerpilih = R.drawable.kawah_ijen
    private var wisataId = -1

    private val gambarPathsTerpilih = mutableListOf<String>()

    private val namaFoto = arrayOf(
        "Kawah Ijen",
        "Pantai Kelingking",
        "Candi Prambanan",
        "Pura Ulun Danu",
        "Tegalalang"
    )

    private val daftarGambar = intArrayOf(
        R.drawable.kawah_ijen,
        R.drawable.pantai_kelingking,
        R.drawable.prambanan,
        R.drawable.pura_ulun_danu,
        R.drawable.tegallalang
    )

    private val pilihFotoLauncher = registerForActivityResult(
        ActivityResultContracts.PickMultipleVisualMedia(10)
    ) { daftarUri ->

        if (daftarUri.isNotEmpty()) {
            simpanFotoInternal(daftarUri)
        }
    }

    private val pilihLokasiLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { hasil ->

        if (hasil.resultCode == Activity.RESULT_OK) {

            val data = hasil.data

            if (data != null) {

                val latitude = data.getDoubleExtra(
                    MapPickerActivity.EXTRA_LATITUDE,
                    0.0
                )

                val longitude = data.getDoubleExtra(
                    MapPickerActivity.EXTRA_LONGITUDE,
                    0.0
                )

                val alamat = data.getStringExtra(
                    MapPickerActivity.EXTRA_ALAMAT
                ) ?: ""

                etLokasi.setText(alamat)

                etKoordinat.setText(
                    "$latitude, $longitude"
                )

                Toast.makeText(
                    this,
                    "Lokasi berhasil dipilih",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_wisata)

        dao = WisataDao(this)

        ivFoto = findViewById(R.id.ivFotoWisata)
        tvJudul = findViewById(R.id.tvJudulForm)

        etNama = findViewById(R.id.etNamaWisata)
        etLokasi = findViewById(R.id.etLokasiWisata)
        etHarga = findViewById(R.id.etHargaWisata)
        etRating = findViewById(R.id.etRatingWisata)
        etJamBuka = findViewById(R.id.etJamBukaWisata)
        etKoordinat = findViewById(R.id.etKoordinatWisata)
        etDeskripsi = findViewById(R.id.etDeskripsiWisata)

        rgKategori = findViewById(R.id.rgKategoriWisata)
        scrollForm = findViewById(R.id.scrollFormWisata)

        window.setSoftInputMode(
            WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
        )

        aturScrollKeyboard()

        // Lokasi bisa diketik manual.
        // Hanya koordinat yang membuka halaman peta.
        etLokasi.isFocusable = true
        etLokasi.isFocusableInTouchMode = true
        etLokasi.isClickable = true

        etKoordinat.isFocusable = false
        etKoordinat.isFocusableInTouchMode = false
        etKoordinat.isClickable = true

        etKoordinat.setOnClickListener {
            bukaPeta()
        }

        val btnPilihFoto = findViewById<Button>(R.id.btnPilihFoto)
        val btnSimpan = findViewById<Button>(R.id.btnSimpanWisata)
        val btnKembali = findViewById<ImageButton>(R.id.btnKembaliForm)

        wisataId = intent.getIntExtra("EXTRA_WISATA_ID", -1)

        btnKembali.setOnClickListener {
            finish()
        }

        btnPilihFoto.setOnClickListener {
            pilihFoto()
        }

        if (wisataId != -1) {

            tvJudul.text = "Edit Wisata"
            btnSimpan.text = "Simpan Perubahan"

            tampilkanDataEdit()

        } else {

            tvJudul.text = "Tambah Wisata"
            btnSimpan.text = "Simpan"

            ivFoto.setImageResource(gambarTerpilih)
        }

        btnSimpan.setOnClickListener {
            simpanWisata()
        }
    }

    // Mengatur agar kolom yang dipilih terlihat saat keyboard muncul.
    private fun aturScrollKeyboard() {

        val daftarInput = listOf(
            etNama,
            etLokasi,
            etHarga,
            etRating,
            etJamBuka,
            etDeskripsi
        )

        for (input in daftarInput) {

            input.setOnFocusChangeListener { view, hasFocus ->

                if (hasFocus) {

                    scrollForm.postDelayed({

                        val areaInput = Rect(
                            0,
                            0,
                            view.width,
                            view.height
                        )

                        view.requestRectangleOnScreen(
                            areaInput,
                            true
                        )

                        scrollForm.smoothScrollTo(
                            0,
                            view.bottom + dpToPx(100)
                        )

                    }, 400)
                }
            }
        }

        // Khusus deskripsi, geser lagi setelah keyboard tampil.
        etDeskripsi.setOnFocusChangeListener { view, hasFocus ->

            if (hasFocus) {

                scrollForm.postDelayed({

                    scrollForm.smoothScrollTo(
                        0,
                        view.bottom + dpToPx(150)
                    )

                }, 500)
            }
        }
    }

    private fun dpToPx(dp: Int): Int {
        return (dp * resources.displayMetrics.density).toInt()
    }

    // Membuka halaman pemilihan lokasi.
    private fun bukaPeta() {

        val intent = Intent(
            this,
            MapPickerActivity::class.java
        )

        intent.putExtra(
            MapPickerActivity.EXTRA_KOORDINAT_AWAL,
            etKoordinat.text.toString()
        )

        intent.putExtra(
            MapPickerActivity.EXTRA_LOKASI_AWAL,
            etLokasi.text.toString()
        )

        pilihLokasiLauncher.launch(intent)
    }

    private fun pilihFoto() {

        val pilihan = arrayOf(
            "Pilih beberapa foto dari Galeri",
            "Gunakan Foto Bawaan"
        )

        AlertDialog.Builder(this)
            .setTitle("Pilih Foto Wisata")
            .setItems(pilihan) { _, posisi ->

                if (posisi == 0) {
                    bukaGaleri()
                } else {
                    pilihFotoBawaan()
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun bukaGaleri() {

        pilihFotoLauncher.launch(
            PickVisualMediaRequest(
                ActivityResultContracts.PickVisualMedia.ImageOnly
            )
        )
    }

    // Menyimpan foto galeri ke penyimpanan internal aplikasi.
    private fun simpanFotoInternal(daftarUri: List<Uri>) {

        try {

            val folderFoto = File(filesDir, "wisata_images")

            if (!folderFoto.exists()) {
                folderFoto.mkdirs()
            }

            val daftarPathBaru = mutableListOf<String>()

            for ((index, uri) in daftarUri.withIndex()) {

                val fileFoto = File(
                    folderFoto,
                    "wisata_${System.currentTimeMillis()}_$index.img"
                )

                val inputStream = contentResolver.openInputStream(uri)

                if (inputStream == null) {
                    continue
                }

                inputStream.use { input ->

                    fileFoto.outputStream().use { output ->
                        input.copyTo(output)
                    }
                }

                daftarPathBaru.add(fileFoto.absolutePath)
            }

            if (daftarPathBaru.isEmpty()) {

                Toast.makeText(
                    this,
                    "Foto tidak dapat dibuka",
                    Toast.LENGTH_SHORT
                ).show()

                return
            }

            gambarPathsTerpilih.clear()
            gambarPathsTerpilih.addAll(daftarPathBaru)

            val fotoPertama = File(gambarPathsTerpilih.first())

            ivFoto.setImageURI(Uri.fromFile(fotoPertama))

            Toast.makeText(
                this,
                "${gambarPathsTerpilih.size} foto berhasil dipilih",
                Toast.LENGTH_SHORT
            ).show()

        } catch (e: Exception) {

            Toast.makeText(
                this,
                "Gagal mengambil foto: ${e.message}",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    // Memilih foto bawaan aplikasi.
    private fun pilihFotoBawaan() {

        AlertDialog.Builder(this)
            .setTitle("Pilih Foto Bawaan")
            .setItems(namaFoto) { _, posisi ->

                gambarTerpilih = daftarGambar[posisi]

                gambarPathsTerpilih.clear()

                ivFoto.setImageResource(gambarTerpilih)
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    // Menampilkan data ketika admin mengedit wisata.
    private fun tampilkanDataEdit() {

        val wisata = dao.getAllWisata().find {
            it.id == wisataId
        }

        if (wisata == null) {

            Toast.makeText(
                this,
                "Data wisata tidak ditemukan",
                Toast.LENGTH_SHORT
            ).show()

            finish()
            return
        }

        etNama.setText(wisata.nama)
        etLokasi.setText(wisata.lokasi)

        etHarga.setText(
            wisata.hargaTiket.replace("Rp", "").trim()
        )

        etRating.setText(wisata.rating)
        etJamBuka.setText(wisata.jamBuka)
        etKoordinat.setText(wisata.koordinatMaps)
        etDeskripsi.setText(wisata.deskripsi)

        gambarTerpilih = wisata.gambarResId

        gambarPathsTerpilih.clear()

        if (wisata.gambarPaths.isNotEmpty()) {

            gambarPathsTerpilih.addAll(wisata.gambarPaths)

        } else if (!wisata.gambarPath.isNullOrEmpty()) {

            gambarPathsTerpilih.add(wisata.gambarPath)
        }

        if (gambarPathsTerpilih.isNotEmpty()) {

            val fotoPertama = File(gambarPathsTerpilih.first())

            if (fotoPertama.exists()) {
                ivFoto.setImageURI(Uri.fromFile(fotoPertama))
            } else {
                ivFoto.setImageResource(gambarTerpilih)
            }

        } else {

            ivFoto.setImageResource(gambarTerpilih)
        }

        when (wisata.kategori) {
            "Nature" -> rgKategori.check(R.id.rbNature)
            "Culture" -> rgKategori.check(R.id.rbCulture)
            "Adventure" -> rgKategori.check(R.id.rbAdventure)
        }
    }

    // Menyimpan data wisata.
    private fun simpanWisata() {

        val nama = etNama.text.toString().trim()
        val lokasi = etLokasi.text.toString().trim()
        val hargaInput = etHarga.text.toString().trim()
        val rating = etRating.text.toString().trim()
        val jamBuka = etJamBuka.text.toString().trim()
        val koordinat = etKoordinat.text.toString().trim()
        val deskripsi = etDeskripsi.text.toString().trim()

        if (
            nama.isEmpty() ||
            lokasi.isEmpty() ||
            hargaInput.isEmpty() ||
            rating.isEmpty() ||
            jamBuka.isEmpty() ||
            koordinat.isEmpty() ||
            deskripsi.isEmpty()
        ) {

            Toast.makeText(
                this,
                "Semua kolom harus diisi",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val kategori = when (rgKategori.checkedRadioButtonId) {
            R.id.rbNature -> "Nature"
            R.id.rbCulture -> "Culture"
            R.id.rbAdventure -> "Adventure"
            else -> ""
        }

        if (kategori.isEmpty()) {

            Toast.makeText(
                this,
                "Pilih kategori wisata",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val harga = if (hargaInput.startsWith("Rp")) {
            hargaInput
        } else {
            "Rp $hargaInput"
        }

        val daftarFotoBawaan = if (gambarPathsTerpilih.isEmpty()) {
            arrayListOf(gambarTerpilih)
        } else {
            arrayListOf()
        }

        val wisata = Wisata(
            id = if (wisataId == -1) 0 else wisataId,
            nama = nama,
            lokasi = lokasi,
            kategori = kategori,
            hargaTiket = harga,
            jamBuka = jamBuka,
            rating = rating,
            jumlahUlasan = if (wisataId == -1) {
                "0"
            } else {
                ambilJumlahUlasan()
            },
            deskripsi = deskripsi,
            koordinatMaps = koordinat,
            gambarResId = gambarTerpilih,
            gambarResIds = daftarFotoBawaan,
            gambarPath = gambarPathsTerpilih.firstOrNull(),
            gambarPaths = ArrayList(gambarPathsTerpilih)
        )

        val hasil = if (wisataId == -1) {
            dao.insertWisata(wisata)
        } else {
            dao.updateWisata(wisata).toLong()
        }

        if (hasil > 0) {

            Toast.makeText(
                this,
                "Data wisata berhasil disimpan",
                Toast.LENGTH_SHORT
            ).show()

            finish()

        } else {

            Toast.makeText(
                this,
                "Gagal menyimpan data wisata",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // Mengambil jumlah ulasan ketika mengedit wisata.
    private fun ambilJumlahUlasan(): String {

        val wisata = dao.getAllWisata().find {
            it.id == wisataId
        }

        return wisata?.jumlahUlasan ?: "0"
    }
}
