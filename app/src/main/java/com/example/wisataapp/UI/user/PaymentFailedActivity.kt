
package com.example.wisataapp.UI.user

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.R
import java.text.NumberFormat
import java.util.Locale

class PaymentFailedActivity : AppCompatActivity() {

    private var wisata: Wisata? = null
    private var tanggal = ""
    private var jumlah = 1
    private var total = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment_failed)

        val tvNama = findViewById<TextView>(R.id.tvGagalNamaWisata)
        val tvTotal = findViewById<TextView>(R.id.tvGagalTotal)
        val tvMetode = findViewById<TextView>(R.id.tvGagalMetode)

        val btnCobaLagi = findViewById<Button>(R.id.btnCobaBayarLagi)
        val btnBeranda = findViewById<Button>(R.id.btnKembaliBeranda)

        wisata = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("EXTRA_WISATA", Wisata::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("EXTRA_WISATA")
        }

        tanggal = intent.getStringExtra("EXTRA_TANGGAL") ?: ""
        jumlah = intent.getIntExtra("EXTRA_JUMLAH", 1)
        total = intent.getLongExtra("EXTRA_TOTAL", 0L)

        tvNama.text = intent.getStringExtra("EXTRA_NAMA_WISATA") ?: "-"
        tvTotal.text = formatRupiah(total)
        tvMetode.text = intent.getStringExtra("EXTRA_METODE") ?: "-"

        btnCobaLagi.setOnClickListener {
            val dataWisata = wisata

            if (dataWisata != null) {
                val intentBayar = Intent(this, PaymentActivity::class.java)

                intentBayar.putExtra("EXTRA_WISATA", dataWisata)
                intentBayar.putExtra("EXTRA_TANGGAL", tanggal)
                intentBayar.putExtra("EXTRA_JUMLAH", jumlah)
                intentBayar.putExtra("EXTRA_TOTAL", total)

                startActivity(intentBayar)
                finish()
            } else {
                finish()
            }
        }

        btnBeranda.setOnClickListener {
            val intentBeranda = Intent(this, MainActivity::class.java)
            intentBeranda.flags =
                Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK

            startActivity(intentBeranda)
            finish()
        }
    }

    private fun formatRupiah(nilai: Long): String {
        val format = NumberFormat.getNumberInstance(Locale("id", "ID"))
        return "Rp ${format.format(nilai)}"
    }
}
