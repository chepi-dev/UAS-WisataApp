
package com.example.wisataapp.UI.admin

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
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
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Data.local.AppDatabase
import com.example.wisataapp.R
import java.io.File
import java.text.NumberFormat
import java.util.Locale

data class AdminOrder(
    val kode: String,
    val email: String,
    val namaPengguna: String,
    val namaWisata: String,
    val lokasi: String,
    val gambar: Int,
    val gambarPath: String?,
    val tanggal: String,
    val jumlahTiket: Int,
    val total: Long,
    val metode: String,
    val status: String
)

class AdminOrdersActivity : AppCompatActivity() {

    private lateinit var layoutDaftar: LinearLayout
    private lateinit var etCari: EditText
    private lateinit var tvJumlah: TextView

    private val semuaPesanan = mutableListOf<AdminOrder>()
    private var filterAktif = "Semua"
    private var kataKunci = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_orders)

        layoutDaftar = findViewById(R.id.layoutDaftarPesananAdmin)
        etCari = findViewById(R.id.etCariPesananAdmin)
        tvJumlah = findViewById(R.id.tvJumlahPesananAdmin)

        findViewById<ImageButton>(R.id.btnBackAdminOrders)
            .setOnClickListener {
                finish()
            }

        findViewById<Button>(R.id.tabPesananSemua).setOnClickListener {
            pilihFilter("Semua")
        }

        findViewById<Button>(R.id.tabPesananAktif).setOnClickListener {
            pilihFilter("Aktif")
        }

        findViewById<Button>(R.id.tabPesananSelesai).setOnClickListener {
            pilihFilter("Selesai")
        }

        etCari.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?, start: Int, before: Int, count: Int
            ) {
                kataKunci = s.toString()
                tampilkanPesanan()
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        ambilDataPesanan()
    }

    override fun onResume() {
        super.onResume()
        ambilDataPesanan()
    }

    private fun ambilDataPesanan() {
        semuaPesanan.clear()

        val db = AppDatabase.getInstance(this).readableDatabase

        val cursor = db.rawQuery(
            """
            SELECT
                o.bookingCode,
                o.userEmail,
                IFNULL(u.nama, 'Pengguna'),
                o.wisataNama,
                o.wisataLokasi,
                o.gambarResId,
                o.gambarPath,
                o.tanggalKunjungan,
                o.jumlahTiket,
                o.totalBayar,
                o.metodeBayar,
                o.status
            FROM orders o
            LEFT JOIN users u ON o.userEmail = u.email
            ORDER BY o.rowid DESC
            """.trimIndent(),
            null
        )

        if (cursor.moveToFirst()) {
            do {
                semuaPesanan.add(
                    AdminOrder(
                        kode = cursor.getString(0),
                        email = cursor.getString(1),
                        namaPengguna = cursor.getString(2),
                        namaWisata = cursor.getString(3),
                        lokasi = cursor.getString(4),
                        gambar = cursor.getInt(5),
                        gambarPath = cursor.getString(6),
                        tanggal = cursor.getString(7),
                        jumlahTiket = cursor.getInt(8),
                        total = cursor.getLong(9),
                        metode = cursor.getString(10),
                        status = cursor.getString(11)
                    )
                )
            } while (cursor.moveToNext())
        }

        cursor.close()
        tampilkanPesanan()
    }

    private fun pilihFilter(filter: String) {
        filterAktif = filter

        val tombolSemua = findViewById<Button>(R.id.tabPesananSemua)
        val tombolAktif = findViewById<Button>(R.id.tabPesananAktif)
        val tombolSelesai = findViewById<Button>(R.id.tabPesananSelesai)

        val daftarTombol = listOf(
            tombolSemua to "Semua",
            tombolAktif to "Aktif",
            tombolSelesai to "Selesai"
        )

        for ((tombol, nama) in daftarTombol) {
            if (filter == nama) {
                tombol.backgroundTintList =
                    android.content.res.ColorStateList.valueOf(
                        Color.rgb(20, 83, 45)
                    )
                tombol.setTextColor(Color.WHITE)
            } else {
                tombol.backgroundTintList =
                    android.content.res.ColorStateList.valueOf(Color.WHITE)
                tombol.setTextColor(Color.rgb(31, 42, 34))
            }
        }

        tampilkanPesanan()
    }

    private fun tampilkanPesanan() {
        layoutDaftar.removeAllViews()

        val hasilFilter = semuaPesanan.filter { pesanan ->

            val cocokStatus = when (filterAktif) {
                "Aktif" -> pesanan.status.equals("Aktif", true)
                "Selesai" -> pesanan.status.equals("Selesai", true)
                else -> true
            }

            val cocokCari =
                pesanan.kode.contains(kataKunci, true) ||
                        pesanan.namaWisata.contains(kataKunci, true) ||
                        pesanan.namaPengguna.contains(kataKunci, true)

            cocokStatus && cocokCari
        }

        tvJumlah.text = "${hasilFilter.size} Pesanan"

        if (hasilFilter.isEmpty()) {
            val kosong = TextView(this)
            kosong.text = "Belum ada pesanan yang ditemukan."
            kosong.textSize = 14f
            kosong.gravity = Gravity.CENTER
            kosong.setTextColor(Color.GRAY)
            kosong.setPadding(12, 50, 12, 50)
            layoutDaftar.addView(kosong)
            return
        }

        for (pesanan in hasilFilter) {
            buatKartuPesanan(pesanan)
        }
    }

    private fun buatKartuPesanan(pesanan: AdminOrder) {
        val kartu = LinearLayout(this)
        kartu.orientation = LinearLayout.VERTICAL
        kartu.setPadding(dp(12), dp(12), dp(12), dp(12))

        val background = GradientDrawable()
        background.setColor(Color.WHITE)
        background.cornerRadius = dp(16).toFloat()
        background.setStroke(dp(1), Color.rgb(235, 235, 225))
        kartu.background = background

        val barisKode = LinearLayout(this)
        barisKode.gravity = Gravity.CENTER_VERTICAL

        val kode = TextView(this)
        kode.text = pesanan.kode
        kode.textSize = 12f
        kode.setTextColor(Color.rgb(20, 83, 45))
        kode.setTypeface(null, Typeface.BOLD)

        barisKode.addView(
            kode,
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        val status = TextView(this)
        status.text = pesanan.status
        status.textSize = 10f
        status.setPadding(dp(9), dp(5), dp(9), dp(5))
        status.setTextColor(
            if (pesanan.status.equals("Aktif", true))
                Color.rgb(20, 83, 45)
            else
                Color.rgb(80, 80, 80)
        )

        val bgStatus = GradientDrawable()
        bgStatus.cornerRadius = dp(20).toFloat()
        bgStatus.setColor(
            if (pesanan.status.equals("Aktif", true))
                Color.rgb(225, 243, 230)
            else
                Color.rgb(238, 240, 238)
        )

        status.background = bgStatus
        barisKode.addView(status)
        kartu.addView(barisKode)

        val barisWisata = LinearLayout(this)
        barisWisata.orientation = LinearLayout.HORIZONTAL
        barisWisata.gravity = Gravity.CENTER_VERTICAL
        barisWisata.setPadding(0, dp(10), 0, dp(10))

        val gambar = ImageView(this)
        gambar.layoutParams = LinearLayout.LayoutParams(dp(75), dp(75))
        gambar.scaleType = ImageView.ScaleType.CENTER_CROP

        val path = pesanan.gambarPath

        if (!path.isNullOrEmpty() && File(path).exists()) {
            gambar.setImageURI(Uri.fromFile(File(path)))
        } else if (pesanan.gambar != 0) {
            try {
                gambar.setImageResource(pesanan.gambar)
            } catch (e: Exception) {
                gambar.setImageResource(R.drawable.kawah_ijen)
            }
        } else {
            gambar.setImageResource(R.drawable.kawah_ijen)
        }

        barisWisata.addView(gambar)

        val informasi = LinearLayout(this)
        informasi.orientation = LinearLayout.VERTICAL
        informasi.setPadding(dp(10), 0, 0, 0)

        val nama = TextView(this)
        nama.text = pesanan.namaWisata
        nama.textSize = 14f
        nama.setTextColor(Color.rgb(31, 42, 34))
        nama.setTypeface(null, Typeface.BOLD)

        val pengguna = TextView(this)
        pengguna.text = pesanan.namaPengguna
        pengguna.textSize = 11f
        pengguna.setTextColor(Color.GRAY)

        val tanggal = TextView(this)
        tanggal.text = "${pesanan.tanggal} • ${pesanan.jumlahTiket} tiket"
        tanggal.textSize = 10f
        tanggal.setTextColor(Color.GRAY)

        informasi.addView(nama)
        informasi.addView(pengguna)
        informasi.addView(tanggal)

        barisWisata.addView(
            informasi,
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        kartu.addView(barisWisata)

        val garis = android.view.View(this)
        garis.setBackgroundColor(Color.rgb(235, 235, 235))

        kartu.addView(
            garis,
            LinearLayout.LayoutParams(-1, dp(1))
        )

        val barisBawah = LinearLayout(this)
        barisBawah.gravity = Gravity.CENTER_VERTICAL
        barisBawah.setPadding(0, dp(10), 0, 0)

        val metode = TextView(this)
        metode.text = pesanan.metode
        metode.textSize = 11f
        metode.setTextColor(Color.GRAY)

        val total = TextView(this)
        total.text = formatRupiah(pesanan.total)
        total.textSize = 13f
        total.setTextColor(Color.rgb(20, 83, 45))
        total.setTypeface(null, Typeface.BOLD)
        total.gravity = Gravity.END

        barisBawah.addView(
            metode,
            LinearLayout.LayoutParams(0, -2, 1f)
        )
        barisBawah.addView(total)

        kartu.addView(barisBawah)

        kartu.setOnClickListener {
            tampilkanDetail(pesanan)
        }

        val parameter = LinearLayout.LayoutParams(-1, -2)
        parameter.bottomMargin = dp(12)
        layoutDaftar.addView(kartu, parameter)
    }

    private fun tampilkanDetail(pesanan: AdminOrder) {
        AlertDialog.Builder(this)
            .setTitle("Detail Pesanan")
            .setMessage(
                """
                Kode Booking: ${pesanan.kode}

                Nama Pengguna: ${pesanan.namaPengguna}
                Email: ${pesanan.email}

                Destinasi: ${pesanan.namaWisata}
                Lokasi: ${pesanan.lokasi}
                Tanggal: ${pesanan.tanggal}
                Jumlah Tiket: ${pesanan.jumlahTiket}

                Metode Pembayaran: ${pesanan.metode}
                Total Pembayaran: ${formatRupiah(pesanan.total)}
                Status: ${pesanan.status}
                """.trimIndent()
            )
            .setPositiveButton("Tutup", null)
            .show()
    }

    private fun formatRupiah(nilai: Long): String {
        return NumberFormat.getCurrencyInstance(
            Locale("id", "ID")
        ).format(nilai)
    }

    private fun dp(nilai: Int): Int {
        return (nilai * resources.displayMetrics.density).toInt()
    }
}
