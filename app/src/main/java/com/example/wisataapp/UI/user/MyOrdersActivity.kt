
package com.example.wisataapp.UI.user

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.wisataapp.Adapter.OrderAdapter
import com.example.wisataapp.Data.SessionManager
import com.example.wisataapp.Data.local.OrderDao
import com.example.wisataapp.Model.Order
import com.example.wisataapp.R
import java.text.NumberFormat
import java.util.Locale

class MyOrdersActivity : AppCompatActivity() {

    private lateinit var orderDao: OrderDao
    private lateinit var sessionManager: SessionManager
    private lateinit var adapter: OrderAdapter

    private lateinit var rvOrders: RecyclerView
    private lateinit var layoutEmpty: LinearLayout
    private lateinit var tvOrderCount: TextView

    private lateinit var tabAll: TextView
    private lateinit var tabActive: TextView
    private lateinit var tabDone: TextView

    private var allOrders: List<Order> = emptyList()
    private var selectedTab = "All"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_orders)

        orderDao = OrderDao(this)
        sessionManager = SessionManager(this)

        rvOrders = findViewById(R.id.rvMyOrders)
        layoutEmpty = findViewById(R.id.layoutEmptyOrders)
        tvOrderCount = findViewById(R.id.tvOrderCount)

        tabAll = findViewById(R.id.tabAll)
        tabActive = findViewById(R.id.tabActive)
        tabDone = findViewById(R.id.tabDone)

        findViewById<ImageButton>(R.id.btnBackOrders).setOnClickListener {
            finish()
        }

        rvOrders.layoutManager = LinearLayoutManager(this)

        setupTabs()
        updateTabStyle()
        loadOrders()
    }

    override fun onResume() {
        super.onResume()
        loadOrders()
    }

    private fun loadOrders() {
        val email = sessionManager.getUserEmail()
        allOrders = orderDao.getOrdersByUser(email)
        showOrders()
    }

    private fun setupTabs() {
        tabAll.setOnClickListener {
            selectedTab = "All"
            updateTabStyle()
            showOrders()
        }

        tabActive.setOnClickListener {
            selectedTab = "Aktif"
            updateTabStyle()
            showOrders()
        }

        tabDone.setOnClickListener {
            selectedTab = "Selesai"
            updateTabStyle()
            showOrders()
        }
    }

    private fun updateTabStyle() {
        tabAll.setBackgroundResource(
            if (selectedTab == "All") R.drawable.bg_tab_selected
            else R.drawable.bg_tab_unselected
        )

        tabActive.setBackgroundResource(
            if (selectedTab == "Aktif") R.drawable.bg_tab_selected
            else R.drawable.bg_tab_unselected
        )

        tabDone.setBackgroundResource(
            if (selectedTab == "Selesai") R.drawable.bg_tab_selected
            else R.drawable.bg_tab_unselected
        )

        tabAll.setTextColor(
            getColor(if (selectedTab == "All") R.color.white else R.color.text_secondary)
        )

        tabActive.setTextColor(
            getColor(if (selectedTab == "Aktif") R.color.white else R.color.text_secondary)
        )

        tabDone.setTextColor(
            getColor(if (selectedTab == "Selesai") R.color.white else R.color.text_secondary)
        )
    }

    private fun showOrders() {
        val filteredOrders = when (selectedTab) {
            "Aktif" -> allOrders.filter {
                it.status.equals("Aktif", ignoreCase = true)
            }

            "Selesai" -> allOrders.filter {
                it.status.equals("Selesai", ignoreCase = true)
            }

            else -> allOrders
        }

        tvOrderCount.text = "Daftar Pesanan (${filteredOrders.size})"

        if (filteredOrders.isEmpty()) {
            rvOrders.visibility = View.GONE
            layoutEmpty.visibility = View.VISIBLE
        } else {
            rvOrders.visibility = View.VISIBLE
            layoutEmpty.visibility = View.GONE
        }

        adapter = OrderAdapter(filteredOrders) { order ->
            showOrderDetail(order)
        }

        rvOrders.adapter = adapter
    }

    private fun showOrderDetail(order: Order) {
        val dialogView = layoutInflater.inflate(
            R.layout.dialog_order_detail,
            null
        )

        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .create()

        dialog.window?.setBackgroundDrawableResource(
            android.R.color.transparent
        )

        val tvStatus = dialogView.findViewById<TextView>(R.id.tvDialogStatus)
        val tvNamaWisata = dialogView.findViewById<TextView>(R.id.tvDialogNamaWisata)
        val tvLokasi = dialogView.findViewById<TextView>(R.id.tvDialogLokasi)
        val tvKode = dialogView.findViewById<TextView>(R.id.tvDialogKode)
        val tvPemesan = dialogView.findViewById<TextView>(R.id.tvDialogPemesan)
        val tvTanggal = dialogView.findViewById<TextView>(R.id.tvDialogTanggal)
        val tvJumlah = dialogView.findViewById<TextView>(R.id.tvDialogJumlah)
        val tvMetode = dialogView.findViewById<TextView>(R.id.tvDialogMetode)
        val tvTotal = dialogView.findViewById<TextView>(R.id.tvDialogTotal)

        val layoutRating = dialogView.findViewById<LinearLayout>(
            R.id.layoutDialogRating
        )

        val tvRatingNilai = dialogView.findViewById<TextView>(
            R.id.tvDialogRatingNilai
        )

        val tvUlasan = dialogView.findViewById<TextView>(
            R.id.tvDialogUlasan
        )

        val btnLihatTiket = dialogView.findViewById<Button>(
            R.id.btnDialogLihatTiket
        )

        val btnTutup = dialogView.findViewById<Button>(
            R.id.btnDialogTutup
        )

        val btnBeriRating = dialogView.findViewById<Button>(
            R.id.btnDialogBeriRating
        )

        val formatRupiah = NumberFormat.getCurrencyInstance(
            Locale.forLanguageTag("id-ID")
        )

        tvNamaWisata.text = order.wisataNama
        tvLokasi.text = order.wisataLokasi
        tvKode.text = order.bookingCode
        tvPemesan.text = order.namaPemesan.ifEmpty { "-" }
        tvTanggal.text = order.tanggalKunjungan
        tvJumlah.text = "${order.jumlahTiket} Tiket"
        tvMetode.text = order.metodeBayar
        tvTotal.text = formatRupiah.format(order.totalBayar)

        if (order.status.equals("Selesai", ignoreCase = true)) {
            tvStatus.text = if (order.rating > 0f) {
                "Selesai ★ ${order.rating}"
            } else {
                "Selesai"
            }

            tvStatus.setBackgroundResource(R.drawable.bg_status_done)
        } else {
            tvStatus.text = order.status
            tvStatus.setBackgroundResource(R.drawable.bg_status_active)
        }

        if (order.rating > 0f) {
            layoutRating.visibility = View.VISIBLE

            tvRatingNilai.text = "Rating Anda: ★ ${order.rating} / 5.0"
            tvUlasan.text = "\"${order.ulasan}\""

            btnBeriRating.visibility = View.GONE
        } else {
            layoutRating.visibility = View.GONE
            btnBeriRating.visibility = View.VISIBLE
        }

        btnLihatTiket.setOnClickListener {
            dialog.dismiss()

            val intent = Intent(
                this,
                ETicketActivity::class.java
            ).apply {
                putExtra("EXTRA_KODE_BOOKING", order.bookingCode)
                putExtra("EXTRA_FROM_HISTORY", true)
            }

            startActivity(intent)
        }

        btnBeriRating.setOnClickListener {
            dialog.dismiss()
            showRatingDialog(order)
        }

        btnTutup.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun showRatingDialog(order: Order) {
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 32, 48, 16)
            gravity = Gravity.CENTER_HORIZONTAL
        }

        val ratingBar = RatingBar(this).apply {
            numStars = 5
            stepSize = 1.0f
            rating = 5.0f

            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        val etUlasan = EditText(this).apply {
            hint = "Tulis pengalaman wisatamu (opsional)..."
            minLines = 2

            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = 24
            }
        }

        container.addView(ratingBar)
        container.addView(etUlasan)

        AlertDialog.Builder(this)
            .setTitle("Beri Rating - ${order.wisataNama}")
            .setView(container)
            .setPositiveButton("Kirim Rating") { _, _ ->

                val nilaiRating = ratingBar.rating

                val teksUlasan = etUlasan.text.toString()
                    .trim()
                    .ifEmpty {
                        "Pengalaman wisata menyenangkan!"
                    }

                val hasil = orderDao.submitRating(
                    order.bookingCode,
                    nilaiRating,
                    teksUlasan
                )

                if (hasil > 0) {
                    Toast.makeText(
                        this,
                        "Terima kasih atas rating ★ $nilaiRating!",
                        Toast.LENGTH_SHORT
                    ).show()

                    loadOrders()
                } else {
                    Toast.makeText(
                        this,
                        "Rating gagal disimpan. Silakan coba lagi.",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}
