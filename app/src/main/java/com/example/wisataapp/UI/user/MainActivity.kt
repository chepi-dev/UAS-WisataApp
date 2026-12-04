
package com.example.wisataapp.UI

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.wisataapp.Adapter.WisataAdapter
import com.example.wisataapp.Adapter.WisataHorizontalAdapter
import com.example.wisataapp.Data.DataDummy
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.R
import com.example.wisataapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private lateinit var adapter: WisataAdapter
    private lateinit var recommendationAdapter: WisataHorizontalAdapter

    // Mengambil seluruh data destinasi dari DataDummy
    private val allWisata: List<Wisata> = DataDummy.getListWisata()

    private var selectedCategory = "All"
    private var currentQuery = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { view, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        setupPopularDestinations()
        setupRecommendations()
        setupSearchAndFilter()
        setupBottomNavigation()
        setupNotification()

        // Pertama kali halaman dibuka, tampilkan semua destinasi
        binding.chipGroupCategory.check(R.id.chip_all)
        filterData()
    }

    // Membuka halaman detail
    private fun openDetail(wisata: Wisata) {

        val intent = Intent(this, DetailActivity::class.java)

        intent.putExtra("EXTRA_WISATA", wisata)

        startActivity(intent)
    }

    // Mengatur daftar destinasi populer
    private fun setupPopularDestinations() {

        binding.rvWisata.layoutManager =
            LinearLayoutManager(this)

        adapter = WisataAdapter(allWisata) { wisata ->
            openDetail(wisata)
        }

        binding.rvWisata.adapter = adapter
    }

    // Mengatur daftar rekomendasi
    private fun setupRecommendations() {

        binding.rvRecommendation.layoutManager =
            LinearLayoutManager(
                this,
                LinearLayoutManager.HORIZONTAL,
                false
            )

        recommendationAdapter = WisataHorizontalAdapter(allWisata) { wisata ->
            openDetail(wisata)
        }

        binding.rvRecommendation.adapter = recommendationAdapter
    }

    // Mengatur pencarian dan kategori
    private fun setupSearchAndFilter() {

        binding.chipGroupCategory.setOnCheckedStateChangeListener { _, checkedIds ->

            selectedCategory = when (checkedIds.firstOrNull()) {

                R.id.chip_all -> "All"
                R.id.chip_nature -> "Nature"
                R.id.chip_culture -> "Culture"
                R.id.chip_adventure -> "Adventure"

                else -> "All"
            }

            filterData()
        }

        binding.searchView.setOnQueryTextListener(
            object : SearchView.OnQueryTextListener {

                override fun onQueryTextSubmit(query: String?): Boolean {
                    return false
                }

                override fun onQueryTextChange(newText: String?): Boolean {

                    currentQuery = newText.orEmpty()
                        .trim()
                        .lowercase()

                    filterData()

                    return true
                }
            }
        )
    }

    // Filter berdasarkan kategori dan pencarian
    private fun filterData() {

        val filtered = allWisata.filter { wisata ->

            // Memeriksa kategori
            val matchCategory =
                selectedCategory == "All" ||
                        wisata.kategori.equals(
                            selectedCategory,
                            ignoreCase = true
                        )

            // Memeriksa nama dan lokasi
            val matchQuery =
                currentQuery.isEmpty() ||
                        wisata.nama.lowercase().contains(currentQuery) ||
                        wisata.lokasi.lowercase().contains(currentQuery)

            matchCategory && matchQuery
        }

        // Perbarui daftar destinasi populer
        adapter = WisataAdapter(filtered) { wisata ->
            openDetail(wisata)
        }

        binding.rvWisata.adapter = adapter

        // Perbarui daftar rekomendasi
        recommendationAdapter = WisataHorizontalAdapter(filtered) { wisata ->
            openDetail(wisata)
        }

        binding.rvRecommendation.adapter = recommendationAdapter
    }

    // Navigasi bawah
    private fun setupBottomNavigation() {

        binding.navFavorite.setOnClickListener {

            val intent = Intent(this, FavoriteActivity::class.java)
            startActivity(intent)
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

    // Tombol notifikasi
    private fun setupNotification() {

        binding.btnNotification.setOnClickListener {

            Toast.makeText(
                this,
                "Belum ada notifikasi",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
