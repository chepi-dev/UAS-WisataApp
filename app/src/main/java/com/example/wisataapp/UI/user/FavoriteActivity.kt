
package com.example.wisataapp.UI.user

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.wisataapp.Adapter.FavoriteAdapter
import com.example.wisataapp.Data.local.WisataDao
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.databinding.ActivityFavoriteBinding

class FavoriteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFavoriteBinding
    private lateinit var adapter: FavoriteAdapter
    private lateinit var dao: WisataDao

    private val namaPreferences = "wisata_preferences"
    private val kunciFavorit = "favorite_ids"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFavoriteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dao = WisataDao(this)

        // Tombol kembali
        binding.btnKembaliFavorit.setOnClickListener {
            finish()
        }

        setupRecyclerView()
        muatFavorit()
    }

    override fun onResume() {
        super.onResume()

        if (::adapter.isInitialized && ::dao.isInitialized) {
            muatFavorit()
        }
    }

    // Menyiapkan daftar favorit
    private fun setupRecyclerView() {

        adapter = FavoriteAdapter(
            emptyList(),

            onItemClick = { wisata ->
                bukaDetail(wisata)
            },

            onFavoriteClick = { wisata ->
                hapusFavorit(wisata)
            }
        )

        binding.rvFavorite.layoutManager =
            GridLayoutManager(this, 2)

        binding.rvFavorite.adapter = adapter
    }

    // Memuat data favorit dari SQLite dan SharedPreferences
    private fun muatFavorit() {

        val preferences = getSharedPreferences(
            namaPreferences,
            MODE_PRIVATE
        )

        val idFavorit = preferences.getStringSet(
            kunciFavorit,
            emptySet()
        ) ?: emptySet()

        // Mengambil data wisata terbaru dari SQLite
        val daftarSemuaWisata = dao.getAllWisata()

        val daftarFavorit = daftarSemuaWisata.filter { wisata ->
            idFavorit.contains(wisata.id.toString())
        }

        adapter.updateData(daftarFavorit)

        // Memperbarui jumlah destinasi favorit
        binding.tvFavoriteCount.text =
            "${daftarFavorit.size} destinasi tersimpan"

        // Mengatur tampilan ketika favorit kosong
        if (daftarFavorit.isEmpty()) {

            binding.layoutFavoriteEmpty.visibility = View.VISIBLE
            binding.rvFavorite.visibility = View.GONE

        } else {

            binding.layoutFavoriteEmpty.visibility = View.GONE
            binding.rvFavorite.visibility = View.VISIBLE
        }
    }

    // Menghapus destinasi dari favorit
    private fun hapusFavorit(wisata: Wisata) {

        val preferences = getSharedPreferences(
            namaPreferences,
            MODE_PRIVATE
        )

        val idFavorit = preferences.getStringSet(
            kunciFavorit,
            emptySet()
        )?.toMutableSet() ?: mutableSetOf()

        idFavorit.remove(wisata.id.toString())

        preferences.edit()
            .putStringSet(kunciFavorit, idFavorit)
            .apply()

        muatFavorit()

        Toast.makeText(
            this,
            "${wisata.nama} dihapus dari favorit",
            Toast.LENGTH_SHORT
        ).show()
    }

    // Membuka halaman detail wisata
    private fun bukaDetail(wisata: Wisata) {

        val intent = Intent(
            this,
            DetailActivity::class.java
        )

        intent.putExtra("EXTRA_WISATA", wisata)
        startActivity(intent)
    }
}
