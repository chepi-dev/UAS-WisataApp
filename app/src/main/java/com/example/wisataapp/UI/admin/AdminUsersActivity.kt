
package com.example.wisataapp.UI.admin

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.widget.EditText
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Data.local.AppDatabase
import com.example.wisataapp.R

data class AdminUser(
    val nama: String,
    val email: String,
    val role: String
)

class AdminUsersActivity : AppCompatActivity() {

    private lateinit var layoutDaftar: LinearLayout
    private lateinit var etCari: EditText
    private lateinit var tvJumlah: TextView

    private val semuaPengguna = mutableListOf<AdminUser>()
    private var kataKunci = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_users)

        layoutDaftar = findViewById(R.id.layoutDaftarPenggunaAdmin)
        etCari = findViewById(R.id.etCariPenggunaAdmin)
        tvJumlah = findViewById(R.id.tvJumlahPenggunaAdmin)

        findViewById<ImageButton>(R.id.btnBackAdminUsers)
            .setOnClickListener {
                finish()
            }

        etCari.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?, start: Int, before: Int, count: Int
            ) {
                kataKunci = s.toString()
                tampilkanPengguna()
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        ambilDataPengguna()
    }

    override fun onResume() {
        super.onResume()
        ambilDataPengguna()
    }

    private fun ambilDataPengguna() {
        semuaPengguna.clear()

        val db = AppDatabase.getInstance(this).readableDatabase

        val cursor = db.rawQuery(
            """
            SELECT nama, email, role
            FROM users
            ORDER BY
                CASE WHEN role = 'admin' THEN 0 ELSE 1 END,
                nama ASC
            """.trimIndent(),
            null
        )

        if (cursor.moveToFirst()) {
            do {
                semuaPengguna.add(
                    AdminUser(
                        nama = cursor.getString(0),
                        email = cursor.getString(1),
                        role = cursor.getString(2)
                    )
                )
            } while (cursor.moveToNext())
        }

        cursor.close()
        tampilkanPengguna()
    }

    private fun tampilkanPengguna() {
        layoutDaftar.removeAllViews()

        val hasilFilter = semuaPengguna.filter {
            it.nama.contains(kataKunci, true) ||
                    it.email.contains(kataKunci, true)
        }

        tvJumlah.text = "${semuaPengguna.size} Akun"

        if (hasilFilter.isEmpty()) {
            val kosong = TextView(this)
            kosong.text = "Pengguna tidak ditemukan."
            kosong.textSize = 14f
            kosong.gravity = Gravity.CENTER
            kosong.setTextColor(Color.GRAY)
            kosong.setPadding(12, 50, 12, 50)
            layoutDaftar.addView(kosong)
            return
        }

        for (pengguna in hasilFilter) {
            buatKartuPengguna(pengguna)
        }
    }

    private fun buatKartuPengguna(pengguna: AdminUser) {
        val kartu = LinearLayout(this)
        kartu.orientation = LinearLayout.HORIZONTAL
        kartu.gravity = Gravity.CENTER_VERTICAL
        kartu.setPadding(dp(14), dp(14), dp(14), dp(14))

        val background = GradientDrawable()
        background.setColor(Color.WHITE)
        background.cornerRadius = dp(16).toFloat()
        background.setStroke(dp(1), Color.rgb(235, 235, 225))
        kartu.background = background

        val ikon = TextView(this)
        ikon.layoutParams = LinearLayout.LayoutParams(dp(42), dp(42))
        ikon.gravity = Gravity.CENTER
        ikon.text = if (pengguna.role.equals("admin", true)) "♙" else "♟"
        ikon.textSize = 20f
        ikon.setTextColor(Color.rgb(20, 83, 45))

        val bgIkon = GradientDrawable()
        bgIkon.cornerRadius = dp(14).toFloat()
        bgIkon.setColor(
            if (pengguna.role.equals("admin", true))
                Color.rgb(255, 231, 215)
            else
                Color.rgb(225, 243, 230)
        )
        ikon.background = bgIkon

        kartu.addView(ikon)

        val informasi = LinearLayout(this)
        informasi.orientation = LinearLayout.VERTICAL
        informasi.setPadding(dp(12), 0, dp(6), 0)

        val nama = TextView(this)
        nama.text = pengguna.nama
        nama.textSize = 13f
        nama.setTextColor(Color.rgb(31, 42, 34))
        nama.setTypeface(null, Typeface.BOLD)

        val email = TextView(this)
        email.text = pengguna.email
        email.textSize = 11f
        email.setTextColor(Color.GRAY)

        informasi.addView(nama)
        informasi.addView(email)

        kartu.addView(
            informasi,
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        val role = TextView(this)
        role.text = if (pengguna.role.equals("admin", true)) "Admin" else "User"
        role.textSize = 10f
        role.setPadding(dp(9), dp(5), dp(9), dp(5))
        role.setTextColor(
            if (pengguna.role.equals("admin", true))
                Color.rgb(145, 75, 30)
            else
                Color.rgb(20, 83, 45)
        )

        val bgRole = GradientDrawable()
        bgRole.cornerRadius = dp(20).toFloat()
        bgRole.setColor(
            if (pengguna.role.equals("admin", true))
                Color.rgb(255, 231, 215)
            else
                Color.rgb(225, 243, 230)
        )
        role.background = bgRole

        kartu.addView(role)

        val parameter = LinearLayout.LayoutParams(-1, -2)
        parameter.bottomMargin = dp(10)
        layoutDaftar.addView(kartu, parameter)
    }

    private fun dp(nilai: Int): Int {
        return (nilai * resources.displayMetrics.density).toInt()
    }
}
