package com.example.wisataapp.UI.user

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.R
import java.io.File
import java.text.NumberFormat
import java.util.Locale

class ETicketActivity : AppCompatActivity() {

    private lateinit var tvBookingCode: TextView
    private lateinit var tvNamaWisata: TextView
    private lateinit var tvLokasi: TextView
    private lateinit var tvTanggal: TextView
    private lateinit var tvJumlah: TextView
    private lateinit var tvTotal: TextView
    private lateinit var tvMetode: TextView
    private lateinit var ivWisata: ImageView
    private lateinit var btnDone: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_e_ticket)

        tvBookingCode = findViewById(R.id.tv_ticket_booking_code)
        tvNamaWisata = findViewById(R.id.tv_ticket_nama_wisata)
        tvLokasi = findViewById(R.id.tv_ticket_lokasi)
        tvTanggal = findViewById(R.id.tv_ticket_tanggal)
        tvJumlah = findViewById(R.id.tv_ticket_jumlah)
        tvTotal = findViewById(R.id.tv_ticket_total)
        tvMetode = findViewById(R.id.tv_ticket_metode)
        ivWisata = findViewById(R.id.iv_ticket_wisata)
        btnDone = findViewById(R.id.btn_ticket_done)

        tampilkanDataTiket()

        btnDone.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)

            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP

            startActivity(intent)
            finish()
        }
    }

    private fun tampilkanDataTiket() {
        val kodeBooking = intent.getStringExtra("EXTRA_KODE_BOOKING") ?: "-"
        val namaPemesan = intent.getStringExtra("EXTRA_NAMA_PEMESAN")
            ?: "Pengunjung"

        val namaWisata = intent.getStringExtra("EXTRA_NAMA_WISATA") ?: "-"
        val lokasi = intent.getStringExtra("EXTRA_LOKASI") ?: "-"
        val gambar = intent.getIntExtra("EXTRA_GAMBAR", 0)
        val gambarPath = intent.getStringExtra("EXTRA_GAMBAR_PATH")
        val tanggal = intent.getStringExtra("EXTRA_TANGGAL") ?: "-"
        val jumlah = intent.getIntExtra("EXTRA_JUMLAH", 1)
        val total = intent.getLongExtra("EXTRA_TOTAL", 0L)
        val metode = intent.getStringExtra("EXTRA_METODE") ?: "-"

        tvBookingCode.text = kodeBooking
        tvNamaWisata.text = namaWisata
        tvLokasi.text = lokasi
        tvTanggal.text = tanggal
        tvJumlah.text = "$namaPemesan • $jumlah Tiket"
        tvMetode.text = metode

        val format = NumberFormat.getNumberInstance(
            Locale.forLanguageTag("id-ID")
        )

        tvTotal.text = "Rp ${format.format(total)}"

        // Tampilkan foto galeri jika tersedia
        if (!gambarPath.isNullOrEmpty() && File(gambarPath).exists()) {
            ivWisata.setImageURI(Uri.fromFile(File(gambarPath)))
        } else if (gambar != 0) {
            ivWisata.setImageResource(gambar)
        }
    }
}