package com.example.wisataapp.Data.local

import android.content.ContentValues
import android.content.Context
import com.example.wisataapp.Model.Wisata

class WisataDao(context: Context) {

    private val dbHelper = AppDatabase.getInstance(context)

    fun getAllWisata(): List<Wisata> {
        val list = mutableListOf<Wisata>()
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM ${AppDatabase.TABLE_WISATA} ORDER BY id DESC", null)

        if (cursor.moveToFirst()) {
            do {
                val gambarId = cursor.getInt(cursor.getColumnIndexOrThrow("gambarResId"))
                list.add(
                    Wisata(
                        id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        nama = cursor.getString(cursor.getColumnIndexOrThrow("nama")),
                        lokasi = cursor.getString(cursor.getColumnIndexOrThrow("lokasi")),
                        kategori = cursor.getString(cursor.getColumnIndexOrThrow("kategori")),
                        hargaTiket = cursor.getString(cursor.getColumnIndexOrThrow("hargaTiket")),
                        jamBuka = cursor.getString(cursor.getColumnIndexOrThrow("jamBuka")),
                        rating = cursor.getString(cursor.getColumnIndexOrThrow("rating")),
                        jumlahUlasan = cursor.getString(cursor.getColumnIndexOrThrow("jumlahUlasan")),
                        deskripsi = cursor.getString(cursor.getColumnIndexOrThrow("deskripsi")),
                        koordinatMaps = cursor.getString(cursor.getColumnIndexOrThrow("koordinatMaps")),
                        gambarResId = gambarId,
                        gambarResIds = arrayListOf(gambarId)
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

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
        }
        return db.insert(AppDatabase.TABLE_WISATA, null, values)
    }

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
        }
        return db.update(AppDatabase.TABLE_WISATA, values, "id = ?", arrayOf(wisata.id.toString()))
    }

    fun deleteWisata(id: Int): Int {
        val db = dbHelper.writableDatabase
        return db.delete(AppDatabase.TABLE_WISATA, "id = ?", arrayOf(id.toString()))
    }
}