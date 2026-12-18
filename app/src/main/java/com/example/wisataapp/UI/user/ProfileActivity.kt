
package com.example.wisataapp.UI.user

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Data.SessionManager
import com.example.wisataapp.R
import com.example.wisataapp.UI.auth.LoginActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        sessionManager = SessionManager(this)

        val tvName = findViewById<TextView>(R.id.tvProfileName)
        val tvEmail = findViewById<TextView>(R.id.tvProfileEmail)
        val tvStatus = findViewById<TextView>(R.id.tvProfileStatus)

        val btnBack = findViewById<ImageView>(R.id.btnProfileBack)
        val btnOrders = findViewById<TextView>(R.id.menuProfileOrders)
        val btnFavorite = findViewById<TextView>(R.id.menuProfileFavorite)
        val btnAbout = findViewById<TextView>(R.id.menuProfileAbout)
        val btnLogout = findViewById<TextView>(R.id.menuProfileLogout)

        // Menampilkan nama dan email pengguna
        tvName.text = sessionManager.getUserName()
        tvEmail.text = sessionManager.getUserEmail()

        // Menampilkan status sesuai jenis pengguna
        if (sessionManager.isGuest()) {
            tvStatus.text = "Pengguna Tamu"
        } else {
            tvStatus.text = "Member Jelantara"
        }

        btnBack.setOnClickListener {
            finish()
        }

        btnOrders.setOnClickListener {
            startActivity(Intent(this, MyOrdersActivity::class.java))
        }

        btnFavorite.setOnClickListener {
            startActivity(Intent(this, FavoriteActivity::class.java))
        }

        btnAbout.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }

        btnLogout.setOnClickListener {
            showLogoutDialog()
        }
    }

    private fun showLogoutDialog() {
        AlertDialog.Builder(this)
            .setTitle("Keluar dari Akun?")
            .setMessage("Apakah kamu yakin ingin keluar dari akun Jelantara?")
            .setNegativeButton("Batal", null)
            .setPositiveButton("Keluar") { _, _ ->

                sessionManager.logout()

                val intent = Intent(this, LoginActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
                }

                startActivity(intent)
                finish()
            }
            .show()
    }
}
