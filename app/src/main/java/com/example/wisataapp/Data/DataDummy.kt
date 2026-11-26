package com.example.wisataapp.Data

import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.R

object DataDummy {
    fun getListWisata(): ArrayList<Wisata> {
        return arrayListOf(
            Wisata(
                id = 1,
                nama = "Tegalalang Rice Terrace",
                lokasi = "Ubud, Gianyar, Bali",
                kategori = "Nature",
                hargaTiket = "Rp 50.000",
                jamBuka = "07:00 - 18:00",
                rating = "4.8",
                jumlahUlasan = "2.4k",
                deskripsi = "Terasering sawah hijau bertingkat di utara Ubud yang menampilkan sistem irigasi tradisional Subak Bali dengan pemandangan lembah dan jalur jalan kaki yang sejuk.",
                koordinatMaps = "geo:-8.4312,115.2793?q=Tegalalang+Rice+Terrace",
                gambarResId = R.drawable.ic_launcher_background
            ),
            Wisata(
                id = 2,
                nama = "Prambanan Temple",
                lokasi = "Sleman, Yogyakarta",
                kategori = "Culture",
                hargaTiket = "Rp 75.000",
                jamBuka = "06:30 - 17:00",
                rating = "4.9",
                jumlahUlasan = "5.1k",
                deskripsi = "Kompleks candi Hindu terbesar di Indonesia yang dibangun pada abad ke-9, terkenal dengan arsitektur menjulang tinggi dan relief kisah Ramayana.",
                koordinatMaps = "geo:-7.7520,110.4915?q=Candi+Prambanan",
                gambarResId = R.drawable.ic_launcher_background
            ),
            Wisata(
                id = 3,
                nama = "Jimbaran Bay Seafood",
                lokasi = "Jimbaran, Bali",
                kategori = "Culinary",
                hargaTiket = "Free Entry",
                jamBuka = "11:00 - 23:00",
                rating = "4.7",
                jumlahUlasan = "3.8k",
                deskripsi = "Kawasan kuliner hidangan laut bakar tepi pantai dengan suasana matahari terbenam dan pencahayaan lentera hangat di sepanjang teluk Jimbaran.",
                koordinatMaps = "geo:-8.7745,115.1670?q=Jimbaran+Bay+Seafood",
                gambarResId = R.drawable.ic_launcher_background
            )
        )
    }
}