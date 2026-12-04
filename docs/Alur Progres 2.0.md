# Update Struktur Direktori & Arsitektur Database (Jelantara / UAS-WisataApp)

## 1. Catatan Penting Sebelum Melanjutkan Koding (Status: Struktur Baru / Wajar Jika Muncul Error)

> **PERHATIAN UNTUK TIM (`nuralifah27` & AI Assistant):**
> Commit ini **baru merestrukturisasi folder/package dan membuat kerangka file kosong** untuk persiapan integrasi **Room Database (SQLite Lokal)** sesuai permintaan dosen agar data wisata bersifat dinamis (CRUD).
>
> **Belum ada perubahan sintaks kode, pembaruan deklarasi `package` di dalam file yang dipindah, maupun update `AndroidManifest.xml`.** Oleh karena itu, **sangat wajar jika Android Studio saat ini menampilkan banyak error merah** (*Unresolved reference `R`*, mismatch `package`, atau *Activity not found*). Jangan panik dan jangan memindahkan kembali file-file ini ke folder lama.

---

## 2. Pembagian Tugas Terbaru (Zero Conflict)

* **Developer 1 — Chepi (`chepi-dev`):**
  * Menyesuaikan deklarasi `package` pada file yang dipindahkan (`UI/auth` dan `UI/user`) serta `AndroidManifest.xml`.
  * Membangun layer database lokal (`Data/local/` & `Model/`) menggunakan **Room Database**.
  * Mengerjakan seluruh logika/fungsi pada modul **Admin** (`UI/admin/`), **Auth** (`UI/auth/`), dan alur transaksi/pesanan **User** (`UI/user/`).
* **Developer 2 — Alifah (`nuralifah27`):**
  * Fokus pada **tampilan antarmuka (`res/layout/` dan `res/drawable/`)** tanpa perlu memikirkan logika database.
  * Melengkapi layout XML yang belum ada (seperti layout form Admin untuk Tambah/Edit Wisata, layout Pembayaran, E-Ticket, Pesanan Saya, dan Profil).

---

## 3. Struktur Direktori Terbaru (`app/src/main`)

```text
app/src/main/
├── AndroidManifest.xml
├── java/com/example/wisataapp/
│   ├── Adapter/
│   │   ├── AdminWisataAdapter.kt      # [KERANGKA BARU] Adapter daftar wisata untuk halaman Admin (Edit/Hapus)
│   │   ├── DetailImageAdapter.kt      # Galeri foto halaman Detail
│   │   ├── FavoriteAdapter.kt         # Daftar destinasi Favorit
│   │   ├── OrderAdapter.kt            # [KERANGKA BARU] Daftar riwayat pesanan tiket & tombol rating
│   │   ├── WisataAdapter.kt           # Daftar destinasi populer (vertikal)
│   │   └── WisataHorizontalAdapter.kt # Daftar rekomendasi wisata (horizontal)
│   │
│   ├── Data/
│   │   ├── local/                     # [BARU] Layer Room Database (SQLite Lokal)
│   │   │   ├── AppDatabase.kt         # [KERANGKA BARU] Konfigurasi database utama
│   │   │   ├── OrderDao.kt            # [KERANGKA BARU] Query transaksi tiket & rating
│   │   │   ├── UserDao.kt             # [KERANGKA BARU] Query login & registrasi akun
│   │   │   └── WisataDao.kt           # [KERANGKA BARU] Query CRUD destinasi wisata (dinamis)
│   │   └── DataDummy.kt               # Data awal bawaan (pre-populate ke Room Database)
│   │
│   ├── Model/
│   │   ├── Order.kt                   # [KERANGKA BARU] Entity tabel pesanan & rating
│   │   ├── User.kt                    # [KERANGKA BARU] Entity tabel user (role: admin / user)
│   │   └── Wisata.kt                  # Model destinasi wisata (Parcelable + Entity Room)
│   │
│   └── UI/
│       ├── admin/                     # [BARU] Khusus halaman kelola data wisata (Admin)
│       │   ├── AdminDashboardActivity.kt # [KERANGKA BARU] Daftar kelola wisata + tombol tambah
│       │   └── FormWisataActivity.kt     # [KERANGKA BARU] Form tambah & edit data wisata
│       │
│       ├── auth/                      # [DIPINDAHKAN] Modul autentikasi & pembuka
│       │   ├── LoginActivity.kt
│       │   ├── OnboardingActivity.kt
│       │   ├── RegistrationActivity.kt
│       │   └── SplashActivity.kt
│       │
│       └── user/                      # [DIPINDAHKAN] Modul utama pengguna
│           ├── AboutActivity.kt
│           ├── BookingActivity.kt
│           ├── DetailActivity.kt
│           ├── FavoriteActivity.kt
│           └── MainActivity.kt
│
└── res/
    ├── drawable/                      # Aset gambar destinasi, ikon, dan background komponen
    ├── layout/                        # Seluruh file XML antarmuka aplikasi
    └── values/                        # colors.xml, strings.xml, themes.xml