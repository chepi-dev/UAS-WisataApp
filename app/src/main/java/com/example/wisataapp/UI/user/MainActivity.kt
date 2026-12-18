
    package com.example.wisataapp.UI.user

    import android.Manifest
    import android.annotation.SuppressLint
    import android.content.Context
    import android.content.Intent
    import android.content.pm.PackageManager
    import android.location.Geocoder
    import android.location.Location
    import android.location.LocationManager
    import android.os.Build
    import android.os.Bundle
    import android.widget.Toast
    import androidx.activity.enableEdgeToEdge
    import androidx.activity.result.contract.ActivityResultContracts
    import androidx.appcompat.app.AlertDialog
    import androidx.appcompat.app.AppCompatActivity
    import androidx.appcompat.widget.SearchView
    import androidx.core.content.ContextCompat
    import androidx.core.view.ViewCompat
    import androidx.core.view.WindowInsetsCompat
    import androidx.recyclerview.widget.LinearLayoutManager
    import com.example.wisataapp.Adapter.WisataAdapter
    import com.example.wisataapp.Adapter.WisataHorizontalAdapter
    import com.example.wisataapp.Data.SessionManager
    import com.example.wisataapp.Data.local.WisataDao
    import com.example.wisataapp.Model.Wisata
    import com.example.wisataapp.R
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
        private var detectedCity = "Belum terdeteksi"
        private var detectedCoordinates = "-"

        private val locationPermissionLauncher = registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->

            val granted =
                permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                        permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true

            if (granted) {
                detectUserLocation()
            } else {
                detectedCity = "Izin lokasi ditolak"
            }
        }

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)

            enableEdgeToEdge()

            binding = ActivityMainBinding.inflate(layoutInflater)
            setContentView(binding.root)

            wisataDao = WisataDao(this)
            sessionManager = SessionManager(this)

            // Tidak ada pemeriksaan login di halaman utama.
            // Pengguna tamu dan pengguna yang sudah login boleh masuk.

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
            setupNotification()
            checkLocationPermissionAndDetect()

            binding.chipGroupCategory.check(R.id.chip_all)

            filterData()
        }

        override fun onResume() {
            super.onResume()

            allWisata = wisataDao.getAllWisata()
            filterData()
        }

        private fun checkLocationPermissionAndDetect() {

            val fineGranted = ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED

            val coarseGranted = ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED

            if (fineGranted || coarseGranted) {
                detectUserLocation()
            } else {
                locationPermissionLauncher.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            }
        }

        @SuppressLint("MissingPermission")
        private fun detectUserLocation() {

            try {

                val locationManager =
                    getSystemService(Context.LOCATION_SERVICE) as LocationManager

                val providers = locationManager.getProviders(true)

                var bestLocation: Location? = null

                for (provider in providers) {

                    val loc =
                        locationManager.getLastKnownLocation(provider) ?: continue

                    if (
                        bestLocation == null ||
                        loc.accuracy < bestLocation.accuracy
                    ) {
                        bestLocation = loc
                    }
                }

                if (bestLocation != null) {

                    val lat = String.format(
                        Locale.US,
                        "%.4f",
                        bestLocation.latitude
                    )

                    val lon = String.format(
                        Locale.US,
                        "%.4f",
                        bestLocation.longitude
                    )

                    detectedCoordinates = "$lat, $lon"

                    val geocoder = Geocoder(
                        this,
                        Locale.forLanguageTag("id-ID")
                    )

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

                        geocoder.getFromLocation(
                            bestLocation.latitude,
                            bestLocation.longitude,
                            1
                        ) { addresses ->

                            val city =
                                addresses.firstOrNull()?.subAdminArea
                                    ?: addresses.firstOrNull()?.locality
                                    ?: "Lokasi GPS Aktif"

                            runOnUiThread {
                                detectedCity = city

                                Toast.makeText(
                                    this,
                                    "Lokasi terdeteksi: $detectedCity",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }

                    } else {

                        @Suppress("DEPRECATION")
                        val addresses = geocoder.getFromLocation(
                            bestLocation.latitude,
                            bestLocation.longitude,
                            1
                        )

                        detectedCity =
                            addresses?.firstOrNull()?.subAdminArea
                                ?: addresses?.firstOrNull()?.locality
                                        ?: "Lokasi GPS Aktif"

                        Toast.makeText(
                            this,
                            "Lokasi terdeteksi: $detectedCity",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                } else {

                    detectedCity = "GPS aktif (menunggu sinyal)"
                }

            } catch (e: Exception) {

                detectedCity = "Tidak dapat mendeteksi lokasi"
            }
        }

        private fun openDetail(wisata: Wisata) {

            val intent = Intent(
                this,
                DetailActivity::class.java
            )

            intent.putExtra("EXTRA_WISATA", wisata)

            startActivity(intent)
        }

        private fun setupPopularDestinations() {

            binding.rvWisata.layoutManager =
                LinearLayoutManager(this)

            adapter = WisataAdapter(allWisata) { wisata ->
                openDetail(wisata)
            }

            binding.rvWisata.adapter = adapter
        }

        private fun setupRecommendations() {

            binding.rvRecommendation.layoutManager =
                LinearLayoutManager(
                    this,
                    LinearLayoutManager.HORIZONTAL,
                    false
                )

            recommendationAdapter =
                WisataHorizontalAdapter(allWisata) { wisata ->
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

            val filtered = allWisata.filter { wisata ->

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

            adapter = WisataAdapter(filtered) { wisata ->
                openDetail(wisata)
            }

            binding.rvWisata.adapter = adapter

            recommendationAdapter =
                WisataHorizontalAdapter(filtered) { wisata ->
                    openDetail(wisata)
                }

            binding.rvRecommendation.adapter = recommendationAdapter
        }

        private fun setupBottomNavigation() {

            binding.navFavorite.setOnClickListener {
                startActivity(
                    Intent(this, FavoriteActivity::class.java)
                )
            }

            binding.navOrders.setOnClickListener {
                startActivity(
                    Intent(this, MyOrdersActivity::class.java)
                )
            }

            binding.navProfile.setOnClickListener {
                startActivity(
                    Intent(this, ProfileActivity::class.java)
                )
            }
        }

        private fun setupNotification() {

            binding.btnNotification.setOnClickListener {

                detectUserLocation()

                AlertDialog.Builder(this)
                    .setTitle("Deteksi Lokasi & Info")
                    .setMessage(
                        "Lokasi Anda Saat Ini:\n" +
                                "$detectedCity\n" +
                                "Koordinat: $detectedCoordinates"
                    )
                    .setPositiveButton("Cari Wisata di Sekitar") { _, _ ->

                        val keywordKota = detectedCity
                            .replace("Kota ", "", ignoreCase = true)
                            .replace("Kabupaten ", "", ignoreCase = true)
                            .trim()

                        if (
                            keywordKota.isNotEmpty() &&
                            !detectedCity.contains("Belum") &&
                            !detectedCity.contains("ditolak")
                        ) {

                            binding.searchView.setQuery(
                                keywordKota,
                                true
                            )

                        } else {

                            Toast.makeText(
                                this,
                                "Aktifkan GPS perangkat untuk mencari wisata terdekat",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                    .setNegativeButton("Tutup", null)
                    .show()
            }
        }
    }
