
package com.example.wisataapp.UI.auth

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.TextView
import android.widget.ViewFlipper
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.R

class OnboardingActivity : AppCompatActivity() {

    private lateinit var viewFlipper: ViewFlipper
    private lateinit var btnNext: Button
    private lateinit var btnSkip: TextView

    private lateinit var indicator1: View
    private lateinit var indicator2: View
    private lateinit var indicator3: View

    private var halamanSekarang = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        viewFlipper = findViewById(R.id.viewFlipper)
        btnNext = findViewById(R.id.btnNext)
        btnSkip = findViewById(R.id.btnSkip)

        indicator1 = findViewById(R.id.indicator1)
        indicator2 = findViewById(R.id.indicator2)
        indicator3 = findViewById(R.id.indicator3)

        btnNext.setOnClickListener {
            if (halamanSekarang < 2) {
                halamanSekarang++

                viewFlipper.inAnimation = AnimationUtils.loadAnimation(
                    this,
                    android.R.anim.slide_in_left
                )

                viewFlipper.outAnimation = AnimationUtils.loadAnimation(
                    this,
                    android.R.anim.slide_out_right
                )

                viewFlipper.showNext()
                perbaruiIndikator()

            } else {
                bukaLogin()
            }
        }

        btnSkip.setOnClickListener {
            bukaLogin()
        }

        perbaruiIndikator()
    }

    private fun perbaruiIndikator() {

        indicator1.setBackgroundResource(R.drawable.bg_onboarding_indicator)
        indicator2.setBackgroundResource(R.drawable.bg_onboarding_indicator)
        indicator3.setBackgroundResource(R.drawable.bg_onboarding_indicator)

        when (halamanSekarang) {
            0 -> indicator1.setBackgroundResource(
                R.drawable.bg_onboarding_indicator_active
            )

            1 -> indicator2.setBackgroundResource(
                R.drawable.bg_onboarding_indicator_active
            )

            2 -> indicator3.setBackgroundResource(
                R.drawable.bg_onboarding_indicator_active
            )
        }

        if (halamanSekarang == 2) {
            btnNext.text = "Mulai Jelajah  ➜"
        } else {
            btnNext.text = "Selanjutnya  ➜"
        }
    }

    private fun bukaLogin() {

        val preferences = getSharedPreferences(
            "wisata_preferences",
            MODE_PRIVATE
        )

        preferences.edit()
            .putBoolean("onboarding_completed", true)
            .apply()

        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)

        finish()
    }
}
