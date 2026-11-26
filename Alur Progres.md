# WISATA — Aplikasi Panduan Wisata Lokal (Kotlin / Android Studio)

Proyek Tugas Akhir Mata Kuliah **Mobile Development** (Semester 5). Aplikasi Android berbasis **Kotlin (XML + ViewBinding)** dengan arsitektur data statis lokal (*tanpa backend database*).

---

## 1. Pembagian Peran Tim (3 Orang)
* **Developer 1 (Core, UI Katalog & About):** Struktur proyek, `Model`, `DataDummy`, `MainActivity` (Home, Search, Filter Kategori), `WisataAdapter`, dan `AboutActivity`.
* **Developer 2 (Detail, Bookmark & Implicit Intent):** `DetailActivity`, `FavoriteActivity` (penyimpanan lokal via `SharedPreferences`), serta fitur *Open in Google Maps* dan *Share Location*.
* **Anggota 3 (Presenter):** Pengujian alur aplikasi, penyusunan materi presentasi, dan demonstrasi hasil.

---

## 2. Spesifikasi Teknis & Struktur Direktori
* **Package Name:** `com.example.wisataapp`
* **Tech Stack:** Kotlin, XML Layout (Material Design 3), `ViewBinding`, `RecyclerView`, `Parcelable` (implementasi manual tanpa plugin eksternal agar kompatibel dengan AGP terbaru), `SharedPreferences`.
* **Palet Warna (`res/values/colors.xml`):**
  * Primary Emerald: `#006948` (`@color/emerald_primary`)
  * Accent Emerald: `#00855D` (`@color/emerald_accent`)
  * Container Light: `#C0EDD3` (`@color/emerald_container`)
  * Background Surface: `#F5FBF5` / `#FFFFFF`
  * Star Warning: `#D97706` (`@color/warning_star`)

```text
app/src/main/java/com/example/wisataapp/
├── Model/
│   └── Wisata.kt            # Data class Parcelable (id, nama, lokasi, kategori, hargaTiket, jamBuka, rating, jumlahUlasan, deskripsi, koordinatMaps, gambarResId)
├── Data/
│   └── DataDummy.kt         # Sumber data statis list destinasi wisata
├── Adapter/
│   └── WisataAdapter.kt     # Adapter RecyclerView untuk daftar wisata
└── UI/
    ├── MainActivity.kt      # [SELESAI] Halaman utama, SearchView, dan Chip filter kategori
    ├── DetailActivity.kt    # [TODO - Dev 2] Halaman detail wisata + Intent Maps & Share
    ├── FavoriteActivity.kt  # [TODO - Dev 2] Halaman daftar wisata tersimpan (SharedPreferences)
    └── AboutActivity.kt     # [TODO - Dev 1] Halaman informasi aplikasi & profil anggota kelompok


## 3. Status Progres Saat Ini (Checkpoint Push Awal)

- [x] Setup proyek Android Studio & konfigurasi `viewBinding = true` di `build.gradle.kts`.
- [x] Pembuatan struktur package (`Model`, `Data`, `Adapter`, `UI`) dan pemindahan `MainActivity` ke package `UI`.
- [x] Konfigurasi palet warna Material 3 dari desain UI Stitch ke `colors.xml` dan drawable `bg_badge_rating.xml`.
- [x] Implementasi `Wisata.kt` (`Parcelable`) dan `DataDummy.kt`.
- [x] Implementasi halaman Home (`activity_main.xml`, `item_wisata.xml`, `WisataAdapter.kt`, `MainActivity.kt`) lengkap dengan pencarian (`SearchView`) dan filter kategori (`All`, `Nature`, `Culture`, `Culinary`).
- [ ] Implementasi `DetailActivity.kt` & `activity_detail.xml` (**Target berikutnya**).
- [ ] Implementasi `FavoriteActivity.kt` (`SharedPreferences`) & `AboutActivity.kt`.
- [ ] Penggantian aset gambar dummy (`res/drawable/`) dengan foto asli destinasi wisata.

---

## 4. Arsip Prompt Desain UI (Google Labs Stitch)

Gunakan prompt di bawah ini jika ingin melanjutkan atau menyelaraskan desain UI di **Stitch**:

### Prompt 1 — Home & Detail Screen (Sudah Dibuat)
> "Design a modern Android mobile app UI for a local tourism guide called 'WISATA' using Material Design 3, clean white and emerald green accent color palette. Create two screens side by side:
> 1. Home Screen: Top app bar with title 'Explore Wisata' and a bookmark icon, a rounded search bar below it, horizontal scrollable category filter chips ('All', 'Nature', 'Culture', 'Culinary'), and a vertical list of rounded destination cards. Each card shows a landscape photo, destination title, city location pin, rating badge, and ticket price.
> 2. Detail Screen: Full-width top header image with a floating back button and favorite heart button, destination title, location subtitle, three quick-info badges (Ticket Price, Open Hours, Rating), a 'Description' text section, and two bottom action buttons: 'Open in Maps' (outlined) and 'Share Location' (filled emerald green)."

### Prompt 2 — Saved Bookmarks & About Team Screen (Untuk Tahap Lanjutan)
> "Keep the exact same Material Design 3 style, clean white background, and emerald green accent palette from the previous screens. Add two more screens next to them:
> 1. Saved Bookmarks Screen: Top app bar with back button and title 'Saved Destinations', a vertical list of compact horizontal cards showing saved tourism spots (thumbnail on the left, title, city location, ticket price, and a filled green heart icon on the right to remove from saved), plus a subtle empty state message at the bottom.
> 2. About Team Screen: Top app bar with back button and title 'About App', app logo 'WISATA' with a brief description of the tourism guide app, and a 'Development Team' section showing 3 clean profile cards with name, student ID, and role (UI & Catalog Developer, Detail & Feature Developer, Presenter)."

---

## 5. Instruksi Konteks untuk AI Rekan Tim (Copy-Paste Sebelum Coding)

Saat rekan tim memulai sesi AI untuk melanjutkan `DetailActivity`, `FavoriteActivity`, atau `AboutActivity`, tempelkan instruksi berikut agar kode tetap sinkron dengan proyek ini:

> "Saya sedang melanjutkan proyek Android Kotlin (XML + ViewBinding, tanpa Jetpack Compose, tanpa backend database) dengan package `com.example.wisataapp`. Struktur folder menggunakan huruf kapital: `Model`, `Data`, `Adapter`, dan `UI`. Data antar Activity dikirim menggunakan `Intent` dengan key `"EXTRA_WISATA"` yang membawa objek `com.example.wisataapp.Model.Wisata` (sudah mengimplementasikan `Parcelable` secara manual). Palet warna utama menggunakan `@color/emerald_primary` (`#006948`), `@color/surface_low` (`#EFF5EF`), dan `@color/white`. Tolong buatkan kode yang kompatibel langsung dengan struktur package dan ID komponen yang sudah ada tanpa mengubah `Wisata.kt` atau `MainActivity.kt`."