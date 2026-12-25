
package com.example.wisataapp.UI.user

import android.app.Activity
import android.content.Intent
import android.location.Geocoder
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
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
import com.example.wisataapp.UI.admin.MapPickerActivity
import com.example.wisataapp.databinding.ActivityMainBinding
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var wisataDao: WisataDao
    private lateinit var sessionManager: SessionManager

    private lateinit var adapter: WisataAdapter
    private lateinit var recommendationAdapter: WisataHorizontalAdapter

    private var allWisata: List<Wisata> = emptyList()
    private var selectedCategory = "All"
    private var currentQuery = ""
    private var selectedLocationLabel = "Semua Lokasi"
    private var selectedLocationKeyword = ""
    private var selectedCoordinates = "-"

    private val mapPickerLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK && result.data != null) {
            val data = result.data!!

            val lat = data.getDoubleExtra(
                MapPickerActivity.EXTRA_LATITUDE, 0.0
            )
            val lon = data.getDoubleExtra(
                MapPickerActivity.EXTRA_LONGITUDE, 0.0
            )
            val alamat = data.getStringExtra(
                MapPickerActivity.EXTRA_ALAMAT
            ).orEmpty()

            selectedCoordinates = String.format(
                Locale.US, "%.4f, %.4f", lat, lon
            )

            resolveLocationKeyword(lat, lon, alamat)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        wisataDao = WisataDao(this)
        sessionManager = SessionManager(this)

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

        allWisata = wisataDao.getAllWisata()

        setupPopularDestinations()
        setupRecommendations()
        setupSearchAndFilter()
        setupBottomNavigation()
        setupLocationPicker()

        binding.chipGroupCategory.check(R.id.chip_all)

        filterData()
    }

    override fun onResume() {
        super.onResume()

        if (::wisataDao.isInitialized && ::adapter.isInitialized) {
            allWisata = wisataDao.getAllWisata()
            filterData()
        }
    }

    private fun openMapPicker() {
        val intent = Intent(this, MapPickerActivity::class.java)

        if (selectedCoordinates != "-") {
            intent.putExtra(
                MapPickerActivity.EXTRA_KOORDINAT_AWAL,
                selectedCoordinates
            )
            intent.putExtra(
                MapPickerActivity.EXTRA_LOKASI_AWAL,
                selectedLocationLabel
            )
        }

        mapPickerLauncher.launch(intent)
    }

    private fun resolveLocationKeyword(
        lat: Double,
        lon: Double,
        alamat: String
    ) {
        try {
            val geocoder = Geocoder(
                this,
                Locale.forLanguageTag("id-ID")
            )

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                geocoder.getFromLocation(lat, lon, 1) { addresses ->

                    val address = addresses.firstOrNull()
                    val province = address?.adminArea.orEmpty()
                    val city = address?.subAdminArea
                        ?: address?.locality.orEmpty()

                    runOnUiThread {
                        applyPickedLocation(province, city, alamat)
                    }
                }
            } else {
                @Suppress("DEPRECATION")
                val address = geocoder.getFromLocation(lat, lon, 1)
                    ?.firstOrNull()

                val province = address?.adminArea.orEmpty()
                val city = address?.subAdminArea
                    ?: address?.locality.orEmpty()

                applyPickedLocation(province, city, alamat)
            }

        } catch (e: Exception) {
            applyPickedLocation("", "", alamat)
        }
    }

    private fun applyPickedLocation(
        province: String,
        city: String,
        rawAlamat: String
    ) {
        val cleanedProvince = province
            .replace("Provinsi ", "", ignoreCase = true)
            .trim()

        val cleanedCity = city
            .replace("Kota ", "", ignoreCase = true)
            .replace("Kabupaten ", "", ignoreCase = true)
            .trim()

        val keyword = when {
            cleanedProvince.isNotEmpty() -> cleanedProvince
            cleanedCity.isNotEmpty() -> cleanedCity
            rawAlamat.isNotEmpty() &&
                    !rawAlamat.equals("Lokasi pilihan manual", true) -> rawAlamat
            else -> ""
        }

        selectedLocationKeyword = keyword.lowercase()

        selectedLocationLabel = when {
            cleanedCity.isNotEmpty() && cleanedProvince.isNotEmpty() ->
                "$cleanedCity, $cleanedProvince"

            keyword.isNotEmpty() -> keyword
            else -> "Lokasi Pilihan"
        }

        filterData()

        Toast.makeText(
            this,
            "Menampilkan rekomendasi untuk: $selectedLocationLabel",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun openDetail(wisata: Wisata) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("EXTRA_WISATA", wisata)
        startActivity(intent)
    }

    private fun setupPopularDestinations() {
        binding.rvWisata.layoutManager = LinearLayoutManager(this)

        adapter = WisataAdapter(allWisata) { wisata ->
            openDetail(wisata)
        }

        binding.rvWisata.adapter = adapter
    }

    private fun setupRecommendations() {
        binding.rvRecommendation.layoutManager = LinearLayoutManager(
            this,
            LinearLayoutManager.HORIZONTAL,
            false
        )

        recommendationAdapter = WisataHorizontalAdapter(allWisata) { wisata ->
            openDetail(wisata)
        }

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

    private fun filterData() {

        val baseFiltered = allWisata.filter { wisata ->

            val matchCategory =
                selectedCategory == "All" ||
                        wisata.kategori.equals(
                            selectedCategory,
                            ignoreCase = true
                        )

            val matchQuery =
                currentQuery.isEmpty() ||
                        wisata.nama.lowercase().contains(currentQuery) ||
                        wisata.lokasi.lowercase().contains(currentQuery)

            matchCategory && matchQuery
        }

        val recommendationFiltered =
            if (selectedLocationKeyword.isNotEmpty()) {

                baseFiltered.filter { wisata ->
                    wisata.lokasi.lowercase().contains(selectedLocationKeyword) ||
                            selectedLocationKeyword.contains(
                                wisata.lokasi.lowercase()
                            )
                }

            } else {
                baseFiltered
            }

        // Perbarui data adapter tanpa membuat adapter baru
        if (::adapter.isInitialized) {
            adapter.updateData(baseFiltered)
        }

        if (::recommendationAdapter.isInitialized) {
            recommendationAdapter.updateData(recommendationFiltered)
        }
    }

    private fun setupBottomNavigation() {
        binding.navFavorite.setOnClickListener {
            startActivity(Intent(this, FavoriteActivity::class.java))
        }

        binding.navOrders.setOnClickListener {
            startActivity(Intent(this, MyOrdersActivity::class.java))
        }

        binding.navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    private fun setupLocationPicker() {
        binding.btnNotification.setOnClickListener {

            AlertDialog.Builder(this)
                .setTitle("Pilih Lokasi Wisata")
                .setMessage(
                    "Lokasi terpilih saat ini:\n" +
                            "$selectedLocationLabel\n" +
                            "Koordinat: $selectedCoordinates"
                )
                .setPositiveButton("Pilih di Peta") { _, _ ->
                    openMapPicker()
                }
                .setNeutralButton("Reset Lokasi") { _, _ ->

                    selectedLocationLabel = "Semua Lokasi"
                    selectedLocationKeyword = ""
                    selectedCoordinates = "-"

                    filterData()

                    Toast.makeText(
                        this,
                        "Filter lokasi direset ke semua wilayah",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                .setNegativeButton("Tutup", null)
                .show()
        }
    }
}
