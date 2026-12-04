package com.example.wisataapp.UI.user

import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Data.SessionManager
import com.example.wisataapp.Data.local.OrderDao
import com.example.wisataapp.Model.Order
import com.example.wisataapp.Model.Wisata

class PaymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val wisata: Wisata? = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("EXTRA_WISATA", Wisata::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("EXTRA_WISATA")
        }

        val tanggal = intent.getStringExtra("EXTRA_TANGGAL") ?: ""
        val jumlah = intent.getIntExtra("EXTRA_JUMLAH", 1)
        val total = intent.getLongExtra("EXTRA_TOTAL", 0L)

        if (wisata == null) {
            finish()
            return
        }

        val sessionManager = SessionManager(this)
        val orderDao = OrderDao(this)
        val metodePembayaran = arrayOf("QRIS", "Transfer Virtual Account BCA", "E-Wallet (GoPay / OVO)")
        var metodeTerpilih = metodePembayaran[0]

        AlertDialog.Builder(this)
            .setTitle("Konfirmasi Pembayaran (${wisata.nama})")
            .setSingleChoiceItems(metodePembayaran, 0) { _, which ->
                metodeTerpilih = metodePembayaran[which]
            }
            .setPositiveButton("Bayar Rp $total") { _, _ ->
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
                    totalBayar = total,
                    metodeBayar = metodeTerpilih,
                    status = "Aktif"
                )
                orderDao.insertOrder(orderBaru)
                Toast.makeText(this, "Pembayaran berhasil! Kode: $kodeBooking", Toast.LENGTH_LONG).show()
                finish()
            }
            .setNegativeButton("Batal") { _, _ -> finish() }
            .setCancelable(false)
            .show()
    }
}