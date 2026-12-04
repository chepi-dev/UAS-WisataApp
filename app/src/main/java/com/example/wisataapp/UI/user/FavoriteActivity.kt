
package com.example.wisataapp.UI.user

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.wisataapp.Adapter.FavoriteAdapter
import com.example.wisataapp.Data.DataDummy
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.databinding.ActivityFavoriteBinding
import com.example.wisataapp.R

class FavoriteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFavoriteBinding
    private lateinit var adapter: FavoriteAdapter

    private val daftarSemuaWisata = DataDummy.getListWisata()

    private val namaPreferences = "wisata_preferences"
    private val kunciFavorit = "favorite_ids"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFavoriteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupNavigasi()
    }

    override fun onResume() {
        super.onResume()

        if (::adapter.isInitialized) {
            muatFavorit()
        }
    }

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

        binding.rvFavorite.layoutManager = GridLayoutManager(this, 2)
        binding.rvFavorite.adapter = adapter
    }

    private fun muatFavorit() {

        val preferences = getSharedPreferences(
            namaPreferences,
            MODE_PRIVATE
        )

        val idFavorit = preferences.getStringSet(
            kunciFavorit,
            emptySet()
        ) ?: emptySet()

        val daftarFavorit = daftarSemuaWisata.filter { wisata ->
            idFavorit.contains(wisata.id.toString())
        }

        adapter.updateData(daftarFavorit)

        binding.tvFavoriteCount.text =
            "${daftarFavorit.size} destinasi tersimpan"

        if (daftarFavorit.isEmpty()) {
            binding.layoutFavoriteEmpty.visibility =
                android.view.View.VISIBLE

            binding.rvFavorite.visibility =
                android.view.View.GONE
        } else {
            binding.layoutFavoriteEmpty.visibility =
                android.view.View.GONE

            binding.rvFavorite.visibility =
                android.view.View.VISIBLE
        }
    }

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

    private fun bukaDetail(wisata: Wisata) {

        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("EXTRA_WISATA", wisata)
        startActivity(intent)
    }

    private fun setupNavigasi() {

        binding.navHome.setOnClickListener {
            finish()
        }

        binding.navFavorite.setOnClickListener {
            muatFavorit()
        }

        binding.navOrders.setOnClickListener {
            Toast.makeText(
                this,
                "Halaman Pesanan akan dibuat selanjutnya",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.navProfile.setOnClickListener {
            Toast.makeText(
                this,
                "Halaman Profil akan dibuat selanjutnya",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}