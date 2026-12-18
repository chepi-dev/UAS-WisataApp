
package com.example.wisataapp.UI.admin

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataapp.R
import org.json.JSONArray
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.CopyrightOverlay
import org.osmdroid.views.overlay.MapEventsOverlay
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.Overlay
import org.osmdroid.events.MapEventsReceiver
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

class MapPickerActivity : AppCompatActivity() {

    private lateinit var mapView: MapView
    private lateinit var tvInfoLokasi: TextView

    private var titikTerpilih = GeoPoint(-2.5, 118.0)
    private var namaLokasi = "Lokasi pilihan"
    private var markerLokasi: Marker? = null

    companion object {
        const val EXTRA_LATITUDE = "latitude"
        const val EXTRA_LONGITUDE = "longitude"
        const val EXTRA_ALAMAT = "alamat"

        const val EXTRA_KOORDINAT_AWAL = "koordinat_awal"
        const val EXTRA_LOKASI_AWAL = "lokasi_awal"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Configuration.getInstance().userAgentValue =
            "Jelantara/1.0 (com.example.wisataapp)"

        setContentView(R.layout.activity_map_picker)

        mapView = findViewById(R.id.mapView)
        tvInfoLokasi = findViewById(R.id.tvInfoLokasi)

        val etCariLokasi = findViewById<EditText>(R.id.etCariLokasi)
        val btnCari = findViewById<Button>(R.id.btnCariLokasi)
        val btnGunakan = findViewById<Button>(R.id.btnGunakanLokasi)

        // Pengaturan peta
        mapView.setTileSource(TileSourceFactory.MAPNIK)
        mapView.setMultiTouchControls(true)
        mapView.setBuiltInZoomControls(true)

        // Menampilkan hak cipta OpenStreetMap
        mapView.overlays.add(CopyrightOverlay(this))

        // Mengambil koordinat lama ketika mengedit wisata
        val koordinatAwal = intent.getStringExtra(
            EXTRA_KOORDINAT_AWAL
        ) ?: ""

        val lokasiAwal = intent.getStringExtra(
            EXTRA_LOKASI_AWAL
        ) ?: ""

        if (koordinatAwal.contains(",")) {
            try {
                val bagian = koordinatAwal.split(",")

                val latitude = bagian[0].trim().toDouble()
                val longitude = bagian[1].trim().toDouble()

                pilihTitik(
                    GeoPoint(latitude, longitude),
                    lokasiAwal.ifEmpty { "Lokasi sebelumnya" }
                )

                mapView.controller.setZoom(15.0)

            } catch (e: Exception) {
                tampilkanPetaAwal()
            }
        } else {
            tampilkanPetaAwal()
        }

        // Memilih titik dengan mengetuk peta
        val penerimaSentuhan = object : MapEventsReceiver {

            override fun singleTapConfirmedHelper(
                p: GeoPoint?
            ): Boolean {

                if (p != null) {
                    pilihTitik(p, "Lokasi pilihan manual")
                }

                return true
            }

            override fun longPressHelper(
                p: GeoPoint?
            ): Boolean {
                return false
            }
        }

        mapView.overlays.add(
            MapEventsOverlay(penerimaSentuhan)
        )

        // Tombol pencarian
        btnCari.setOnClickListener {

            val kataKunci = etCariLokasi.text.toString().trim()

            if (kataKunci.isEmpty()) {

                Toast.makeText(
                    this,
                    "Masukkan nama tempat",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                cariTempat(kataKunci)
            }
        }

        // Mengirim lokasi ke FormWisataActivity
        btnGunakan.setOnClickListener {

            val hasil = Intent().apply {
                putExtra(
                    EXTRA_LATITUDE,
                    titikTerpilih.latitude
                )

                putExtra(
                    EXTRA_LONGITUDE,
                    titikTerpilih.longitude
                )

                putExtra(
                    EXTRA_ALAMAT,
                    namaLokasi
                )
            }

            setResult(Activity.RESULT_OK, hasil)
            finish()
        }
    }

    private fun tampilkanPetaAwal() {

        titikTerpilih = GeoPoint(-2.5, 118.0)

        mapView.controller.setZoom(5.0)
        mapView.controller.setCenter(titikTerpilih)

        tvInfoLokasi.text =
            "Cari tempat atau ketuk titik pada peta."
    }

    private fun pilihTitik(
        titik: GeoPoint,
        nama: String
    ) {

        titikTerpilih = titik
        namaLokasi = nama

        markerLokasi?.let {
            mapView.overlays.remove(it)
        }

        markerLokasi = Marker(mapView).apply {
            position = titik
            title = nama

            setAnchor(
                Marker.ANCHOR_CENTER,
                Marker.ANCHOR_BOTTOM
            )
        }

        mapView.overlays.add(markerLokasi)

        mapView.controller.animateTo(titik)
        mapView.invalidate()

        tvInfoLokasi.text =
            "$nama\n${titik.latitude}, ${titik.longitude}"
    }

    private fun cariTempat(kataKunci: String) {

        tvInfoLokasi.text = "Sedang mencari lokasi..."

        Thread {

            var koneksi: HttpURLConnection? = null

            try {

                val kata = URLEncoder.encode(
                    kataKunci,
                    "UTF-8"
                )

                val alamatApi =
                    "https://nominatim.openstreetmap.org/search" +
                            "?q=$kata&format=jsonv2&limit=5&countrycodes=id"

                koneksi = URL(alamatApi).openConnection()
                        as HttpURLConnection

                koneksi.requestMethod = "GET"

                koneksi.setRequestProperty(
                    "User-Agent",
                    "$packageName/1.0"
                )

                koneksi.setRequestProperty(
                    "Accept-Language",
                    "id"
                )

                koneksi.connectTimeout = 15000
                koneksi.readTimeout = 15000

                val kode = koneksi.responseCode

                if (kode != HttpURLConnection.HTTP_OK) {
                    throw Exception("Server pencarian tidak merespons")
                }

                val hasil = koneksi.inputStream
                    .bufferedReader()
                    .use { it.readText() }

                val daftarHasil = JSONArray(hasil)

                runOnUiThread {

                    if (daftarHasil.length() > 0) {
                        tampilkanHasilPencarian(daftarHasil)
                    } else {

                        tvInfoLokasi.text =
                            "Lokasi tidak ditemukan."

                        Toast.makeText(
                            this,
                            "Tempat tidak ditemukan",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

            } catch (e: Exception) {

                runOnUiThread {

                    tvInfoLokasi.text =
                        "Pencarian gagal. Periksa koneksi internet."

                    Toast.makeText(
                        this,
                        "Gagal mencari lokasi",
                        Toast.LENGTH_SHORT
                    ).show()
                }

            } finally {
                koneksi?.disconnect()
            }

        }.start()
    }


    private fun tampilkanHasilPencarian(
        daftarHasil: JSONArray
    ) {

        val daftarNama = ArrayList<String>()

        for (i in 0 until daftarHasil.length()) {

            val data = daftarHasil.getJSONObject(i)

            daftarNama.add(
                data.getString("display_name")
            )
        }

        var posisiTerpilih = -1

        AlertDialog.Builder(this)
            .setTitle("Pilih Hasil Lokasi")
            .setSingleChoiceItems(
                daftarNama.toTypedArray(),
                -1
            ) { _, posisi ->

                posisiTerpilih = posisi
            }
            .setPositiveButton("Pilih Lokasi Ini") { _, _ ->

                if (posisiTerpilih != -1) {

                    val data = daftarHasil.getJSONObject(posisiTerpilih)

                    val latitude = data.getDouble("lat")
                    val longitude = data.getDouble("lon")
                    val nama = data.getString("display_name")

                    pilihTitik(
                        GeoPoint(latitude, longitude),
                        nama
                    )

                    mapView.controller.setZoom(16.0)

                } else {

                    Toast.makeText(
                        this,
                        "Pilih salah satu lokasi terlebih dahulu",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }


    override fun onResume() {
        super.onResume()
        mapView.onResume()
    }

    override fun onPause() {
        super.onPause()
        mapView.onPause()
    }

    override fun onDestroy() {
        super.onDestroy()
        mapView.onDetach()
    }
}
