package com.example.wisataapp.UI.auth

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.Data.SessionManager
import com.example.wisataapp.UI.admin.AdminDashboardActivity
import com.example.wisataapp.UI.user.MainActivity
import com.example.wisataapp.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        Handler(Looper.getMainLooper()).postDelayed({

            val preferences = getSharedPreferences(
                "wisata_preferences",
                MODE_PRIVATE
            )
            val onboardingSelesai = preferences.getBoolean(
                "onboarding_completed",
                false
            )

            val sessionManager = SessionManager(this)

            if (!onboardingSelesai) {
                // Pengguna baru masuk ke Onboarding
                startActivity(Intent(this, OnboardingActivity::class.java))
            } else if (!sessionManager.isLoggedIn()) {
                // Onboarding selesai, tetapi belum login
                startActivity(Intent(this, LoginActivity::class.java))
            } else if (sessionManager.getUserRole() == "admin") {
                // Sudah login sebagai Admin
                startActivity(Intent(this, AdminDashboardActivity::class.java))
            } else {
                // Sudah login sebagai User / Tamu
                startActivity(Intent(this, MainActivity::class.java))
            }

            finish()

        }, 2500)
    }
}