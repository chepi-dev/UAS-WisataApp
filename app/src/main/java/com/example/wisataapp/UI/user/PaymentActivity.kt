
package com.example.wisataapp.UI.user

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Data.SessionManager
import com.example.wisataapp.Data.local.OrderDao
import com.example.wisataapp.Model.Order
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.R
import java.text.NumberFormat
import java.util.Locale

class PaymentActivity : AppCompatActivity() {

    private lateinit var ivDestination: ImageView
    private lateinit var tvName: TextView
    private lateinit var tvDate: TextView
    private lateinit var tvGuest: TextView
    private lateinit var tvTotal: TextView

    private lateinit var rgPaymentMethod: RadioGroup
    private lateinit var btnBack: ImageButton
    private lateinit var btnPay: Button

    private lateinit var wisata: Wisata

    private var tanggal = ""
    private var jumlah = 1
    private var totalPembayaran = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        ivDestination = findViewById(R.id.iv_payment_destination)
        tvName = findViewById(R.id.tv_payment_name)
        tvDate = findViewById(R.id.tv_payment_date)
        tvGuest = findViewById(R.id.tv_payment_guest)
        tvTotal = findViewById(R.id.tv_payment_total)

        rgPaymentMethod = findViewById(R.id.rg_payment_method)
        btnBack = findViewById(R.id.btn_payment_back)
        btnPay = findViewById(R.id.btn_pay_now)

        ambilDataPesanan()
        tampilkanRingkasan()
        aturTombol()
    }

    private fun ambilDataPesanan() {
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
        tanggal = intent.getStringExtra("EXTRA_TANGGAL") ?: ""
        jumlah = intent.getIntExtra("EXTRA_JUMLAH", 1)
        totalPembayaran = intent.getLongExtra("EXTRA_TOTAL", 0L)
    }

    private fun formatRupiah(nilai: Long): String {
        val format = NumberFormat.getNumberInstance(Locale("id", "ID"))
        return "Rp ${format.format(nilai)}"
    }

    private fun tampilkanRingkasan() {
        ivDestination.setImageResource(wisata.gambarResId)
        tvName.text = wisata.nama
        tvDate.text = tanggal
        tvGuest.text = "$jumlah Pengunjung"
        tvTotal.text = formatRupiah(totalPembayaran)
    }

    private fun aturTombol() {
        btnBack.setOnClickListener {
            finish()
        }

        btnPay.setOnClickListener {
            val metodePembayaran = when (rgPaymentMethod.checkedRadioButtonId) {
                R.id.rb_qris -> "QRIS"
                R.id.rb_bank -> "Transfer Bank"
                R.id.rb_ewallet -> "E-Wallet"
                else -> ""
            }

            if (metodePembayaran.isEmpty()) {
                Toast.makeText(
                    this,
                    "Silakan pilih metode pembayaran",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            btnPay.isEnabled = false
            simpanPesanan(metodePembayaran)
        }
    }

    private fun simpanPesanan(metodePembayaran: String) {
        val sessionManager = SessionManager(this)
        val orderDao = OrderDao(this)

        val kodeBooking = "JLN-${System.currentTimeMillis().toString().takeLast(6)}"

        val orderBaru = Order(
            bookingCode = kodeBooking,
            userEmail = sessionManager.getUserEmail(),
            wisataId = wisata.id,
            wisataNama = wisata.nama,
            wisataLokasi = wisata.lokasi,
            gambarResId = wisata.gambarResId,
            tanggalKunjungan = tanggal,
            jumlahTiket = jumlah,
            totalBayar = totalPembayaran,
            metodeBayar = metodePembayaran,
            status = "Aktif"
        )

        val hasilSimpan = orderDao.insertOrder(orderBaru)

        if (hasilSimpan == -1L) {
            val intentGagal = Intent(this, PaymentFailedActivity::class.java)

            intentGagal.putExtra("EXTRA_NAMA_WISATA", wisata.nama)
            intentGagal.putExtra("EXTRA_TOTAL", totalPembayaran)
            intentGagal.putExtra("EXTRA_METODE", metodePembayaran)
            intentGagal.putExtra("EXTRA_WISATA", wisata)
            intentGagal.putExtra("EXTRA_TANGGAL", tanggal)
            intentGagal.putExtra("EXTRA_JUMLAH", jumlah)

            startActivity(intentGagal)
            finish()
            return
        }

        val intent = Intent(this, ETicketActivity::class.java)

        intent.putExtra("EXTRA_KODE_BOOKING", kodeBooking)
        intent.putExtra("EXTRA_NAMA_WISATA", wisata.nama)
        intent.putExtra("EXTRA_LOKASI", wisata.lokasi)
        intent.putExtra("EXTRA_GAMBAR", wisata.gambarResId)
        intent.putExtra("EXTRA_TANGGAL", tanggal)
        intent.putExtra("EXTRA_JUMLAH", jumlah)
        intent.putExtra("EXTRA_TOTAL", totalPembayaran)
        intent.putExtra("EXTRA_METODE", metodePembayaran)

        startActivity(intent)
        finish()
    }
}
