
package com.example.wisataapp.Data

import android.content.Context

class SessionManager(context: Context) {

    private val prefs = context.getSharedPreferences(
        "JELANTARA_SESSION",
        Context.MODE_PRIVATE
    )

    // Menyimpan sesi pengguna yang login
    fun saveSession(nama: String, email: String, role: String) {
        prefs.edit().apply {
            putBoolean("IS_LOGGED_IN", true)
            putBoolean("IS_GUEST", false)
            putString("USER_NAME", nama)
            putString("USER_EMAIL", email)
            putString("USER_ROLE", role)
            apply()
        }
    }

    // Menyimpan sesi pengguna tamu
    fun saveGuestSession() {
        prefs.edit().apply {
            putBoolean("IS_LOGGED_IN", true)
            putBoolean("IS_GUEST", true)
            putString("USER_NAME", "Tamu Jelantara")
            putString("USER_EMAIL", "tamu@jelantara.id")
            putString("USER_ROLE", "guest")
            apply()
        }
    }

    fun isLoggedIn(): Boolean {
        return prefs.getBoolean("IS_LOGGED_IN", false)
    }

    fun isGuest(): Boolean {
        return prefs.getBoolean("IS_GUEST", false) ||
                getUserEmail() == "tamu@jelantara.id"
    }

    fun getUserName(): String {
        return prefs.getString(
            "USER_NAME",
            "Tamu Jelantara"
        ) ?: "Tamu Jelantara"
    }

    fun getUserEmail(): String {
        return prefs.getString(
            "USER_EMAIL",
            "tamu@jelantara.id"
        ) ?: "tamu@jelantara.id"
    }

    fun getUserRole(): String {
        return prefs.getString(
            "USER_ROLE",
            "user"
        ) ?: "user"
    }

    fun logout() {
        prefs.edit().clear().apply()
    }
}
