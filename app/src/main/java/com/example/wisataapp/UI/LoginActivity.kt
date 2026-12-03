
package com.example.wisataapp.UI

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.R

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etEmail = findViewById(R.id.et_email)
        etPassword = findViewById(R.id.et_password)

        val btnLogin = findViewById<Button>(R.id.btn_login)
        val btnGuest = findViewById<Button>(R.id.btn_guest)
        val tvRegister = findViewById<TextView>(R.id.tv_go_register)
        val tvForgot = findViewById<TextView>(R.id.tv_forgot_password)

        // Tombol Masuk
        btnLogin.setOnClickListener {
            prosesLogin()
        }

        // Masuk sebagai Tamu
        btnGuest.setOnClickListener {
            masukKeBeranda()
        }

        // Pindah ke halaman pendaftaran
        tvRegister.setOnClickListener {
            val intent = Intent(this, RegistrationActivity::class.java)
            startActivity(intent)
        }

        // Lupa kata sandi
        tvForgot.setOnClickListener {
            Toast.makeText(
                this,
                "Fitur lupa kata sandi belum tersedia",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun prosesLogin() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(
                this,
                "Email dan kata sandi harus diisi",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Format email tidak valid"
            return
        }

        Toast.makeText(
            this,
            "Login demo berhasil",
            Toast.LENGTH_SHORT
        ).show()

        masukKeBeranda()
    }

    private fun masukKeBeranda() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}
