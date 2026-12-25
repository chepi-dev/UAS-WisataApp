
package com.example.wisataapp.Data.local

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.wisataapp.Data.DataDummy

class AppDatabase(context: Context) :
    SQLiteOpenHelper(
        context.applicationContext,
        DATABASE_NAME,
        null,
        DATABASE_VERSION
    ) {

    companion object {
        private const val DATABASE_NAME = "jelantara.db"
        private const val DATABASE_VERSION = 5

        const val TABLE_WISATA = "wisata"
        const val TABLE_USERS = "users"
        const val TABLE_ORDERS = "orders"

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: AppDatabase(context).also {
                    INSTANCE = it
                }
            }
        }
    }

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL("""
            CREATE TABLE $TABLE_WISATA (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nama TEXT NOT NULL,
                lokasi TEXT NOT NULL,
                kategori TEXT NOT NULL,
                hargaTiket TEXT NOT NULL,
                jamBuka TEXT NOT NULL,
                rating TEXT NOT NULL,
                jumlahUlasan TEXT NOT NULL,
                deskripsi TEXT NOT NULL,
                koordinatMaps TEXT NOT NULL,
                gambarResId INTEGER NOT NULL,
                gambarPath TEXT DEFAULT '',
                gambarPaths TEXT DEFAULT ''
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $TABLE_USERS (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nama TEXT NOT NULL,
                email TEXT UNIQUE NOT NULL,
                password TEXT NOT NULL,
                role TEXT NOT NULL
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $TABLE_ORDERS (
                bookingCode TEXT PRIMARY KEY,
                userEmail TEXT NOT NULL,
                namaPemesan TEXT DEFAULT '',
                wisataId INTEGER NOT NULL,
                wisataNama TEXT NOT NULL,
                wisataLokasi TEXT NOT NULL,
                gambarResId INTEGER NOT NULL,
                gambarPath TEXT DEFAULT '',
                tanggalKunjungan TEXT NOT NULL,
                jumlahTiket INTEGER NOT NULL,
                totalBayar INTEGER NOT NULL,
                metodeBayar TEXT NOT NULL,
                status TEXT NOT NULL,
                rating REAL DEFAULT 0,
                ulasan TEXT DEFAULT ''
            )
        """.trimIndent())

        seedInitialData(db)
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {

        if (oldVersion < 2) {
            db.execSQL(
                "ALTER TABLE $TABLE_ORDERS ADD COLUMN namaPemesan TEXT DEFAULT ''"
            )
        }

        if (oldVersion < 3) {
            db.execSQL(
                "ALTER TABLE $TABLE_WISATA ADD COLUMN gambarPath TEXT DEFAULT ''"
            )
        }

        if (oldVersion < 4) {
            db.execSQL(
                "ALTER TABLE $TABLE_ORDERS ADD COLUMN gambarPath TEXT DEFAULT ''"
            )
        }

        if (oldVersion < 5) {
            db.execSQL(
                "ALTER TABLE $TABLE_WISATA ADD COLUMN gambarPaths TEXT DEFAULT ''"
            )
        }
    }

    override fun onOpen(db: SQLiteDatabase) {
        super.onOpen(db)

        if (db.isReadOnly) return

        sinkronisasiWisataBawaan(db)
    }

    private fun sinkronisasiWisataBawaan(db: SQLiteDatabase) {

        val daftarWisata = DataDummy.getListWisata()

        for (item in daftarWisata) {

            val cursor = db.rawQuery(
                "SELECT id FROM $TABLE_WISATA WHERE nama = ? LIMIT 1",
                arrayOf(item.nama)
            )

            val sudahAda = cursor.moveToFirst()
            cursor.close()

            if (!sudahAda) {

                val values = ContentValues().apply {
                    put("nama", item.nama)
                    put("lokasi", item.lokasi)
                    put("kategori", item.kategori)
                    put("hargaTiket", item.hargaTiket)
                    put("jamBuka", item.jamBuka)
                    put("rating", item.rating)
                    put("jumlahUlasan", item.jumlahUlasan)
                    put("deskripsi", item.deskripsi)
                    put("koordinatMaps", item.koordinatMaps)
                    put("gambarResId", item.gambarResId)
                    put("gambarPath", "")
                    put("gambarPaths", "")
                }

                db.insert(TABLE_WISATA, null, values)

            } else {

                // Hanya memperbarui ID gambar bawaan.
                // Data wisata yang sudah diedit admin tetap dipertahankan.
                val imageValues = ContentValues().apply {
                    put("gambarResId", item.gambarResId)
                }

                db.update(
                    TABLE_WISATA,
                    imageValues,
                    "nama = ?",
                    arrayOf(item.nama)
                )
            }

            // Memperbarui gambar pada pesanan lama.
            val orderValues = ContentValues().apply {
                put("gambarResId", item.gambarResId)
            }

            db.update(
                TABLE_ORDERS,
                orderValues,
                "wisataNama = ?",
                arrayOf(item.nama)
            )
        }
    }

    private fun seedInitialData(db: SQLiteDatabase) {

        val adminValues = ContentValues().apply {
            put("nama", "Admin Jelantara")
            put("email", "admin@jelantara.id")
            put("password", "admin123")
            put("role", "admin")
        }

        db.insert(TABLE_USERS, null, adminValues)

        val daftarWisata = DataDummy.getListWisata()

        for (item in daftarWisata) {

            val values = ContentValues().apply {
                put("nama", item.nama)
                put("lokasi", item.lokasi)
                put("kategori", item.kategori)
                put("hargaTiket", item.hargaTiket)
                put("jamBuka", item.jamBuka)
                put("rating", item.rating)
                put("jumlahUlasan", item.jumlahUlasan)
                put("deskripsi", item.deskripsi)
                put("koordinatMaps", item.koordinatMaps)
                put("gambarResId", item.gambarResId)
                put("gambarPath", "")
                put("gambarPaths", "")
            }

            db.insert(TABLE_WISATA, null, values)
        }
    }
}
