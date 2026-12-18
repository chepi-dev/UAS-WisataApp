
package com.example.wisataapp.Adapter

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.wisataapp.Model.Order
import com.example.wisataapp.R
import java.io.File
import java.text.NumberFormat
import java.util.Locale

class OrderAdapter(
    private val orderList: List<Order>,
    private val onDetailClick: (Order) -> Unit
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    class OrderViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val ivWisata: ImageView =
            view.findViewById(R.id.ivOrderWisata)

        val tvNama: TextView =
            view.findViewById(R.id.tvOrderNama)

        val tvLokasi: TextView =
            view.findViewById(R.id.tvOrderLokasi)

        val tvKode: TextView =
            view.findViewById(R.id.tvOrderKode)

        val tvTanggal: TextView =
            view.findViewById(R.id.tvOrderTanggal)

        val tvJumlah: TextView =
            view.findViewById(R.id.tvOrderJumlah)

        val tvTotal: TextView =
            view.findViewById(R.id.tvOrderTotal)

        val tvStatus: TextView =
            view.findViewById(R.id.tvOrderStatus)

        val btnDetail: Button =
            view.findViewById(R.id.btnOrderDetail)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OrderViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)

        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: OrderViewHolder,
        position: Int
    ) {

        val order = orderList[position]

        // Gambar cadangan
        holder.ivWisata.setImageResource(R.drawable.kawah_ijen)

        // Tampilkan foto galeri jika tersedia
        val path = order.gambarPath

        if (!path.isNullOrEmpty() && File(path).exists()) {

            try {
                holder.ivWisata.setImageURI(Uri.fromFile(File(path)))
            } catch (e: Exception) {
                holder.ivWisata.setImageResource(R.drawable.kawah_ijen)
            }

        } else if (order.gambarResId != 0) {

            try {
                holder.ivWisata.setImageResource(order.gambarResId)
            } catch (e: Exception) {
                holder.ivWisata.setImageResource(R.drawable.kawah_ijen)
            }
        }

        holder.tvNama.text = order.wisataNama
        holder.tvLokasi.text = order.wisataLokasi

        holder.tvKode.text = if (order.namaPemesan.isNotEmpty()) {
            "Kode: ${order.bookingCode} (${order.namaPemesan})"
        } else {
            "Kode: ${order.bookingCode}"
        }

        holder.tvTanggal.text = "Tanggal: ${order.tanggalKunjungan}"
        holder.tvJumlah.text = "${order.jumlahTiket} tiket"

        val formatRupiah = NumberFormat.getCurrencyInstance(
            Locale.forLanguageTag("id-ID")
        )

        holder.tvTotal.text = formatRupiah.format(order.totalBayar)

        if (order.status.equals("Selesai", ignoreCase = true)) {

            val teksRating = if (order.rating > 0f) {
                "Selesai ★ ${order.rating}"
            } else {
                "Selesai"
            }

            holder.tvStatus.text = teksRating
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_done)
            holder.btnDetail.text = "Lihat Detail"

        } else {

            holder.tvStatus.text = order.status
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_active)
            holder.btnDetail.text = "Detail / Rating"
        }

        holder.btnDetail.setOnClickListener {
            onDetailClick(order)
        }
    }

    override fun getItemCount(): Int = orderList.size
}
