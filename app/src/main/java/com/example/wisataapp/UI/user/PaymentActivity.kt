package com.example.wisataapp.UI.user

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Data.SessionManager
import com.example.wisataapp.Data.local.OrderDao
import com.example.wisataapp.Helper.WisataImageHelper
import com.example.wisataapp.Model.Order
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.R
import com.example.wisataapp.UI.auth.LoginActivity
import java.text.NumberFormat
import java.util.Locale

class PaymentActivity : AppCompatActivity() {

    private lateinit var ivDestination: ImageView
    private lateinit var tvName: TextView
    private lateinit var tvDate: TextView
    private lateinit var tvGuest: TextView
    private lateinit var tvTotal: TextView

    private lateinit var rgPaymentMethod: RadioGroup
    private lateinit var layoutQrisInfo: LinearLayout
    private lateinit var layoutBcaInfo: LinearLayout
    private lateinit var tvBcaNumber: TextView
    private lateinit var btnCopyBca: Button

    private lateinit var btnBack: ImageButton
    private lateinit var btnPay: Button

    private lateinit var wisata: Wisata
    private lateinit var sessionManager: SessionManager

    private var namaPemesan = ""
    private var tanggal = ""
    private var durasiHari = 1
    private var jumlah = 1
    private var totalPembayaran = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sessionManager = SessionManager(this)

        if (!penggunaSudahLogin()) {
            Toast.makeText(
                this,
                "Silakan login terlebih dahulu untuk melanjutkan pembayaran",
                Toast.LENGTH_SHORT
            ).show()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        setContentView(R.layout.activity_payment)

        ivDestination = findViewById(R.id.iv_payment_destination)
        tvName = findViewById(R.id.tv_payment_name)
        tvDate = findViewById(R.id.tv_payment_date)
        tvGuest = findViewById(R.id.tv_payment_guest)
        tvTotal = findViewById(R.id.tv_payment_total)

        rgPaymentMethod = findViewById(R.id.rg_payment_method)
        layoutQrisInfo = findViewById(R.id.layout_qris_info)
        layoutBcaInfo = findViewById(R.id.layout_bca_info)
        tvBcaNumber = findViewById(R.id.tv_bca_number)
        btnCopyBca = findViewById(R.id.btn_copy_bca)

        btnBack = findViewById(R.id.btn_payment_back)
        btnPay = findViewById(R.id.btn_pay_now)

        if (!ambilDataPesanan()) {
            Toast.makeText(
                this,
                "Data pesanan tidak lengkap",
                Toast.LENGTH_SHORT
            ).show()
            finish()
            return
        }

        tampilkanRingkasan()
        aturMetodePembayaran()
        aturTombol()
    }

    private fun penggunaSudahLogin(): Boolean {
        val email = sessionManager.getUserEmail().trim()
        return sessionManager.isLoggedIn() &&
                email.isNotEmpty() &&
                !email.equals("tamu@jelantara.id", ignoreCase = true)
    }

    private fun ambilDataPesanan(): Boolean {
        val dataWisata: Wisata? = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("EXTRA_WISATA", Wisata::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("EXTRA_WISATA")
        }

        if (dataWisata == null) return false

        wisata = dataWisata
        namaPemesan = intent.getStringExtra("EXTRA_NAMA_PEMESAN")
            ?: sessionManager.getUserName()
        tanggal = intent.getStringExtra("EXTRA_TANGGAL") ?: ""
        durasiHari = intent.getIntExtra("EXTRA_DURASI_HARI", 1)
        jumlah = intent.getIntExtra("EXTRA_JUMLAH", 1)
        totalPembayaran = intent.getLongExtra("EXTRA_TOTAL", 0L)

        return namaPemesan.isNotBlank() &&
                tanggal.isNotBlank() &&
                jumlah > 0 &&
                totalPembayaran > 0
    }

    private fun formatRupiah(nilai: Long): String {
        val format = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"))
        return "Rp ${format.format(nilai)}"
    }

    private fun tampilkanRingkasan() {
        WisataImageHelper.tampilkanGambar(ivDestination, wisata)
        tvName.text = wisata.nama
        tvDate.text = tanggal
        tvGuest.text = "$namaPemesan • $jumlah Pengunjung ($durasiHari Hari)"
        tvTotal.text = formatRupiah(totalPembayaran)
    }

