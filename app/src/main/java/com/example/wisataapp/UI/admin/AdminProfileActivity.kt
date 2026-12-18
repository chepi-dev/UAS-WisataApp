
package com.example.wisataapp.UI.admin

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Data.SessionManager
import com.example.wisataapp.R
import com.example.wisataapp.UI.auth.LoginActivity

class AdminProfileActivity : AppCompatActivity() {

    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_profile)

        sessionManager = SessionManager(this)

        // Mengambil nama dan email admin
        findViewById<TextView>(R.id.tvNamaAdmin).text =
            sessionManager.getUserName()

        findViewById<TextView>(R.id.tvEmailAdmin).text =
            sessionManager.getUserEmail()

        // Tombol kembali
        findViewById<ImageButton>(R.id.btnKembaliProfilAdmin)
            .setOnClickListener {
                finish()
            }

        // Informasi aplikasi
        findViewById<TextView>(R.id.btnTentangJelantara)
            .setOnClickListener {
                tampilkanTentangAplikasi()
            }

        // Tombol logout
        findViewById<TextView>(R.id.btnLogoutAdmin)
            .setOnClickListener {
                tampilkanKonfirmasiLogout()
            }
    }

    // Informasi aplikasi Jelantara
    private fun tampilkanTentangAplikasi() {

        AlertDialog.Builder(this)
            .setTitle("Tentang Jelantara")
            .setMessage(
                "Jelantara adalah aplikasi panduan wisata lokal " +
                        "yang membantu pengguna menemukan destinasi wisata, " +
                        "melakukan pemesanan tiket, dan melihat riwayat pesanan.\n\n" +
                        "Cerita Indah di Setiap Perjalanan."
            )
            .setPositiveButton("Tutup", null)
            .show()
    }

    // Konfirmasi sebelum logout
    private fun tampilkanKonfirmasiLogout() {

        AlertDialog.Builder(this)
            .setTitle("Keluar dari Akun Admin?")
            .setMessage(
                "Apakah kamu yakin ingin keluar dari akun admin Jelantara?"
            )
            .setNegativeButton("Batal", null)
            .setPositiveButton("Ya, Logout") { _, _ ->

                // Menghapus sesi login
                sessionManager.logout()

                // Kembali ke halaman login
                val intent = Intent(this, LoginActivity::class.java)

                intent.flags =
                    Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TASK

                startActivity(intent)
                finish()
            }
            .show()
    }
}
