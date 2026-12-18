
package com.example.wisataapp.UI.user

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.example.wisataapp.Data.SessionManager
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.R
import com.example.wisataapp.UI.auth.LoginActivity
import com.google.android.material.datepicker.CalendarConstraints
import com.google.android.material.datepicker.DateValidatorPointForward
import com.google.android.material.datepicker.MaterialDatePicker
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.util.concurrent.TimeUnit

class BookingActivity : AppCompatActivity() {

    private lateinit var wisata: Wisata
    private lateinit var sessionManager: SessionManager

    private var jumlahTiket = 1
    private var jumlahHari = 1
    private var hargaTiket = 0L
    private var tanggalKunjungan = ""

    private val biayaLayanan = 5000L

    private lateinit var ivDestination: ImageView
    private lateinit var tvCategory: TextView
    private lateinit var tvName: TextView
    private lateinit var tvLocation: TextView
    private lateinit var tvPrice: TextView
    private lateinit var etCustomerName: EditText
    private lateinit var cardDate: CardView
    private lateinit var tvDate: TextView
    private lateinit var tvDuration: TextView
    private lateinit var tvQuantity: TextView
    private lateinit var tvSubtotalLabel: TextView
    private lateinit var tvSubtotal: TextView
    private lateinit var tvServiceFee: TextView
    private lateinit var tvTotal: TextView

    private lateinit var btnBack: ImageButton
    private lateinit var btnDecrease: ImageButton
    private lateinit var btnIncrease: ImageButton
    private lateinit var btnContinue: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sessionManager = SessionManager(this)

        // Tamu tidak boleh membuat pesanan.
        if (!penggunaSudahLogin()) {
            Toast.makeText(
                this,
                "Silakan login terlebih dahulu untuk memesan tiket",
                Toast.LENGTH_SHORT
            ).show()

            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        setContentView(R.layout.activity_booking)

        ivDestination = findViewById(R.id.iv_booking_destination)
        tvCategory = findViewById(R.id.tv_booking_category)
        tvName = findViewById(R.id.tv_booking_name)
        tvLocation = findViewById(R.id.tv_booking_location)
        tvPrice = findViewById(R.id.tv_booking_price)
        etCustomerName = findViewById(R.id.et_booking_customer_name)
        cardDate = findViewById(R.id.card_booking_date)
        tvDate = findViewById(R.id.tv_booking_date)
        tvDuration = findViewById(R.id.tv_booking_duration)
        tvQuantity = findViewById(R.id.tv_booking_quantity)
        tvSubtotalLabel = findViewById(R.id.tv_booking_subtotal_label)
        tvSubtotal = findViewById(R.id.tv_booking_subtotal)
        tvServiceFee = findViewById(R.id.tv_booking_service_fee)
        tvTotal = findViewById(R.id.tv_booking_total)

        btnBack = findViewById(R.id.btn_booking_back)
        btnDecrease = findViewById(R.id.btn_decrease)
        btnIncrease = findViewById(R.id.btn_increase)
        btnContinue = findViewById(R.id.btn_continue_payment)

        val dataWisata: Wisata? = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("EXTRA_WISATA", Wisata::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("EXTRA_WISATA")
        }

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

        // Mengisi nama pemesan dari akun yang sedang login.
        etCustomerName.setText(sessionManager.getUserName())

        hargaTiket = wisata.hargaTiket
            .filter { it.isDigit() }
            .toLongOrNull() ?: 0L

        tampilkanDestinasi()
        aturTanggal()
        aturJumlahTiket()
        aturTombol()
        hitungTotal()
    }

    private fun penggunaSudahLogin(): Boolean {
        val email = sessionManager.getUserEmail().trim()

        return sessionManager.isLoggedIn() &&
                email.isNotEmpty() &&
                !email.equals("tamu@jelantara.id", ignoreCase = true)
    }

    private fun formatRupiah(nilai: Long): String {
        val format = NumberFormat.getNumberInstance(
            Locale.forLanguageTag("id-ID")
        )
        return "Rp ${format.format(nilai)}"
    }

