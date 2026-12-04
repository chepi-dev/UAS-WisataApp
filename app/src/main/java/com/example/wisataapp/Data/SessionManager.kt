package com.example.wisataapp.Data

import android.content.Context

class SessionManager(context: Context) {

    private val prefs = context.getSharedPreferences("JELANTARA_SESSION", Context.MODE_PRIVATE)

    fun saveSession(nama: String, email: String, role: String) {
        prefs.edit().apply {
            putBoolean("IS_LOGGED_IN", true)
            putString("USER_NAME", nama)
            putString("USER_EMAIL", email)
            putString("USER_ROLE", role)
            apply()
        }
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean("IS_LOGGED_IN", false)
    fun getUserName(): String = prefs.getString("USER_NAME", "Tamu Jelantara") ?: "Tamu Jelantara"
    fun getUserEmail(): String = prefs.getString("USER_EMAIL", "tamu@jelantara.id") ?: "tamu@jelantara.id"
    fun getUserRole(): String = prefs.getString("USER_ROLE", "user") ?: "user"

    fun logout() {
        prefs.edit().clear().apply()
    }
}