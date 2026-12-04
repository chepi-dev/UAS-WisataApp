
package com.example.wisataapp.UI

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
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

            val sudahLogin = preferences.getBoolean(
                "is_logged_in",
                false
            )

            if (!onboardingSelesai) {
                // Pengguna baru masuk ke Onboarding
                startActivity(Intent(this, OnboardingActivity::class.java))

            } else if (!sudahLogin) {
                // Onboarding selesai, tetapi belum login
                startActivity(Intent(this, LoginActivity::class.java))

            } else {
                // Pengguna sudah login atau masuk sebagai tamu
                startActivity(Intent(this, MainActivity::class.java))
            }

            finish()

        }, 2500)
    }
}
