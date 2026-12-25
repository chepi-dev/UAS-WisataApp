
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
                lokasi = "Gianyar, Bali",
                kategori = "Nature",
                hargaTiket = "Rp25.000",
                jamBuka = "08.00 - 18.00",
                rating = "4.8",
                jumlahUlasan = "1250",
                deskripsi = "Tegalalang Rice Terrace merupakan destinasi wisata alam di Bali yang terkenal dengan pemandangan sawah berundak. Hamparan persawahan hijau dan suasana pedesaan menjadikan tempat ini cocok untuk menikmati keindahan alam dan berfoto.",
                koordinatMaps = "geo:-8.4312,115.2793",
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
                hargaTiket = "Rp50.000",
                jamBuka = "06.30 - 17.00",
                rating = "4.9",
                jumlahUlasan = "2100",
                deskripsi = "Candi Prambanan merupakan kompleks candi Hindu terbesar di Indonesia yang dikenal dengan bangunan candi menjulang tinggi dan relief yang memiliki nilai sejarah serta budaya.",
                koordinatMaps = "geo:-7.7520,110.4915",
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
                hargaTiket = "Rp54.000",
                jamBuka = "00.00 - 23.59",
                rating = "4.9",
                jumlahUlasan = "1800",
                deskripsi = "Gunung Bromo merupakan salah satu destinasi wisata alam terkenal di Jawa Timur. Kawasan ini memiliki pemandangan lautan pasir, kawah gunung, serta panorama matahari terbit yang menjadi daya tarik wisatawan.",
                koordinatMaps = "geo:-7.9425,112.9530",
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
                lokasi = "Tabanan, Bali",
                kategori = "Culture",
                hargaTiket = "Rp40.000",
                jamBuka = "07.00 - 19.00",
                rating = "4.8",
                jumlahUlasan = "1500",
                deskripsi = "Pura Ulun Danu Beratan merupakan pura yang berada di tepi Danau Beratan, Bali. Pemandangan pura yang seolah mengapung di atas danau dengan latar pegunungan menjadikannya salah satu ikon wisata Bali.",
                koordinatMaps = "geo:-8.2750,115.1660",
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
                hargaTiket = "Rp10.000",
                jamBuka = "07.00 - 18.00",
                rating = "4.9",
                jumlahUlasan = "2300",
                deskripsi = "Pantai Kelingking terkenal dengan tebingnya yang memiliki bentuk menyerupai kepala dinosaurus. Dari atas tebing, pengunjung dapat menikmati pemandangan laut biru dan pasir putih yang indah.",
                koordinatMaps = "geo:-8.7500,115.4720",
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
                hargaTiket = "Rp20.000",
                jamBuka = "00.00 - 12.00",
                rating = "4.8",
                jumlahUlasan = "1350",
                deskripsi = "Kawah Ijen merupakan destinasi wisata alam yang terkenal dengan danau kawah berwarna hijau kebiruan dan fenomena api biru. Pengunjung dapat menikmati pemandangan kawah dari area puncak setelah melakukan pendakian.",
                koordinatMaps = "geo:-8.0580,114.2420",
                gambarResId = R.drawable.kawah_ijen,
                gambarResIds = arrayListOf(
                    R.drawable.kawah_ijen,
                    R.drawable.kawah_ijen_2,
                    R.drawable.kawah_ijen_3
                )
            ),

            // 7. Danau Toba
            Wisata(
                id = 7,
                nama = "Danau Toba",
                lokasi = "Sumatera Utara",
                kategori = "Nature",
                hargaTiket = "Rp20.000",
                jamBuka = "08.00 - 17.00",
                rating = "0.0",
                jumlahUlasan = "0",
                deskripsi = "Danau Toba merupakan danau vulkanik terbesar di Indonesia yang berada di Sumatera Utara. Di tengah danau terdapat Pulau Samosir yang memiliki pemandangan alam serta budaya Batak yang menarik untuk dijelajahi.",
                koordinatMaps = "geo:2.6845,98.8756",
                gambarResId = R.drawable.danau_toba,
                gambarResIds = arrayListOf(
                    R.drawable.danau_toba,
                    R.drawable.danau_toba_2,
                    R.drawable.danau_toba_3
                )
            ),

            // 8. Pantai Lampuuk
            Wisata(
                id = 8,
                nama = "Pantai Lampuuk",
                lokasi = "Aceh Besar, Aceh",
                kategori = "Nature",
                hargaTiket = "Rp5.000",
                jamBuka = "08.00 - 18.00",
                rating = "0.0",
                jumlahUlasan = "0",
                deskripsi = "Pantai Lampuuk merupakan pantai yang terkenal dengan pasir putih, air laut berwarna biru, dan garis pantai yang indah. Suasananya cocok untuk menikmati pemandangan laut dan bersantai.",
                koordinatMaps = "geo:5.4980,95.2340",
                gambarResId = R.drawable.pantai_lampuuk,
                gambarResIds = arrayListOf(
                    R.drawable.pantai_lampuuk,
                    R.drawable.pantai_lampuuk_2,
                    R.drawable.pantai_lampuuk_3
                )
            ),

            // 9. Candi Borobudur
            Wisata(
                id = 9,
                nama = "Candi Borobudur",
                lokasi = "Magelang, Jawa Tengah",
                kategori = "Culture",
                hargaTiket = "Rp50.000",
                jamBuka = "07.00 - 17.00",
                rating = "0.0",
                jumlahUlasan = "0",
                deskripsi = "Candi Borobudur merupakan candi Buddha terbesar di dunia yang memiliki banyak relief dan stupa. Bangunan bersejarah ini menjadi warisan budaya Indonesia yang memiliki nilai sejarah, seni, dan keagamaan.",
                koordinatMaps = "geo:-7.6079,110.2038",
                gambarResId = R.drawable.borobudur,
                gambarResIds = arrayListOf(
                    R.drawable.borobudur,
                    R.drawable.borobudur_2,
                    R.drawable.borobudur_3
                )
            ),

            // 10. Taman Nasional Ujung Kulon
            Wisata(
                id = 10,
                nama = "Taman Nasional Ujung Kulon",
                lokasi = "Pandeglang, Banten",
                kategori = "Nature",
                hargaTiket = "Rp5.000",
                jamBuka = "08.00 - 17.00",
                rating = "0.0",
                jumlahUlasan = "0",
                deskripsi = "Taman Nasional Ujung Kulon merupakan kawasan konservasi alam yang terkenal sebagai habitat badak Jawa. Kawasan ini memiliki hutan tropis, pantai, dan keanekaragaman flora serta fauna.",
                koordinatMaps = "geo:-6.7500,105.3500",
                gambarResId = R.drawable.ujung_kulon,
                gambarResIds = arrayListOf(
                    R.drawable.ujung_kulon,
                    R.drawable.ujung_kulon_2,
                    R.drawable.ujung_kulon_3
                )
            ),

            // 11. Gunung Rinjani
            Wisata(
                id = 11,
                nama = "Gunung Rinjani",
                lokasi = "Lombok, Nusa Tenggara Barat",
                kategori = "Adventure",
                hargaTiket = "Rp50.000",
                jamBuka = "Sesuai jadwal pendakian",
                rating = "0.0",
                jumlahUlasan = "0",
                deskripsi = "Gunung Rinjani merupakan gunung berapi yang berada di Pulau Lombok. Destinasi ini terkenal dengan pemandangan alam pegunungan, Danau Segara Anak, serta jalur pendakian yang menantang.",
                koordinatMaps = "geo:-8.4113,116.4573",
                gambarResId = R.drawable.gunung_rinjani,
                gambarResIds = arrayListOf(
                    R.drawable.gunung_rinjani,
                    R.drawable.gunung_rinjani_2,
                    R.drawable.gunung_rinjani_3
                )
            ),

            // 12. Kepulauan Derawan
            Wisata(
                id = 12,
                nama = "Kepulauan Derawan",
                lokasi = "Berau, Kalimantan Timur",
                kategori = "Nature",
                hargaTiket = "Rp10.000",
                jamBuka = "08.00 - 17.00",
                rating = "0.0",
                jumlahUlasan = "0",
                deskripsi = "Kepulauan Derawan merupakan kawasan wisata bahari yang memiliki pantai berpasir putih, air laut jernih, dan kehidupan bawah laut yang beragam. Pengunjung dapat menikmati aktivitas snorkeling dan menyelam.",
                koordinatMaps = "geo:2.2830,118.2420",
                gambarResId = R.drawable.kepulauan_derawan,
                gambarResIds = arrayListOf(
                    R.drawable.kepulauan_derawan,
                    R.drawable.kepulauan_derawan_2,
                    R.drawable.kepulauan_derawan_3
                )
            ),

            // 13. Pantai Parangtritis
            Wisata(
                id = 13,
                nama = "Pantai Parangtritis",
                lokasi = "Bantul, Yogyakarta",
                kategori = "Nature",
                hargaTiket = "Rp15.000",
                jamBuka = "06.00 - 18.00",
                rating = "0.0",
                jumlahUlasan = "0",
                deskripsi = "Pantai Parangtritis merupakan pantai terkenal di Yogyakarta yang memiliki hamparan pasir luas dan pemandangan laut selatan. Pantai ini juga dikenal dengan panorama matahari terbenam dan gumuk pasir di sekitarnya.",
                koordinatMaps = "geo:-8.0256,110.3290",
                gambarResId = R.drawable.parangtritis,
                gambarResIds = arrayListOf(
                    R.drawable.parangtritis,
                    R.drawable.parangtritis_2,
                    R.drawable.parangtritis_3
                )
            ),

            // 14. Air Terjun Tumpak Sewu
            Wisata(
                id = 14,
                nama = "Air Terjun Tumpak Sewu",
                lokasi = "Lumajang, Jawa Timur",
                kategori = "Adventure",
                hargaTiket = "Rp20.000",
                jamBuka = "07.00 - 17.00",
                rating = "0.0",
                jumlahUlasan = "0",
                deskripsi = "Air Terjun Tumpak Sewu merupakan air terjun yang memiliki aliran air melebar menyerupai tirai. Dikelilingi tebing dan pepohonan hijau, tempat ini menawarkan pemandangan alam yang indah dan pengalaman petualangan.",
                koordinatMaps = "geo:-8.2300,112.9220",
                gambarResId = R.drawable.tumpak_sewu,
                gambarResIds = arrayListOf(
                    R.drawable.tumpak_sewu,
                    R.drawable.tumpak_sewu_2,
                    R.drawable.tumpak_sewu_3
                )
            )
        )
    }
}
