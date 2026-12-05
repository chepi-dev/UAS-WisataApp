Laporan Progres 4.0 — Penyelesaian Fitur Backend Jelantara (Autentikasi Wajib, Booking Multi-Hari, Rating & Ulasan, Deteksi Lokasi GPS)

Tanggal Update: 5 Desember 2026

Pengembang Backend: Chepi (chepi-dev)

Rekan Pengembang UI/Frontend: nuralifah27

Status Kompilasi: BUILD & RUN SUCCESSFUL (Zero Error)

1. Ringkasan Pembaruan Backend pada Progres 4.0

Menindaklanjuti penggabungan layout UI dari rekan tim (Dokumentasi_Progres_Jelantara_2.md) dan daftar kebutuhan fitur lanjutan, seluruh fungsionalitas backend, keamanan sesi pengguna, dan pembaruan skema database SQLite telah selesai diimplementasikan.

A. Pembaruan Skema Database SQLite (AppDatabase.kt, Order.kt, OrderDao.kt)

Migrasi Versi Database (DATABASE_VERSION = 2):

Menambahkan kolom namaPemesan TEXT DEFAULT '' pada tabel orders agar identitas pemesan tiket tersimpan permanen di database lokal.

Mempertahankan mekanisme sinkronisasi ID gambar otomatis di onOpen() agar aset drawable tetap konsisten.

Pembaruan OrderDao.kt & Order.kt:

Menyesuaikan insertOrder(), getOrdersByUser(), dan menambahkan getAllOrders() untuk mendukung pembacaan data namaPemesan, rating, dan ulasan secara lengkap.

B. Penegakan Autentikasi Wajib / Auth Guard (MainActivity.kt & BookingActivity.kt)

Proteksi Sesi Pengguna:

Menambahkan validasi pengecekan SessionManager di awal onCreate() pada MainActivity.kt dan BookingActivity.kt.

Pengguna dengan status belum login atau sesi tamu (tamu@jelantara.id) otomatis diarahkan ke LoginActivity terlebih dahulu.

Memastikan setiap riwayat pemesanan tiket, E-Ticket, dan pemberian rating tercatat secara akurat berdasarkan akun pengguna yang sedang aktif.

C. Pemesanan Tiket Multi-Hari & Data Pemesan (BookingActivity.kt, PaymentActivity.kt, ETicketActivity.kt)

Input Nama Pemesan (activity_booking.xml & BookingActivity.kt):

Menambahkan kolom input et_booking_customer_name yang otomatis terisi nama pengguna dari SessionManager (dan dapat diubah jika memesan untuk pengunjung lain).

Pemilihan Rentang Tanggal > 1 Hari (MaterialDatePicker):

Mengganti pemilih tanggal tunggal menjadi MaterialDatePicker.Builder.dateRangePicker().

Pengguna dapat memilih kunjungan 1 hari maupun beberapa hari; sistem otomatis menghitung selisih durasi hari dan mengalikan subtotal (hargaTiket * jumlahTiket * jumlahHari).

Integrasi ke Pembayaran & E-Ticket:

PaymentActivity.kt menangkap EXTRA_NAMA_PEMESAN dan EXTRA_DURASI_HARI, menyimpannya ke tabel orders SQLite, dan meneruskannya ke ETicketActivity.kt untuk ditampilkan pada ringkasan tiket.

D. Fitur Rating & Ulasan Pasca-Kunjungan (MyOrdersActivity.kt & OrderAdapter.kt)

Dialog Rating Interaktif:

Pada halaman Pesanan Saya, pengguna dapat membuka detail tiket berstatus "Aktif" dan menekan tombol "Beri Rating".

Menampilkan dialog berisi komponen RatingBar (1–5 bintang) dan kolom teks ulasan.

Pembaruan Status Otomatis:

Setelah rating dikirim via OrderDao.submitRating(), skor bintang dan ulasan tersimpan ke SQLite, status pesanan otomatis berubah menjadi "Selesai", dan badge rating langsung tampil pada kartu riwayat pesanan.

E. Deteksi Lokasi GPS & Pencarian Wisata Sekitar (MainActivity.kt & AndroidManifest.xml)

Izin & Pembacaan Lokasi (LocationManager & Geocoder):

Menambahkan izin ACCESS_FINE_LOCATION dan ACCESS_COARSE_LOCATION di AndroidManifest.xml.

MainActivity.kt mendeteksi koordinat GPS pengguna saat aplikasi dibuka dan menerjemahkannya menjadi nama kota/kabupaten melalui Reverse Geocoding.

Filter Wisata Terdekat:

Menambahkan dialog informasi lokasi terkini pada tombol kanan atas Beranda beserta aksi cepat "Cari Wisata di Sekitar" yang otomatis menyaring daftar destinasi sesuai wilayah pengguna.

2. Alur Lengkap Sistem (End-to-End Flow)

SplashActivity / LoginActivity (Wajib Login Akun Terdaftar)
  └── MainActivity (Auth Guard + Deteksi Lokasi GPS + Data Wisata Dinamis SQLite)
        └── DetailActivity
              └── BookingActivity (Auth Guard + Input Nama Pemesan + Rentang Tanggal >= 1 Hari)
                    └── PaymentActivity (Simpan Order ke SQLite v2)
                          └── ETicketActivity (Tampil Kode Booking & Nama Pemesan)
                                └── MyOrdersActivity (Riwayat Per Akun + Dialog Rating & Ulasan -> Status "Selesai")


3. Catatan Kolaborasi & Sisa Pekerjaan Tim

Backend (chepi-dev): Seluruh alur CRUD SQLite, penegakan login wajib (Auth Guard), booking multi-hari, nama pemesan, rating & ulasan, serta deteksi lokasi GPS sudah selesai dan siap diuji menyeluruh bersama modul Admin.

Frontend / UI (nuralifah27): Melakukan perapian akhir pada aset ikon-ikon (res/drawable/) sesuai catatan progres sebelumnya.