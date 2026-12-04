package com.example.wisataapp.UI.user

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.wisataapp.Adapter.WisataAdapter
import com.example.wisataapp.Adapter.WisataHorizontalAdapter
import com.example.wisataapp.Data.SessionManager
import com.example.wisataapp.Data.local.WisataDao
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.R
import com.example.wisataapp.UI.auth.LoginActivity
import com.example.wisataapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var wisataDao: WisataDao
    private lateinit var sessionManager: SessionManager

    private lateinit var adapter: WisataAdapter
    private lateinit var recommendationAdapter: WisataHorizontalAdapter

    private var allWisata: List<Wisata> = emptyList()
    private var selectedCategory = "All"
    private var currentQuery = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        wisataDao = WisataDao(this)
        sessionManager = SessionManager(this)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Ambil data dinamis pertama kali dari SQLite
        allWisata = wisataDao.getAllWisata()

        setupPopularDestinations()
        setupRecommendations()
        setupSearchAndFilter()
        setupBottomNavigation()
        setupNotification()

        binding.chipGroupCategory.check(R.id.chip_all)
        filterData()
    }

    override fun onResume() {
        super.onResume()
        // Muat ulang data dari SQLite jika ada perubahan dari Admin
        allWisata = wisataDao.getAllWisata()
        filterData()
    }

    private fun openDetail(wisata: Wisata) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("EXTRA_WISATA", wisata)
        startActivity(intent)
    }

    private fun setupPopularDestinations() {
        binding.rvWisata.layoutManager = LinearLayoutManager(this)
        adapter = WisataAdapter(allWisata) { wisata -> openDetail(wisata) }
        binding.rvWisata.adapter = adapter
    }

    private fun setupRecommendations() {
        binding.rvRecommendation.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        recommendationAdapter = WisataHorizontalAdapter(allWisata) { wisata -> openDetail(wisata) }
        binding.rvRecommendation.adapter = recommendationAdapter
    }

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

        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false

            override fun onQueryTextChange(newText: String?): Boolean {
                currentQuery = newText.orEmpty().trim().lowercase()
                filterData()
                return true
            }
        })
    }

    private fun filterData() {
        val filtered = allWisata.filter { wisata ->
            val matchCategory = selectedCategory == "All" ||
                    wisata.kategori.equals(selectedCategory, ignoreCase = true)
            val matchQuery = currentQuery.isEmpty() ||
                    wisata.nama.lowercase().contains(currentQuery) ||
                    wisata.lokasi.lowercase().contains(currentQuery)
            matchCategory && matchQuery
        }

        adapter = WisataAdapter(filtered) { wisata -> openDetail(wisata) }
        binding.rvWisata.adapter = adapter

        recommendationAdapter = WisataHorizontalAdapter(filtered) { wisata -> openDetail(wisata) }
        binding.rvRecommendation.adapter = recommendationAdapter
    }

    private fun setupBottomNavigation() {
        binding.navFavorite.setOnClickListener {
            startActivity(Intent(this, FavoriteActivity::class.java))
        }

        binding.navOrders.setOnClickListener {
            Toast.makeText(this, "Halaman Pesanan segera aktif", Toast.LENGTH_SHORT).show()
        }

        binding.navProfile.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Profil Pengguna")
                .setMessage("Nama: ${sessionManager.getUserName()}\nEmail: ${sessionManager.getUserEmail()}")
                .setPositiveButton("Keluar (Logout)") { _, _ ->
                    sessionManager.logout()
                    val intent = Intent(this, LoginActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    }
                    startActivity(intent)
                }
                .setNegativeButton("Tutup", null)
                .show()
        }
    }

    private fun setupNotification() {
        binding.btnNotification.setOnClickListener {
            Toast.makeText(this, "Belum ada notifikasi", Toast.LENGTH_SHORT).show()
        }
    }
}