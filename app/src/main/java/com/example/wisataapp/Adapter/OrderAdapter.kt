
package com.example.wisataapp.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.wisataapp.Model.Order
import com.example.wisataapp.R
import java.text.NumberFormat
import java.util.Locale

class OrderAdapter(
    private val orderList: List<Order>,
    private val onDetailClick: (Order) -> Unit
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    class OrderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivWisata: ImageView = view.findViewById(R.id.ivOrderWisata)
        val tvNama: TextView = view.findViewById(R.id.tvOrderNama)
        val tvLokasi: TextView = view.findViewById(R.id.tvOrderLokasi)
        val tvKode: TextView = view.findViewById(R.id.tvOrderKode)
        val tvTanggal: TextView = view.findViewById(R.id.tvOrderTanggal)
        val tvJumlah: TextView = view.findViewById(R.id.tvOrderJumlah)
        val tvTotal: TextView = view.findViewById(R.id.tvOrderTotal)
        val tvStatus: TextView = view.findViewById(R.id.tvOrderStatus)
        val btnDetail: Button = view.findViewById(R.id.btnOrderDetail)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)

        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = orderList[position]

        holder.ivWisata.setImageResource(order.gambarResId)
        holder.tvNama.text = order.wisataNama
        holder.tvLokasi.text = order.wisataLokasi
        holder.tvKode.text = "Kode: ${order.bookingCode}"
        holder.tvTanggal.text = "Tanggal: ${order.tanggalKunjungan}"
        holder.tvJumlah.text = "${order.jumlahTiket} tiket"

        val formatRupiah = NumberFormat.getCurrencyInstance(
            Locale("id", "ID")
        )
        holder.tvTotal.text = formatRupiah.format(order.totalBayar)

        holder.tvStatus.text = order.status

        if (order.status.equals("Selesai", ignoreCase = true)) {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_done)
        } else {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_active)
        }

        holder.btnDetail.setOnClickListener {
            onDetailClick(order)
        }
    }

    override fun getItemCount(): Int {
        return orderList.size
    }
}
