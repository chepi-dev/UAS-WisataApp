package com.example.wisataapp.UI.auth

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Data.SessionManager
import com.example.wisataapp.Data.local.UserDao
import com.example.wisataapp.R
import com.example.wisataapp.UI.admin.AdminDashboardActivity
import com.example.wisataapp.UI.user.MainActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var userDao: UserDao
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        userDao = UserDao(this)
        sessionManager = SessionManager(this)

        etEmail = findViewById(R.id.et_email)
        etPassword = findViewById(R.id.et_password)

        val btnLogin = findViewById<Button>(R.id.btn_login)
        val btnGuest = findViewById<Button>(R.id.btn_guest)
        val tvRegister = findViewById<TextView>(R.id.tv_go_register)
        val tvForgot = findViewById<TextView>(R.id.tv_forgot_password)

        btnLogin.setOnClickListener {
            prosesLogin()
        }

        btnGuest.setOnClickListener {
            sessionManager.saveSession("Tamu Jelantara", "tamu@jelantara.id", "user")
            masukKeBerandaUser()
        }

        tvRegister.setOnClickListener {
            startActivity(Intent(this, RegistrationActivity::class.java))
        }

        tvForgot.setOnClickListener {
            Toast.makeText(this, "Gunakan akun terdaftar atau admin@jelantara.id (admin123)", Toast.LENGTH_LONG).show()
        }
    }

    private fun prosesLogin() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Email dan kata sandi harus diisi", Toast.LENGTH_SHORT).show()
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Format email tidak valid"
            return
        }

        val user = userDao.loginUser(email, password)
        if (user != null) {
            sessionManager.saveSession(user.nama, user.email, user.role)
            Toast.makeText(this, "Selamat datang, ${user.nama}!", Toast.LENGTH_SHORT).show()

            if (user.role == "admin") {
                startActivity(Intent(this, AdminDashboardActivity::class.java))
                finish()
            } else {
                masukKeBerandaUser()
            }
        } else {
            Toast.makeText(this, "Email atau kata sandi salah", Toast.LENGTH_SHORT).show()
        }
    }

    private fun masukKeBerandaUser() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}