package com.example.wisataapp.Data.local

import android.content.ContentValues
import android.content.Context
import com.example.wisataapp.Model.User

class UserDao(context: Context) {

    private val dbHelper = AppDatabase.getInstance(context)

    fun registerUser(user: User): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("nama", user.nama)
            put("email", user.email)
            put("password", user.password)
            put("role", user.role)
        }
        return db.insert(AppDatabase.TABLE_USERS, null, values)
    }

    fun loginUser(email: String, password: String): User? {
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM ${AppDatabase.TABLE_USERS} WHERE email = ? AND password = ?",
            arrayOf(email, password)
        )
        var user: User? = null
        if (cursor.moveToFirst()) {
            user = User(
                id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                nama = cursor.getString(cursor.getColumnIndexOrThrow("nama")),
                email = cursor.getString(cursor.getColumnIndexOrThrow("email")),
                password = cursor.getString(cursor.getColumnIndexOrThrow("password")),
                role = cursor.getString(cursor.getColumnIndexOrThrow("role"))
            )
        }
        cursor.close()
        return user
    }
}