
package com.example.wisataapp.UI

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.databinding.ActivityOnboardingBinding

class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnNext.setOnClickListener {
            bukaBeranda()
        }

        binding.btnSkip.setOnClickListener {
            bukaBeranda()
        }
    }

    private fun bukaBeranda() {

        // Menandai bahwa onboarding sudah selesai
        getSharedPreferences("wisata_preferences", MODE_PRIVATE)
            .edit()
            .putBoolean("onboarding_completed", true)
            .apply()

        // Membuka halaman Beranda
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)

        finish()
    }
}