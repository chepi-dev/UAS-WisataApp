
package com.example.wisataapp.Data.local

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import com.example.wisataapp.Model.Order
import java.util.Locale

class OrderDao(context: Context) {

    private val dbHelper = AppDatabase.getInstance(context)

    fun insertOrder(order: Order): Long {
        val db = dbHelper.writableDatabase

        val values = ContentValues().apply {
            put("bookingCode", order.bookingCode)
            put("userEmail", order.userEmail)
            put("namaPemesan", order.namaPemesan)
            put("wisataId", order.wisataId)
            put("wisataNama", order.wisataNama)
            put("wisataLokasi", order.wisataLokasi)
            put("gambarResId", order.gambarResId)
            put("gambarPath", order.gambarPath ?: "")
            put("tanggalKunjungan", order.tanggalKunjungan)
            put("jumlahTiket", order.jumlahTiket)
            put("totalBayar", order.totalBayar)
            put("metodeBayar", order.metodeBayar)
            put("status", order.status)
            put("rating", order.rating)
            put("ulasan", order.ulasan)
        }

        return db.insert(AppDatabase.TABLE_ORDERS, null, values)
    }

    fun getOrdersByUser(userEmail: String): List<Order> {
        val list = mutableListOf<Order>()
        val db = dbHelper.readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM ${AppDatabase.TABLE_ORDERS} WHERE userEmail = ?",
            arrayOf(userEmail)
        )

        if (cursor.moveToFirst()) {
            do {
                list.add(cursorToOrder(cursor))
            } while (cursor.moveToNext())
        }

        cursor.close()
        return list.reversed()
    }

    fun getAllOrders(): List<Order> {
        val list = mutableListOf<Order>()
        val db = dbHelper.readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM ${AppDatabase.TABLE_ORDERS}",
            null
        )

        if (cursor.moveToFirst()) {
            do {
                list.add(cursorToOrder(cursor))
            } while (cursor.moveToNext())
        }

        cursor.close()
        return list.reversed()
    }

    fun getOrderByBookingCode(bookingCode: String): Order? {
        val db = dbHelper.readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM ${AppDatabase.TABLE_ORDERS} WHERE bookingCode = ?",
            arrayOf(bookingCode)
        )

        val order = if (cursor.moveToFirst()) {
            cursorToOrder(cursor)
        } else {
            null
        }

        cursor.close()
        return order
    }

    private fun cursorToOrder(cursor: Cursor): Order {

        val namaIndex = cursor.getColumnIndex("namaPemesan")
        val namaPemesan = if (namaIndex != -1) {
            cursor.getString(namaIndex) ?: ""
        } else {
            ""
        }

        val gambarPathIndex = cursor.getColumnIndex("gambarPath")
        val gambarPath = if (gambarPathIndex != -1) {
            cursor.getString(gambarPathIndex)
        } else {
            null
        }

        return Order(
            bookingCode = cursor.getString(
                cursor.getColumnIndexOrThrow("bookingCode")
            ),
            userEmail = cursor.getString(
                cursor.getColumnIndexOrThrow("userEmail")
            ),
            namaPemesan = namaPemesan,
            wisataId = cursor.getInt(
                cursor.getColumnIndexOrThrow("wisataId")
            ),
            wisataNama = cursor.getString(
                cursor.getColumnIndexOrThrow("wisataNama")
            ),
            wisataLokasi = cursor.getString(
                cursor.getColumnIndexOrThrow("wisataLokasi")
            ),
            gambarResId = cursor.getInt(
                cursor.getColumnIndexOrThrow("gambarResId")
            ),
            tanggalKunjungan = cursor.getString(
                cursor.getColumnIndexOrThrow("tanggalKunjungan")
            ),
            jumlahTiket = cursor.getInt(
                cursor.getColumnIndexOrThrow("jumlahTiket")
            ),
            totalBayar = cursor.getLong(
                cursor.getColumnIndexOrThrow("totalBayar")
            ),
            metodeBayar = cursor.getString(
                cursor.getColumnIndexOrThrow("metodeBayar")
            ),
            status = cursor.getString(
                cursor.getColumnIndexOrThrow("status")
            ),
            rating = cursor.getFloat(
                cursor.getColumnIndexOrThrow("rating")
            ),
            ulasan = cursor.getString(
                cursor.getColumnIndexOrThrow("ulasan")
            ),
            gambarPath = gambarPath
        )
    }

    fun updateOrderStatus(
        bookingCode: String,
        newStatus: String
    ): Int {
        val db = dbHelper.writableDatabase

        val values = ContentValues().apply {
            put("status", newStatus)
        }

        return db.update(
            AppDatabase.TABLE_ORDERS,
            values,
            "bookingCode = ?",
            arrayOf(bookingCode)
        )
    }

    // Menyimpan rating dan memperbarui rating destinasi
    fun submitRating(
        bookingCode: String,
        rating: Float,
        ulasan: String
    ): Int {

        val db = dbHelper.writableDatabase

        // Memastikan rating berada pada rentang 1 sampai 5
        if (rating < 1f || rating > 5f) {
            return 0
        }

        db.beginTransaction()

        try {

            // Ambil ID wisata berdasarkan kode pesanan
            val cursor = db.rawQuery(
                """
                SELECT wisataId
                FROM ${AppDatabase.TABLE_ORDERS}
                WHERE bookingCode = ?
                """.trimIndent(),
                arrayOf(bookingCode)
            )

            if (!cursor.moveToFirst()) {
                cursor.close()
                return 0
            }

            val wisataId = cursor.getInt(0)
            cursor.close()

            // Simpan rating dan ulasan ke pesanan
            val orderValues = ContentValues().apply {
                put("rating", rating)
                put("ulasan", ulasan)
                put("status", "Selesai")
            }

            val hasilUpdate = db.update(
                AppDatabase.TABLE_ORDERS,
                orderValues,
                "bookingCode = ?",
                arrayOf(bookingCode)
            )

            if (hasilUpdate <= 0) {
                return 0
            }

            // Hitung rata-rata rating seluruh pesanan
            // untuk destinasi yang sama
            val ratingCursor = db.rawQuery(
                """
                SELECT AVG(rating), COUNT(*)
                FROM ${AppDatabase.TABLE_ORDERS}
                WHERE wisataId = ?
                AND rating > 0
                """.trimIndent(),
                arrayOf(wisataId.toString())
            )

            var rataRata = 0.0
            var jumlahUlasan = 0

            if (ratingCursor.moveToFirst()) {
                rataRata = ratingCursor.getDouble(0)
                jumlahUlasan = ratingCursor.getInt(1)
            }

            ratingCursor.close()

            // Perbarui rating dan jumlah ulasan destinasi
            val wisataValues = ContentValues().apply {
                put(
                    "rating",
                    String.format(Locale.US, "%.1f", rataRata)
                )
                put("jumlahUlasan", jumlahUlasan.toString())
            }

            val hasilUpdateWisata = db.update(
                AppDatabase.TABLE_WISATA,
                wisataValues,
                "id = ?",
                arrayOf(wisataId.toString())
            )

            // Jika destinasi tidak ditemukan,
            // batalkan seluruh perubahan
            if (hasilUpdateWisata <= 0) {
                return 0
            }

            db.setTransactionSuccessful()

            return hasilUpdate

        } finally {
            db.endTransaction()
        }
    }
}
