
package com.example.wisataapp.UI.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Data.local.UserDao
import com.example.wisataapp.R

class ResetPasswordActivity : AppCompatActivity() {

    private lateinit var etNewPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var userDao: UserDao

    private var email = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reset_password)

        userDao = UserDao(this)

        etNewPassword = findViewById(R.id.et_new_password)
        etConfirmPassword = findViewById(R.id.et_confirm_password)

        val btnResetPassword =
            findViewById<Button>(R.id.btn_reset_password)

        val tvBack = findViewById<TextView>(R.id.tv_back_forgot)

        email = intent.getStringExtra("EMAIL_RESET") ?: ""

        // Memastikan email tersedia
        if (email.isEmpty() || !userDao.cekEmailTerdaftar(email)) {
            Toast.makeText(
                this,
                "Data email tidak valid. Silakan ulangi proses.",
                Toast.LENGTH_LONG
            ).show()

            finish()
            return
        }

        btnResetPassword.setOnClickListener {
            simpanPasswordBaru()
        }

        tvBack.setOnClickListener {
            finish()
        }
    }

    private fun simpanPasswordBaru() {

        val passwordBaru = etNewPassword.text.toString()
        val konfirmasiPassword = etConfirmPassword.text.toString()

        if (passwordBaru.isEmpty()) {
            etNewPassword.error = "Kata sandi harus diisi"
            return
        }

        if (passwordBaru.length < 6) {
            etNewPassword.error = "Minimal 6 karakter"
            return
        }

        if (konfirmasiPassword.isEmpty()) {
            etConfirmPassword.error = "Konfirmasi kata sandi harus diisi"
            return
        }

        if (passwordBaru != konfirmasiPassword) {
            etConfirmPassword.error = "Kata sandi tidak sama"
            return
        }

        val berhasil = userDao.updatePassword(
            email,
            passwordBaru
        )

        if (berhasil) {

            Toast.makeText(
                this,
                "Kata sandi berhasil diperbarui. Silakan login kembali.",
                Toast.LENGTH_LONG
            ).show()

            val intent = Intent(
                this,
                LoginActivity::class.java
            )

            intent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)

        } else {

            Toast.makeText(
                this,
                "Gagal memperbarui kata sandi. Silakan coba lagi.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