    private fun tampilkanDestinasi() {
        ivDestination.setImageResource(wisata.gambarResId)
        tvCategory.text = wisata.kategori
        tvName.text = wisata.nama
        tvLocation.text = wisata.lokasi
        tvPrice.text = "${formatRupiah(hargaTiket)} / orang / hari"
    }

    private fun aturTanggal() {
        val bukaDatePicker = {
            val constraints = CalendarConstraints.Builder()
                .setValidator(DateValidatorPointForward.now())
                .build()

            val dateRangePicker =
                MaterialDatePicker.Builder.dateRangePicker()
                    .setTitleText("Pilih Tanggal Kunjungan")
                    .setCalendarConstraints(constraints)
                    .build()

            dateRangePicker.addOnPositiveButtonClickListener { selection ->

                val startMillis =
                    selection.first ?: return@addOnPositiveButtonClickListener

                val endMillis = selection.second ?: startMillis

                val selisihHari =
                    TimeUnit.MILLISECONDS.toDays(
                        endMillis - startMillis
                    ).toInt() + 1

                jumlahHari = if (selisihHari < 1) 1 else selisihHari

                val sdf = SimpleDateFormat(
                    "dd MMM yyyy",
                    Locale.forLanguageTag("id-ID")
                ).apply {
                    timeZone = TimeZone.getTimeZone("UTC")
                }

                val tglMulai = sdf.format(Date(startMillis))
                val tglSelesai = sdf.format(Date(endMillis))

                tanggalKunjungan = if (jumlahHari == 1) {
                    "$tglMulai (1 Hari)"
                } else {
                    "$tglMulai - $tglSelesai ($jumlahHari Hari)"
                }

                tvDate.text = if (jumlahHari == 1) {
                    tglMulai
                } else {
                    "$tglMulai - $tglSelesai"
                }

                tvDuration.text = "Durasi kunjungan: $jumlahHari hari"

                hitungTotal()
            }

            dateRangePicker.show(
                supportFragmentManager,
                "DATE_RANGE_PICKER"
            )
        }

        cardDate.setOnClickListener { bukaDatePicker() }
        tvDate.setOnClickListener { bukaDatePicker() }
    }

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

    private fun hitungTotal() {
        val subtotal = hargaTiket * jumlahTiket * jumlahHari
        val total = subtotal + biayaLayanan

        tvSubtotalLabel.text =
            "Harga tiket ($jumlahTiket org x $jumlahHari hari)"

        tvSubtotal.text = formatRupiah(subtotal)
        tvServiceFee.text = formatRupiah(biayaLayanan)
        tvTotal.text = formatRupiah(total)
    }

    private fun aturTombol() {
        btnBack.setOnClickListener {
            finish()
        }

        btnContinue.setOnClickListener {

            // Periksa kembali sebelum lanjut ke pembayaran.
            if (!penggunaSudahLogin()) {
                Toast.makeText(
                    this,
                    "Silakan login terlebih dahulu",
                    Toast.LENGTH_SHORT
                ).show()

                startActivity(Intent(this, LoginActivity::class.java))
                finish()
                return@setOnClickListener
            }

            val namaPemesan =
                etCustomerName.text.toString().trim()

            if (namaPemesan.isEmpty()) {
                etCustomerName.error = "Nama pemesan wajib diisi"
                etCustomerName.requestFocus()
                return@setOnClickListener
            }

            if (tanggalKunjungan.isEmpty()) {
                Toast.makeText(
                    this,
                    "Silakan pilih tanggal kunjungan terlebih dahulu",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val subtotal = hargaTiket * jumlahTiket * jumlahHari
            val total = subtotal + biayaLayanan

            val intentPayment = Intent(
                this,
                PaymentActivity::class.java
            ).apply {
                putExtra("EXTRA_WISATA", wisata)
                putExtra("EXTRA_NAMA_PEMESAN", namaPemesan)
                putExtra("EXTRA_TANGGAL", tanggalKunjungan)
                putExtra("EXTRA_DURASI_HARI", jumlahHari)
                putExtra("EXTRA_JUMLAH", jumlahTiket)
                putExtra("EXTRA_TOTAL", total)
            }

            startActivity(intentPayment)
        }
    }
}