    private fun aturMetodePembayaran() {
        // Default: QRIS tampil
        layoutQrisInfo.visibility = View.VISIBLE
        layoutBcaInfo.visibility = View.GONE

        rgPaymentMethod.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.rb_qris -> {
                    layoutQrisInfo.visibility = View.VISIBLE
                    layoutBcaInfo.visibility = View.GONE
                }
                R.id.rb_bank -> {
                    layoutQrisInfo.visibility = View.GONE
                    layoutBcaInfo.visibility = View.VISIBLE
                }
            }
        }

        btnCopyBca.setOnClickListener {
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("No. Rekening BCA", tvBcaNumber.text.toString())
            clipboard.setPrimaryClip(clip)
            Toast.makeText(this, "No. rekening BCA disalin", Toast.LENGTH_SHORT).show()
        }
    }

    private fun aturTombol() {
        btnBack.setOnClickListener {
            finish()
        }

        btnPay.setOnClickListener {
            if (!penggunaSudahLogin()) {
                Toast.makeText(this, "Silakan login terlebih dahulu", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
                return@setOnClickListener
            }

            val metodePembayaran = when (rgPaymentMethod.checkedRadioButtonId) {
                R.id.rb_qris -> "QRIS"
                R.id.rb_bank -> "Transfer Bank BCA (1234567890)"
                else -> ""
            }

            if (metodePembayaran.isEmpty()) {
                Toast.makeText(this, "Silakan pilih metode pembayaran", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            btnPay.isEnabled = false
            simpanPesanan(metodePembayaran)
        }
    }

    private fun simpanPesanan(metodePembayaran: String) {
        if (!penggunaSudahLogin()) {
            btnPay.isEnabled = true
            Toast.makeText(this, "Login diperlukan untuk menyimpan pesanan", Toast.LENGTH_SHORT).show()
            return
        }

        val orderDao = OrderDao(this)
        val kodeBooking = "JLN-${System.currentTimeMillis().toString().takeLast(6)}"

        val orderBaru = Order(
            bookingCode = kodeBooking,
            userEmail = sessionManager.getUserEmail(),
            namaPemesan = namaPemesan,
            wisataId = wisata.id,
            wisataNama = wisata.nama,
            wisataLokasi = wisata.lokasi,
            gambarResId = wisata.gambarResId,
            tanggalKunjungan = tanggal,
            jumlahTiket = jumlah,
            totalBayar = totalPembayaran,
            metodeBayar = metodePembayaran,
            status = "Aktif",
            gambarPath = wisata.gambarPath
        )

        val hasilSimpan = orderDao.insertOrder(orderBaru)

        if (hasilSimpan == -1L) {
            btnPay.isEnabled = true
            val intentGagal = Intent(this, PaymentFailedActivity::class.java).apply {
                putExtra("EXTRA_NAMA_WISATA", wisata.nama)
                putExtra("EXTRA_NAMA_PEMESAN", namaPemesan)
                putExtra("EXTRA_TOTAL", totalPembayaran)
                putExtra("EXTRA_METODE", metodePembayaran)
                putExtra("EXTRA_WISATA", wisata)
                putExtra("EXTRA_TANGGAL", tanggal)
                putExtra("EXTRA_DURASI_HARI", durasiHari)
                putExtra("EXTRA_JUMLAH", jumlah)
            }
            startActivity(intentGagal)
            finish()
            return
        }

        val intentETicket = Intent(this, ETicketActivity::class.java).apply {
            putExtra("EXTRA_KODE_BOOKING", kodeBooking)
            putExtra("EXTRA_NAMA_PEMESAN", namaPemesan)
            putExtra("EXTRA_NAMA_WISATA", wisata.nama)
            putExtra("EXTRA_LOKASI", wisata.lokasi)
            putExtra("EXTRA_GAMBAR", wisata.gambarResId)
            putExtra("EXTRA_GAMBAR_PATH", wisata.gambarPath)
            putExtra("EXTRA_TANGGAL", tanggal)
            putExtra("EXTRA_DURASI_HARI", durasiHari)
            putExtra("EXTRA_JUMLAH", jumlah)
            putExtra("EXTRA_TOTAL", totalPembayaran)
            putExtra("EXTRA_METODE", metodePembayaran)
        }

        startActivity(intentETicket)
        finish()
    }
}