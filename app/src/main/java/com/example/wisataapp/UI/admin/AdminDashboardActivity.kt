
package com.example.wisataapp.UI.admin

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Data.local.AppDatabase
import com.example.wisataapp.R

class AdminDashboardActivity : AppCompatActivity() {

    private lateinit var tvJumlahWisata: TextView
    private lateinit var tvJumlahPesanan: TextView
    private lateinit var tvJumlahPengguna: TextView
    private lateinit var layoutAktivitas: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_dashboard)

        // Menghubungkan komponen XML
        tvJumlahWisata = findViewById(R.id.tvJumlahWisata)
        tvJumlahPesanan = findViewById(R.id.tvJumlahPesanan)
        tvJumlahPengguna = findViewById(R.id.tvJumlahPengguna)
        layoutAktivitas = findViewById(R.id.layoutAktivitasTerbaru)

        // Menampilkan data dashboard
        tampilkanRingkasan()
        tampilkanAktivitasTerbaru()

        // Navigasi Kelola Wisata
        findViewById<LinearLayout>(R.id.btnKelolaWisata)
            .setOnClickListener {
                bukaHalamanWisata()
            }

        findViewById<LinearLayout>(R.id.navKelolaWisataAdmin)
            .setOnClickListener {
                bukaHalamanWisata()
            }

        // Navigasi Kelola Pesanan
        findViewById<LinearLayout>(R.id.btnKelolaPesanan)
            .setOnClickListener {
                bukaHalamanPesanan()
            }

        findViewById<LinearLayout>(R.id.navPesananAdmin)
            .setOnClickListener {
                bukaHalamanPesanan()
            }

        // Navigasi Data Pengguna
        findViewById<LinearLayout>(R.id.btnDataPengguna)
            .setOnClickListener {
                startActivity(
                    Intent(this, AdminUsersActivity::class.java)
                )
            }

        // Tombol notifikasi
        findViewById<TextView>(R.id.btnNotifikasiAdmin)
            .setOnClickListener {
                Toast.makeText(
                    this,
                    "Belum ada notifikasi baru",
                    Toast.LENGTH_SHORT
                ).show()
            }

        // Navigasi Profil Admin
        findViewById<TextView>(R.id.btnProfilAdmin)
            .setOnClickListener {
                startActivity(
                    Intent(this, AdminProfileActivity::class.java)
                )
            }

        // Melihat semua aktivitas pesanan
        findViewById<TextView>(R.id.btnLihatSemuaAktivitas)
            .setOnClickListener {
                bukaHalamanPesanan()
            }
    }

    override fun onResume() {
        super.onResume()

        // Memperbarui data ketika kembali ke dashboard
        if (::tvJumlahWisata.isInitialized) {
            tampilkanRingkasan()
            tampilkanAktivitasTerbaru()
        }
    }

    // Membuka halaman Kelola Wisata
    private fun bukaHalamanWisata() {
        startActivity(
            Intent(this, AdminManageWisataActivity::class.java)
        )
    }

    // Membuka halaman Kelola Pesanan
    private fun bukaHalamanPesanan() {
        startActivity(
            Intent(this, AdminOrdersActivity::class.java)
        )
    }

    // Mengambil jumlah data dari SQLite
    private fun tampilkanRingkasan() {

        val db = AppDatabase.getInstance(this).readableDatabase

        tvJumlahWisata.text =
            hitungData(db, AppDatabase.TABLE_WISATA).toString()

        tvJumlahPesanan.text =
            hitungData(db, AppDatabase.TABLE_ORDERS).toString()

        tvJumlahPengguna.text =
            hitungData(db, AppDatabase.TABLE_USERS).toString()
    }

    // Menghitung jumlah data dalam tabel
    private fun hitungData(
        db: android.database.sqlite.SQLiteDatabase,
        namaTabel: String
    ): Int {

        val cursor = db.rawQuery(
            "SELECT COUNT(*) FROM $namaTabel",
            null
        )

        var jumlah = 0

        if (cursor.moveToFirst()) {
            jumlah = cursor.getInt(0)
        }

        cursor.close()

        return jumlah
    }

    // Mengambil tiga pesanan terbaru dari database
    private fun tampilkanAktivitasTerbaru() {

        layoutAktivitas.removeAllViews()

        val db = AppDatabase.getInstance(this).readableDatabase

        val query = """
            SELECT
                o.wisataNama,
                o.tanggalKunjungan,
                o.status,
                COALESCE(
                    (
                        SELECT u.nama
                        FROM users u
                        WHERE u.email = o.userEmail
                        LIMIT 1
                    ),
                    o.userEmail
                ) AS namaPengguna
            FROM orders o
            ORDER BY o.rowid DESC
            LIMIT 3
        """.trimIndent()

        val cursor = db.rawQuery(query, null)

        if (cursor.count == 0) {

            val kosong = TextView(this)
            kosong.text = "Belum ada aktivitas pesanan."
            kosong.textSize = 13f
            kosong.setTextColor(Color.GRAY)
            kosong.gravity = Gravity.CENTER
            kosong.setPadding(0, dp(25), 0, dp(25))

            layoutAktivitas.addView(kosong)

            cursor.close()
            return
        }

        while (cursor.moveToNext()) {

            val namaPengguna = cursor.getString(
                cursor.getColumnIndexOrThrow("namaPengguna")
            )

            val namaWisata = cursor.getString(
                cursor.getColumnIndexOrThrow("wisataNama")
            )

            val tanggal = cursor.getString(
                cursor.getColumnIndexOrThrow("tanggalKunjungan")
            )

            val status = cursor.getString(
                cursor.getColumnIndexOrThrow("status")
            )

            buatKartuAktivitas(
                namaPengguna,
                namaWisata,
                tanggal,
                status
            )
        }

        cursor.close()
    }

    // Membuat kartu aktivitas terbaru
    private fun buatKartuAktivitas(
        namaPengguna: String,
        namaWisata: String,
        tanggal: String,
        status: String
    ) {

        val kartu = LinearLayout(this)

        kartu.orientation = LinearLayout.HORIZONTAL
        kartu.gravity = Gravity.CENTER_VERTICAL

        kartu.setPadding(
            dp(14),
            dp(12),
            dp(12),
            dp(12)
        )

        // Background kartu
        val background = GradientDrawable()
        background.setColor(Color.WHITE)
        background.cornerRadius = dp(16).toFloat()
        background.setStroke(
            dp(1),
            Color.rgb(238, 235, 224)
        )

        kartu.background = background

        // Informasi pengguna dan pesanan
        val informasi = LinearLayout(this)
        informasi.orientation = LinearLayout.VERTICAL

        val tvNama = TextView(this)
        tvNama.text = namaPengguna
        tvNama.textSize = 13f
        tvNama.setTextColor(Color.rgb(31, 42, 34))
        tvNama.setTypeface(null, Typeface.BOLD)

        val tvDetail = TextView(this)
        tvDetail.text = "$namaWisata • $tanggal"
        tvDetail.textSize = 10f
        tvDetail.setTextColor(Color.GRAY)
        tvDetail.setPadding(0, dp(4), 0, 0)

        informasi.addView(tvNama)
        informasi.addView(tvDetail)

        kartu.addView(
            informasi,
            LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
            )
        )

        // Label status pesanan
        val tvStatus = TextView(this)
        tvStatus.text = status
        tvStatus.textSize = 10f

        tvStatus.setPadding(
            dp(9),
            dp(5),
            dp(9),
            dp(5)
        )

        val warnaStatus = GradientDrawable()

        if (status.equals("Selesai", true)) {

            warnaStatus.setColor(
                Color.rgb(245, 241, 225)
            )

            tvStatus.setTextColor(
                Color.rgb(100, 90, 55)
            )

        } else {

            warnaStatus.setColor(
                Color.rgb(225, 243, 231)
            )

            tvStatus.setTextColor(
                Color.rgb(20, 100, 55)
            )
        }

        warnaStatus.cornerRadius = dp(20).toFloat()
        tvStatus.background = warnaStatus

        kartu.addView(tvStatus)

        // Jarak antar kartu
        val parameter = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        parameter.setMargins(
            0,
            0,
            0,
            dp(9)
        )

        layoutAktivitas.addView(kartu, parameter)
    }

    // Mengubah dp menjadi pixel
    private fun dp(nilai: Int): Int {
        return (
                nilai * resources.displayMetrics.density
                ).toInt()
    }
}
