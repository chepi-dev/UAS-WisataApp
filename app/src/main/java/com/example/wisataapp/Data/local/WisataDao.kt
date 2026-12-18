
package com.example.wisataapp.Data.local

import android.content.ContentValues
import android.content.Context
import com.example.wisataapp.Data.DataDummy
import com.example.wisataapp.Model.Wisata

class WisataDao(context: Context) {

    private val dbHelper = AppDatabase.getInstance(context)

    // Mengambil seluruh data wisata
    fun getAllWisata(): List<Wisata> {

        val list = mutableListOf<Wisata>()
        val db = dbHelper.readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM ${AppDatabase.TABLE_WISATA} ORDER BY id DESC",
            null
        )

        val daftarDummy = DataDummy.getListWisata()

        if (cursor.moveToFirst()) {
            do {

                val id = cursor.getInt(
                    cursor.getColumnIndexOrThrow("id")
                )

                val nama = cursor.getString(
                    cursor.getColumnIndexOrThrow("nama")
                )

                val gambarId = cursor.getInt(
                    cursor.getColumnIndexOrThrow("gambarResId")
                )

                val gambarPath = cursor.getString(
                    cursor.getColumnIndexOrThrow("gambarPath")
                ) ?: ""

                val teksGambarPaths = cursor.getString(
                    cursor.getColumnIndexOrThrow("gambarPaths")
                ) ?: ""

                // Mencocokkan wisata bawaan berdasarkan nama
                val wisataDummy = daftarDummy.find {
                    it.nama.equals(nama, ignoreCase = true)
                }

                // Mengambil gambar bawaan
                val daftarGambarDummy = wisataDummy?.gambarResIds
                    ?: arrayListOf(gambarId)

                // Mengambil foto dari galeri Admin
                val daftarPath = if (teksGambarPaths.isNotEmpty()) {
                    ArrayList(
                        teksGambarPaths.split("|").filter {
                            it.isNotBlank()
                        }
                    )
                } else if (gambarPath.isNotEmpty()) {
                    arrayListOf(gambarPath)
                } else {
                    arrayListOf()
                }

                // Memilih gambar sesuai jenis wisata
                val daftarGambar = if (wisataDummy != null) {
                    daftarGambarDummy
                } else {
                    arrayListOf(gambarId)
                }

                list.add(
                    Wisata(
                        id = id,
                        nama = nama,
                        lokasi = cursor.getString(
                            cursor.getColumnIndexOrThrow("lokasi")
                        ),
                        kategori = cursor.getString(
                            cursor.getColumnIndexOrThrow("kategori")
                        ),
                        hargaTiket = cursor.getString(
                            cursor.getColumnIndexOrThrow("hargaTiket")
                        ),
                        jamBuka = cursor.getString(
                            cursor.getColumnIndexOrThrow("jamBuka")
                        ),
                        rating = cursor.getString(
                            cursor.getColumnIndexOrThrow("rating")
                        ),
                        jumlahUlasan = cursor.getString(
                            cursor.getColumnIndexOrThrow("jumlahUlasan")
                        ),
                        deskripsi = cursor.getString(
                            cursor.getColumnIndexOrThrow("deskripsi")
                        ),
                        koordinatMaps = cursor.getString(
                            cursor.getColumnIndexOrThrow("koordinatMaps")
                        ),
                        gambarResId = gambarId,
                        gambarResIds = ArrayList(daftarGambar),
                        gambarPath = daftarPath.firstOrNull() ?: "",
                        gambarPaths = daftarPath
                    )
                )

            } while (cursor.moveToNext())
        }

        cursor.close()

        return list
    }

    // Menambahkan wisata
    fun insertWisata(wisata: Wisata): Long {

        val db = dbHelper.writableDatabase

        val values = ContentValues().apply {
            put("nama", wisata.nama)
            put("lokasi", wisata.lokasi)
            put("kategori", wisata.kategori)
            put("hargaTiket", wisata.hargaTiket)
            put("jamBuka", wisata.jamBuka)
            put("rating", wisata.rating)
            put("jumlahUlasan", wisata.jumlahUlasan)
            put("deskripsi", wisata.deskripsi)
            put("koordinatMaps", wisata.koordinatMaps)
            put("gambarResId", wisata.gambarResId)
            put("gambarPath", wisata.gambarPaths.firstOrNull() ?: "")
            put("gambarPaths", wisata.gambarPaths.joinToString("|"))
        }

        return db.insert(
            AppDatabase.TABLE_WISATA,
            null,
            values
        )
    }

    // Memperbarui wisata
    fun updateWisata(wisata: Wisata): Int {

        val db = dbHelper.writableDatabase

        val values = ContentValues().apply {
            put("nama", wisata.nama)
            put("lokasi", wisata.lokasi)
            put("kategori", wisata.kategori)
            put("hargaTiket", wisata.hargaTiket)
            put("jamBuka", wisata.jamBuka)
            put("rating", wisata.rating)
            put("jumlahUlasan", wisata.jumlahUlasan)
            put("deskripsi", wisata.deskripsi)
            put("koordinatMaps", wisata.koordinatMaps)
            put("gambarResId", wisata.gambarResId)
            put("gambarPath", wisata.gambarPaths.firstOrNull() ?: "")
            put("gambarPaths", wisata.gambarPaths.joinToString("|"))
        }

        return db.update(
            AppDatabase.TABLE_WISATA,
            values,
            "id = ?",
            arrayOf(wisata.id.toString())
        )
    }

    // Menghapus wisata
    fun deleteWisata(id: Int): Int {

        val db = dbHelper.writableDatabase

        return db.delete(
            AppDatabase.TABLE_WISATA,
            "id = ?",
            arrayOf(id.toString())
        )
    }
}
