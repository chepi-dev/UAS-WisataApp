package com.example.wisataapp.UI.auth

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.wisataapp.Data.local.UserDao
import com.example.wisataapp.R

class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var userDao: UserDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val ime = insets.getInsets(WindowInsetsCompat.Type.ime())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                maxOf(systemBars.bottom, ime.bottom)
            )
            insets
        }

        userDao = UserDao(this)

        etEmail = findViewById(R.id.et_forgot_email)

        val btnCheckEmail = findViewById<Button>(R.id.btn_check_email)
        val tvBackLogin = findViewById<TextView>(R.id.tv_back_login)

        btnCheckEmail.setOnClickListener {
            cekEmail()
        }

        tvBackLogin.setOnClickListener {
            finish()
        }
    }

    private fun cekEmail() {

        val email = etEmail.text.toString().trim()

        if (email.isEmpty()) {
            etEmail.error = "Email harus diisi"
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Format email tidak valid"
            return
        }

        if (userDao.cekEmailTerdaftar(email)) {

            val intent = Intent(
                this,
                ResetPasswordActivity::class.java
            )

            intent.putExtra("EMAIL_RESET", email)
            startActivity(intent)

        } else {

            Toast.makeText(
                this,
                "Email tidak ditemukan. Periksa kembali email kamu.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}