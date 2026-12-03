
package com.example.wisataapp.Data

import com.example.wisataapp.Model.Wisata
import com.example.wisataapp.R

object DataDummy {

    fun getListWisata(): ArrayList<Wisata> {
        return arrayListOf(

            // 1. Tegalalang Rice Terrace
            Wisata(
                id = 1,
                nama = "Tegalalang Rice Terrace",
                lokasi = "Ubud, Gianyar, Bali",
                kategori = "Nature",
                hargaTiket = "Rp 50.000",
                jamBuka = "07:00 - 18:00",
                rating = "4.8",
                jumlahUlasan = "2.4k",
                deskripsi = "Tegalalang Rice Terrace merupakan salah satu destinasi wisata alam yang terkenal di kawasan Ubud, Bali. Tempat ini menawarkan pemandangan hamparan sawah hijau yang tersusun bertingkat mengikuti kontur perbukitan. Keindahan teraseringnya menjadi daya tarik bagi wisatawan yang ingin menikmati suasana pedesaan Bali yang asri dan menenangkan.\n\nSelain menikmati panorama persawahan, pengunjung dapat berjalan menyusuri area persawahan, mengabadikan foto, dan melihat sistem irigasi tradisional Subak yang menjadi bagian dari budaya pertanian masyarakat Bali. Udara yang relatif sejuk dan pemandangan alam yang terbuka menjadikan tempat ini cocok untuk bersantai sekaligus menikmati keindahan alam.",
                koordinatMaps = "geo:-8.4312,115.2793?q=Tegalalang+Rice+Terrace",
                gambarResId = R.drawable.tegallalang,
                gambarResIds = arrayListOf(
                    R.drawable.tegallalang,
                    R.drawable.tegallalang_2,
                    R.drawable.tegallalang_3
                )
            ),

            // 2. Candi Prambanan
            Wisata(
                id = 2,
                nama = "Candi Prambanan",
                lokasi = "Sleman, Yogyakarta",
                kategori = "Culture",
                hargaTiket = "Rp 75.000",
                jamBuka = "06:30 - 17:00",
                rating = "4.9",
                jumlahUlasan = "5.1k",
                deskripsi = "Candi Prambanan merupakan kompleks candi Hindu yang menjadi salah satu peninggalan sejarah dan budaya terkenal di Indonesia. Kompleks ini memiliki bangunan candi yang menjulang tinggi dengan arsitektur khas dan detail relief yang menggambarkan kisah-kisah dari cerita Ramayana. Keindahan bangunannya menjadikan Prambanan sebagai salah satu tujuan wisata sejarah dan budaya yang menarik untuk dikunjungi.\n\nSaat berkunjung, wisatawan dapat melihat lebih dekat bangunan candi, mempelajari sejarah peninggalan masa lampau, serta menikmati suasana kawasan kompleks candi yang luas. Pengunjung juga dapat mengabadikan keindahan arsitektur candi dari berbagai sudut. Tempat ini cocok bagi wisatawan yang ingin mengenal sejarah, seni bangunan, dan kebudayaan Indonesia.",
                koordinatMaps = "geo:-7.7520,110.4915?q=Candi+Prambanan",
                gambarResId = R.drawable.prambanan,
                gambarResIds = arrayListOf(
                    R.drawable.prambanan,
                    R.drawable.prambanan_2,
                    R.drawable.prambanan_3
                )
            ),

            // 3. Gunung Bromo
            Wisata(
                id = 3,
                nama = "Gunung Bromo",
                lokasi = "Probolinggo, Jawa Timur",
                kategori = "Adventure",
                hargaTiket = "Rp 75.000",
                jamBuka = "03:00 - 17:00",
                rating = "4.9",
                jumlahUlasan = "6.5k",
                deskripsi = "Gunung Bromo merupakan destinasi wisata petualangan yang terkenal dengan panorama pegunungan dan pemandangan matahari terbitnya. Kawasan ini memiliki daya tarik berupa lautan pasir yang luas, kawah gunung berapi, serta pemandangan perbukitan yang mengelilinginya. Suasana alam yang khas menjadikan Bromo sebagai salah satu destinasi favorit bagi wisatawan yang ingin menikmati pengalaman wisata alam pegunungan.\n\nPengunjung dapat menikmati pemandangan dari area penanjakan, menjelajahi lautan pasir, dan mengunjungi kawasan kawah sesuai aturan serta kondisi operasional yang berlaku. Perjalanan menuju beberapa titik wisata juga dapat menjadi pengalaman petualangan tersendiri. Wisatawan disarankan mempersiapkan pakaian hangat, menjaga kondisi fisik, dan mengikuti petunjuk keselamatan selama berada di kawasan gunung.",
                koordinatMaps = "geo:-7.9425,112.9530?q=Gunung+Bromo",
                gambarResId = R.drawable.gunung_bromo,
                gambarResIds = arrayListOf(
                    R.drawable.gunung_bromo,
                    R.drawable.gunung_bromo_2,
                    R.drawable.gunung_bromo_3
                )
            ),

            // 4. Pura Ulun Danu Beratan
            Wisata(
                id = 4,
                nama = "Pura Ulun Danu Beratan",
                lokasi = "Bedugul, Tabanan, Bali",
                kategori = "Culture",
                hargaTiket = "Rp 50.000",
                jamBuka = "07:00 - 19:00",
                rating = "4.8",
                jumlahUlasan = "4.2k",
                deskripsi = "Pura Ulun Danu Beratan merupakan salah satu ikon wisata budaya Bali yang terletak di tepi Danau Beratan, kawasan Bedugul. Pura ini dikenal dengan bangunan meru bertingkat yang terlihat seolah-olah berada di atas permukaan danau. Pemandangan danau yang dikelilingi perbukitan serta udara sejuk khas dataran tinggi membuat kawasan ini memiliki suasana yang indah dan menenangkan.\n\nSelain menikmati pemandangan pura, wisatawan dapat berjalan di sekitar kawasan danau, mengamati arsitektur bangunan pura, dan mengabadikan panorama alam dari berbagai sudut. Tempat ini juga memberikan kesempatan bagi pengunjung untuk mengenal salah satu bagian dari tradisi dan kehidupan budaya masyarakat Bali. Pengunjung diharapkan menjaga kebersihan serta menghormati area yang digunakan untuk kegiatan keagamaan.",
                koordinatMaps = "geo:-8.2750,115.1660?q=Pura+Ulun+Danu+Beratan",
                gambarResId = R.drawable.pura_ulun_danu,
                gambarResIds = arrayListOf(
                    R.drawable.pura_ulun_danu,
                    R.drawable.pura_ulun_danu_2,
                    R.drawable.pura_ulun_danu_3
                )
            ),

            // 5. Pantai Kelingking
            Wisata(
                id = 5,
                nama = "Pantai Kelingking",
                lokasi = "Nusa Penida, Bali",
                kategori = "Nature",
                hargaTiket = "Rp 25.000",
                jamBuka = "07:00 - 18:00",
                rating = "4.9",
                jumlahUlasan = "6.2k",
                deskripsi = "Pantai Kelingking merupakan salah satu destinasi alam terkenal di Nusa Penida, Bali. Tempat ini memiliki tebing tinggi dengan bentuk unik yang menyerupai kepala dinosaurus jika dilihat dari sudut pandang tertentu. Perpaduan tebing hijau, pasir pantai, dan laut berwarna biru menciptakan panorama alam yang menjadi daya tarik utama bagi wisatawan.\n\nPengunjung dapat menikmati pemandangan dari area atas tebing dan mengabadikan keindahan pantai dari beberapa titik pengamatan. Terdapat jalur menurun menuju area pantai, tetapi jalurnya cukup curam dan membutuhkan kondisi fisik yang baik. Wisatawan sebaiknya memperhatikan kondisi cuaca, menggunakan alas kaki yang sesuai, serta mengikuti petunjuk keselamatan selama berkunjung.",
                koordinatMaps = "geo:-8.7500,115.4720?q=Kelingking+Beach",
                gambarResId = R.drawable.pantai_kelingking,
                gambarResIds = arrayListOf(
                    R.drawable.pantai_kelingking,
                    R.drawable.pantai_kelingking_2,
                    R.drawable.pantai_kelingking_3
                )
            ),

            // 6. Kawah Ijen
            Wisata(
                id = 6,
                nama = "Kawah Ijen",
                lokasi = "Banyuwangi, Jawa Timur",
                kategori = "Adventure",
                hargaTiket = "Rp 100.000",
                jamBuka = "02:00 - 12:00",
                rating = "4.8",
                jumlahUlasan = "3.9k",
                deskripsi = "Kawah Ijen merupakan destinasi wisata alam dan petualangan yang terkenal dengan danau kawah berwarna toska di kawasan pegunungan. Kawasan ini juga dikenal karena fenomena api biru yang dapat terlihat pada kondisi tertentu di sekitar area kawah. Pemandangan alam pegunungan, jalur pendakian, dan panorama kawah menjadikan Ijen sebagai tujuan menarik bagi wisatawan yang menyukai kegiatan luar ruangan.\n\nUntuk mencapai area kawah, pengunjung perlu melakukan pendakian melalui jalur yang telah ditentukan. Perjalanan ini membutuhkan persiapan fisik, perlengkapan yang sesuai, dan kepatuhan terhadap arahan petugas. Kondisi kawah dapat berubah, sehingga pengunjung harus memperhatikan informasi keselamatan dan aturan kunjungan yang berlaku sebelum melakukan pendakian.",
                koordinatMaps = "geo:-8.0580,114.2420?q=Kawah+Ijen",
                gambarResId = R.drawable.kawah_ijen,
                gambarResIds = arrayListOf(
                    R.drawable.kawah_ijen,
                    R.drawable.kawah_ijen_2,
                    R.drawable.kawah_ijen_3
                )
            )
        )
    }
}
