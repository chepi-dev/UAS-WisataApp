package com.example.wisataapp.UI.user

import android.app.DatePickerDialog
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.R
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class BookingActivity : AppCompatActivity() {

    private lateinit var wisata: Wisata

    private var jumlahTiket = 1
    private var hargaTiket = 0L
    private var tanggalKunjungan = ""

    private val biayaLayanan = 5000L

    private lateinit var ivDestination: ImageView
    private lateinit var tvCategory: TextView
    private lateinit var tvName: TextView
    private lateinit var tvLocation: TextView
    private lateinit var tvPrice: TextView
    private lateinit var tvDate: TextView
    private lateinit var tvQuantity: TextView
    private lateinit var tvSubtotal: TextView
    private lateinit var tvServiceFee: TextView
    private lateinit var tvTotal: TextView

    private lateinit var btnBack: ImageButton
    private lateinit var btnDecrease: ImageButton
    private lateinit var btnIncrease: ImageButton
    private lateinit var btnContinue: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)

        // Menghubungkan komponen XML
        ivDestination = findViewById(R.id.iv_booking_destination)
        tvCategory = findViewById(R.id.tv_booking_category)
        tvName = findViewById(R.id.tv_booking_name)
        tvLocation = findViewById(R.id.tv_booking_location)
        tvPrice = findViewById(R.id.tv_booking_price)
        tvDate = findViewById(R.id.tv_booking_date)
        tvQuantity = findViewById(R.id.tv_booking_quantity)
        tvSubtotal = findViewById(R.id.tv_booking_subtotal)
        tvServiceFee = findViewById(R.id.tv_booking_service_fee)
        tvTotal = findViewById(R.id.tv_booking_total)

        btnBack = findViewById(R.id.btn_booking_back)
        btnDecrease = findViewById(R.id.btn_decrease)
        btnIncrease = findViewById(R.id.btn_increase)
        btnContinue = findViewById(R.id.btn_continue_payment)

        // Mengambil data wisata dari DetailActivity
        val dataWisata: Wisata? = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("EXTRA_WISATA", Wisata::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("EXTRA_WISATA")
        }

        // Memeriksa apakah data wisata tersedia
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

        // Mengambil harga tiket
        hargaTiket = wisata.hargaTiket
            .filter { it.isDigit() }
            .toLongOrNull() ?: 0L

        tampilkanDestinasi()
        aturTanggal()
        aturJumlahTiket()
        aturTombol()
        hitungTotal()
    }

    // Format harga Rupiah
    private fun formatRupiah(nilai: Long): String {
        val format = NumberFormat.getNumberInstance(Locale("id", "ID"))
        return "Rp ${format.format(nilai)}"
    }

    // Menampilkan informasi destinasi
    private fun tampilkanDestinasi() {
        ivDestination.setImageResource(wisata.gambarResId)
        tvCategory.text = wisata.kategori
        tvName.text = wisata.nama
        tvLocation.text = wisata.lokasi
        tvPrice.text = "${formatRupiah(hargaTiket)} / orang"
    }

    // Memilih tanggal kunjungan
    private fun aturTanggal() {
        tvDate.setOnClickListener {
            val kalender = Calendar.getInstance()

            val dialog = DatePickerDialog(
                this,
                { _, tahun, bulan, hari ->
                    val tanggal = Calendar.getInstance()
                    tanggal.set(tahun, bulan, hari)

                    val format = SimpleDateFormat(
                        "EEEE, dd MMMM yyyy",
                        Locale("id", "ID")
                    )

                    tanggalKunjungan = format.format(tanggal.time)
                    tvDate.text = tanggalKunjungan
                },
                kalender.get(Calendar.YEAR),
                kalender.get(Calendar.MONTH),
                kalender.get(Calendar.DAY_OF_MONTH)
            )

            dialog.datePicker.minDate = kalender.timeInMillis
            dialog.show()
        }
    }

    // Mengatur jumlah tiket
    private fun aturJumlahTiket() {

        btnIncrease.setOnClickListener {
            if (jumlahTiket < 20) {
                jumlahTiket++
                perbaruiJumlahTiket()
            } else {
                Toast.makeText(
                    this,
                    "Maksimal 20 tiket",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        btnDecrease.setOnClickListener {
            if (jumlahTiket > 1) {
                jumlahTiket--
                perbaruiJumlahTiket()
            }
        }
    }

    private fun perbaruiJumlahTiket() {
        tvQuantity.text = jumlahTiket.toString()
        hitungTotal()
    }

    // Menghitung total pembayaran
    private fun hitungTotal() {
        val subtotal = hargaTiket * jumlahTiket
        val total = subtotal + biayaLayanan

        tvSubtotal.text = formatRupiah(subtotal)
        tvServiceFee.text = formatRupiah(biayaLayanan)
        tvTotal.text = formatRupiah(total)
    }

    // Mengatur tombol
    private fun aturTombol() {

        btnBack.setOnClickListener {
            finish()
        }

        btnContinue.setOnClickListener {
            if (tanggalKunjungan.isEmpty()) {
                Toast.makeText(
                    this,
                    "Silakan pilih tanggal kunjungan terlebih dahulu",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val subtotal = hargaTiket * jumlahTiket
            val totalBayar = subtotal + biayaLayanan

            val intent = android.content.Intent(this, PaymentActivity::class.java).apply {
                putExtra("EXTRA_WISATA", wisata)
                putExtra("EXTRA_TANGGAL", tanggalKunjungan)
                putExtra("EXTRA_JUMLAH", jumlahTiket)
                putExtra("EXTRA_TOTAL", totalBayar)
            }
            startActivity(intent)
        }
    }
}
