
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
        private const val DATABASE_VERSION = 1

        // Nama Tabel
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

        // 1. Tabel Destinasi Wisata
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
                gambarResId INTEGER NOT NULL
            )
        """.trimIndent())

        // 2. Tabel Pengguna
        db.execSQL("""
            CREATE TABLE $TABLE_USERS (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nama TEXT NOT NULL,
                email TEXT UNIQUE NOT NULL,
                password TEXT NOT NULL,
                role TEXT NOT NULL
            )
        """.trimIndent())

        // 3. Tabel Pesanan Tiket dan Rating
        db.execSQL("""
            CREATE TABLE $TABLE_ORDERS (
                bookingCode TEXT PRIMARY KEY,
                userEmail TEXT NOT NULL,
                wisataId INTEGER NOT NULL,
                wisataNama TEXT NOT NULL,
                wisataLokasi TEXT NOT NULL,
                gambarResId INTEGER NOT NULL,
                tanggalKunjungan TEXT NOT NULL,
                jumlahTiket INTEGER NOT NULL,
                totalBayar INTEGER NOT NULL,
                metodeBayar TEXT NOT NULL,
                status TEXT NOT NULL,
                rating REAL DEFAULT 0,
                ulasan TEXT DEFAULT ''
            )
        """.trimIndent())

        // Masukkan data awal
        seedInitialData(db)
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {

        db.execSQL("DROP TABLE IF EXISTS $TABLE_WISATA")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_ORDERS")

        onCreate(db)
    }

    // Memperbarui ID gambar setiap database dibuka
    override fun onOpen(db: SQLiteDatabase) {
        super.onOpen(db)

        // Pastikan database bisa ditulis
        if (db.isReadOnly) {
            return
        }

        val daftarWisata = DataDummy.getListWisata()

        for (item in daftarWisata) {

            val values = ContentValues().apply {
                put("gambarResId", item.gambarResId)
            }

            // Perbarui gambar pada tabel wisata
            db.update(
                TABLE_WISATA,
                values,
                "nama = ?",
                arrayOf(item.nama)
            )

            // Perbarui gambar pada riwayat pesanan
            db.update(
                TABLE_ORDERS,
                values,
                "wisataNama = ?",
                arrayOf(item.nama)
            )
        }
    }

    // Mengisi data awal
    private fun seedInitialData(db: SQLiteDatabase) {

        // Akun Admin Default
        val adminValues = ContentValues().apply {
            put("nama", "Admin Jelantara")
            put("email", "admin@jelantara.id")
            put("password", "admin123")
            put("role", "admin")
        }

        db.insert(TABLE_USERS, null, adminValues)

        // Memasukkan data wisata dari DataDummy
        for (item in DataDummy.getListWisata()) {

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
            }

            db.insert(TABLE_WISATA, null, values)
        }
    }
}
