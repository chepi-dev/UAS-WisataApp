
package com.example.wisataapp.UI.auth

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

            val tujuan = if (!onboardingSelesai) {
                OnboardingActivity::class.java
            } else {
                LoginActivity::class.java
            }

            val intent = Intent(this, tujuan)
            startActivity(intent)
            finish()

        }, 2500)
    }
}
