# Laporan Progres 3.0 — Integrasi Database SQLite Lokal, Autentikasi Multi-Role & Alur Booking (Jelantara)

**Tanggal Update:** 4 Desember 2026  
**Pengembang:** Chepi (`chepi-dev`)  
**Status Kompilasi:** `BUILD & COMPILE SUCCESSFUL` (Zero Error)

---

## 1. Ringkasan Pencapaian pada Progres 3.0

Pada tahap ini, seluruh error kompilasi pasca-restrukturisasi folder telah diselesaikan dan aplikasi **Jelantara** telah berhasil beralih dari data statis menuju **Database SQLite Lokal (`jelantara.db`)** yang dinamis.

### A. Fondasi Database SQLite (`Data/local/` & `Model/`)
* **`AppDatabase.kt` (`SQLiteOpenHelper`):**
  * Mengelola 3 tabel utama secara otomatis: `wisata`, `users`, dan `orders`.
  * Dilengkapi mekanisme **Auto Pre-Populate**: saat aplikasi pertama kali diinstal, database otomatis terisi dengan seluruh data awal dari `DataDummy.kt` serta 1 akun Admin bawaan (`admin@jelantara.id` / password `admin123`).
* **Data Access Objects (DAO):**
  * `WisataDao.kt`: Menyediakan operasi CRUD lengkap (`getAllWisata`, `insertWisata`, `updateWisata`, `deleteWisata`).
  * `UserDao.kt`: Menyediakan fungsi registrasi akun baru (`registerUser`) dan verifikasi login (`loginUser`).
  * `OrderDao.kt`: Menyediakan fungsi penyimpanan transaksi pemesanan tiket (`insertOrder`), riwayat pesanan per pengguna (`getOrdersByUser`), pembaruan status, dan pemberian rating/ulasan (`submitRating`).
* **Model Data (`Model/`):**
  * Menambahkan `User.kt` dan `Order.kt` mendampingi `Wisata.kt`.

### B. Autentikasi Multi-Role & Manajemen Sesi (`UI/auth/` & `Data/`)
* **`SessionManager.kt`:** Menyimpan sesi login aktif (`USER_NAME`, `USER_EMAIL`, `USER_ROLE`, `IS_LOGGED_IN`) menggunakan `SharedPreferences`.
* **`RegistrationActivity.kt`:** Pendaftaran akun baru kini tersimpan permanen ke tabel `users` di SQLite.
* **`LoginActivity.kt` & `SplashActivity.kt`:** Mendukung pemisahan hak akses (*Role-Based Routing*):
  * Login sebagai **Admin** (`admin@jelantara.id` / `admin123`) otomatis diarahkan ke `AdminDashboardActivity`.
  * Login sebagai **User terdaftar** atau **Tamu** diarahkan ke `MainActivity` (Beranda User).

### C. Pembaruan Modul User (`UI/user/`)
* **`MainActivity.kt`:** Sumber data daftar destinasi populer dan rekomendasi kini diambil secara **dinamis dari SQLite (`WisataDao.getAllWisata()`)** dan otomatis me-*refresh* data saat `onResume()`. Dilengkapi dialog info profil & tombol *Logout* pada navigasi Profil.
* **`DetailActivity.kt`, `BookingActivity.kt`, `FavoriteActivity.kt`, & `OnboardingActivity.kt`:** Seluruh deklarasi `package`, `import`, dan `AndroidManifest.xml` telah diselaraskan dengan struktur direktori terbaru.
* **`PaymentActivity.kt`:** Alur transaksi dari `BookingActivity` kini diteruskan ke `PaymentActivity` untuk memilih metode pembayaran (QRIS / Virtual Account / E-Wallet), membuat kode booking otomatis (`JLN-XXXXXX`), dan menyimpan pesanan ke tabel `orders` SQLite.

---

## 2. Alur Aplikasi yang Sudah Berjalan Saat Ini

```text
SplashActivity
  ├── (Belum Onboarding) ──► OnboardingActivity ──► LoginActivity
  ├── (Belum Login)      ──► LoginActivity
  │                            ├── Akun Admin (admin@jelantara.id) ──► AdminDashboardActivity
  │                            └── Akun User / Tamu ──► MainActivity (Data Dinamis SQLite)
  │                                                      ├── DetailActivity ──► BookingActivity ──► PaymentActivity (Simpan Order ke SQLite)
  │                                                      ├── FavoriteActivity
  │                                                      └── Profil (Info Akun & Logout)