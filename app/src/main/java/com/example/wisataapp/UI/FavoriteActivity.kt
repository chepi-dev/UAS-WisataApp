
package com.example.wisataapp.UI

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.wisataapp.Adapter.WisataAdapter
import com.example.wisataapp.Data.DataDummy
import com.example.wisataapp.databinding.ActivityFavoriteBinding

class FavoriteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFavoriteBinding
    private lateinit var adapter: WisataAdapter

    private val preferences by lazy {
        getSharedPreferences("wisata_preferences", MODE_PRIVATE)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFavoriteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
    }

    override fun onResume() {
        super.onResume()
        tampilkanFavorit()
    }

    private fun setupRecyclerView() {
        adapter = WisataAdapter(emptyList()) { wisata ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("EXTRA_WISATA", wisata)
            startActivity(intent)
        }

        binding.rvFavorite.layoutManager = LinearLayoutManager(this)
        binding.rvFavorite.adapter = adapter
    }

    private fun tampilkanFavorit() {
        val favoriteIds = preferences
            .getStringSet("favorite_ids", emptySet())
            ?: emptySet()

        val daftarFavorit = DataDummy.getListWisata().filter { wisata ->
            favoriteIds.contains(wisata.id.toString())
        }

        adapter.updateData(daftarFavorit)

        if (daftarFavorit.isEmpty()) {
            binding.tvEmptyFavorite.visibility = View.VISIBLE
            binding.rvFavorite.visibility = View.GONE
        } else {
            binding.tvEmptyFavorite.visibility = View.GONE
            binding.rvFavorite.visibility = View.VISIBLE
        }
    }
}
