
package com.example.wisataapp.UI.user

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.LinearLayout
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
            if (selectedTab == "All") {
                R.drawable.bg_tab_selected
            } else {
                R.drawable.bg_tab_unselected
            }
        )

        tabActive.setBackgroundResource(
            if (selectedTab == "Aktif") {
                R.drawable.bg_tab_selected
            } else {
                R.drawable.bg_tab_unselected
            }
        )

        tabDone.setBackgroundResource(
            if (selectedTab == "Selesai") {
                R.drawable.bg_tab_selected
            } else {
                R.drawable.bg_tab_unselected
            }
        )

        tabAll.setTextColor(getColor(
            if (selectedTab == "All") R.color.white
            else R.color.text_secondary
        ))

        tabActive.setTextColor(getColor(
            if (selectedTab == "Aktif") R.color.white
            else R.color.text_secondary
        ))

        tabDone.setTextColor(getColor(
            if (selectedTab == "Selesai") R.color.white
            else R.color.text_secondary
        ))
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

        val formatRupiah = NumberFormat.getCurrencyInstance(
            Locale("id", "ID")
        )

        val detail = """
            Nama Wisata: ${order.wisataNama}

            Lokasi: ${order.wisataLokasi}

            Kode Booking: ${order.bookingCode}

            Tanggal Kunjungan: ${order.tanggalKunjungan}

            Jumlah Tiket: ${order.jumlahTiket}

            Metode Pembayaran: ${order.metodeBayar}

            Total Pembayaran: ${formatRupiah.format(order.totalBayar)}

            Status: ${order.status}
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("Detail Pesanan")
            .setMessage(detail)
            .setPositiveButton("Tutup", null)
            .show()
    }
}
