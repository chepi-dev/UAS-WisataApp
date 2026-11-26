package com.example.wisataapp.UI

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.wisataapp.Adapter.WisataAdapter
import com.example.wisataapp.Data.DataDummy
import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.R
import com.example.wisataapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: WisataAdapter
    private val allWisata: List<Wisata> = DataDummy.getListWisata()

    private var selectedCategory = "All"
    private var currentQuery = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        setupSearchAndFilter()

        binding.btnBookmarkPage.setOnClickListener {
            startActivity(Intent(this, FavoriteActivity::class.java))
        }
    }

    private fun setupRecyclerView() {
        adapter = WisataAdapter(allWisata) { wisata ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("EXTRA_WISATA", wisata)
            startActivity(intent)
        }
        binding.rvWisata.layoutManager = LinearLayoutManager(this)
        binding.rvWisata.adapter = adapter
    }

    private fun setupSearchAndFilter() {
        binding.chipGroupCategory.setOnCheckedStateChangeListener { _, checkedIds ->
            selectedCategory = when (checkedIds.firstOrNull()) {
                R.id.chip_nature -> "Nature"
                R.id.chip_culture -> "Culture"
                R.id.chip_culinary -> "Culinary"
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
        adapter.updateData(filtered)
    }
}