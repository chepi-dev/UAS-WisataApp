
package com.example.wisataapp.UI.admin

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Data.local.WisataDao
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.R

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

    private var gambarTerpilih = R.drawable.kawah_ijen
    private var wisataId = -1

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

    private fun pilihFoto() {
        AlertDialog.Builder(this)
            .setTitle("Pilih Foto Wisata")
            .setItems(namaFoto) { _, posisi ->
                gambarTerpilih = daftarGambar[posisi]
                ivFoto.setImageResource(gambarTerpilih)
            }
            .setNegativeButton("Batal", null)
            .show()
    }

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
        ivFoto.setImageResource(gambarTerpilih)

        when (wisata.kategori) {
            "Nature" -> rgKategori.check(R.id.rbNature)
            "Culture" -> rgKategori.check(R.id.rbCulture)
            "Adventure" -> rgKategori.check(R.id.rbAdventure)
        }
    }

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

        val wisata = Wisata(
            id = if (wisataId == -1) 0 else wisataId,
            nama = nama,
            lokasi = lokasi,
            kategori = kategori,
            hargaTiket = harga,
            jamBuka = jamBuka,
            rating = rating,
            jumlahUlasan = if (wisataId == -1) "0" else ambilJumlahUlasan(),
            deskripsi = deskripsi,
            koordinatMaps = koordinat,
            gambarResId = gambarTerpilih,
            gambarResIds = arrayListOf(gambarTerpilih)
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

    private fun ambilJumlahUlasan(): String {
        val wisata = dao.getAllWisata().find {
            it.id == wisataId
        }

        return wisata?.jumlahUlasan ?: "0"
    }
}
