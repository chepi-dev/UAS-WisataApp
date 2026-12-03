# Dokumentasi Progres Pengembangan Aplikasi Jelantara

## 1. Informasi Proyek

  Keterangan                     Detail
  ------------------------------ --------------------------------------------------------
  Nama aplikasi                  Jelantara
  Tema                           Panduan dan pemesanan tiket destinasi wisata Indonesia
  Platform                       Android
  Bahasa pemrograman             Kotlin
  Tampilan antarmuka             XML
  Penyimpanan status sederhana   SharedPreferences
  Branch Git                     `main`

## 2. Ringkasan Pekerjaan

Pengembangan yang telah dilakukan mencakup halaman awal aplikasi,
autentikasi pengguna, tampilan beranda dan detail wisata, fitur favorit,
serta pemesanan tiket. Selain itu, ditambahkan aset gambar, ikon,
adapter, dan komponen tampilan pendukung.

## 3. Rincian Pekerjaan

### 3.1 Splash Screen

-   Membuat `SplashActivity` sebagai halaman pembuka aplikasi.
-   Menambahkan layout Splash Screen melalui `activity_splash.xml`.
-   Menambahkan elemen visual pendukung seperti latar belakang, logo,
    label, dan dekorasi.
-   Menyiapkan alur pemeriksaan status onboarding dan status masuk
    sebelum mengarahkan pengguna ke halaman berikutnya.

### 3.2 Onboarding

-   Membuat `OnboardingActivity` sebagai halaman pengenalan aplikasi.
-   Membuat tampilan onboarding dalam tiga slide:
    1.  **Jelajahi Destinasi Menarik** --- menampilkan Gunung Bromo.
    2.  **Temukan Keindahan Budaya** --- menampilkan Candi Prambanan.
    3.  **Pesan Tiket dengan Mudah** --- menampilkan Pantai Kelingking.
-   Menambahkan tombol **Selanjutnya** untuk berpindah antar-slide.
-   Menambahkan tombol **Lewati** untuk melewati pengenalan aplikasi.
-   Menambahkan indikator untuk menunjukkan slide yang sedang aktif.
-   Menambahkan animasi perpindahan slide.
-   Mengubah teks tombol pada slide terakhir menjadi **Mulai Jelajah**.
-   Menyimpan status onboarding selesai menggunakan `SharedPreferences`.

### 3.3 Login dan Registrasi

-   Membuat atau memperbarui tampilan halaman Login.
-   Menambahkan kolom input email dan kata sandi.
-   Menambahkan tombol Login dan masuk sebagai tamu.
-   Menambahkan navigasi dari Login ke halaman Registrasi.
-   Membuat atau memperbarui tampilan halaman Registrasi.
-   Menambahkan kolom nama, email, kata sandi, dan konfirmasi kata
    sandi.
-   Menambahkan validasi input dasar pada proses Login dan Registrasi.
-   Menyimpan status masuk sederhana menggunakan `SharedPreferences`.

**Catatan:** Implementasi Login dan Registrasi yang disiapkan merupakan
simulasi/demo. Belum menggunakan layanan autentikasi server atau
penyimpanan akun pada database.

### 3.4 Beranda

-   Memperbarui layout halaman Beranda pada `activity_main.xml`.
-   Menyusun bagian pengenalan atau banner destinasi wisata.
-   Menyediakan area pencarian dan kategori wisata pada tampilan
    Beranda.
-   Menyusun bagian rekomendasi destinasi wisata.
-   Menambahkan atau memperbarui komponen tampilan untuk menampilkan
    daftar wisata secara horizontal melalui `WisataHorizontalAdapter`.

### 3.5 Detail Destinasi Wisata

-   Memperbarui tampilan halaman Detail Wisata pada
    `activity_detail.xml`.
-   Menambahkan dukungan tampilan beberapa gambar destinasi dalam bentuk
    slide/galeri.
-   Membuat `DetailImageAdapter` untuk mengatur gambar-gambar pada
    galeri detail wisata.
-   Menambahkan tombol kembali.
-   Menambahkan tombol untuk membagikan informasi atau lokasi wisata.
-   Menambahkan tombol favorit pada halaman Detail Wisata.

### 3.6 Favorit

-   Membuat atau memperbarui `FavoriteActivity` dan tampilan item
    favorit.
-   Membuat `FavoriteAdapter` untuk menampilkan daftar destinasi yang
    ditandai sebagai favorit.
-   Menambahkan drawable pendukung untuk kartu favorit, ikon hati, dan
    informasi pada halaman Favorit.

### 3.7 Pemesanan Tiket

-   Membuat `BookingActivity` sebagai halaman pemesanan tiket.
-   Membuat layout halaman pemesanan melalui `activity_booking.xml`.
-   Menyiapkan tampilan dan komponen yang diperlukan dalam alur
    pemesanan destinasi wisata.

### 3.8 Aset Gambar dan Tampilan

Menambahkan atau memperbarui aset gambar destinasi berikut: - Gunung
Bromo. - Kawah Ijen. - Pantai Kelingking. - Candi Prambanan. - Pura Ulun
Danu. - Tegalalang.

Beberapa destinasi juga dilengkapi gambar tambahan untuk kebutuhan
galeri detail.

Aset antarmuka lain yang ditambahkan atau diperbarui meliputi: -
Background Splash Screen. - Background dan indikator Onboarding. -
Background kategori dan pencarian. - Background kartu Favorit. -
Background tombol dan input Login/Registrasi. - Ikon logo Splash Screen
dan ikon aplikasi (launcher).

### 3.9 Konfigurasi Aplikasi

-   Memperbarui `AndroidManifest.xml` untuk menyesuaikan deklarasi
    Activity dan konfigurasi aplikasi.
-   Memperbarui `strings.xml`, termasuk identitas/nama aplikasi.
-   Memperbarui aset launcher icon untuk tampilan ikon aplikasi pada
    perangkat.

## 4. Teknologi dan Komponen

  -----------------------------------------------------------------------
  Teknologi/Komponen                  Penggunaan
  ----------------------------------- -----------------------------------
  Kotlin                              Menulis logika aplikasi dan
                                      pengelolaan Activity

  XML                                 Membuat layout dan komponen
                                      antarmuka

  `Intent`                            Navigasi antarhalaman/Activity

  `findViewById()`                    Menghubungkan komponen pada XML
                                      dengan kode Kotlin

  `SharedPreferences`                 Menyimpan status onboarding dan
                                      status masuk sederhana

  RecyclerView Adapter                Mengatur tampilan daftar atau
                                      kumpulan gambar

  Drawable                            Menyimpan ikon, gambar, dan
                                      background antarmuka

  AndroidManifest.xml                 Mendaftarkan Activity dan
                                      konfigurasi aplikasi
  -----------------------------------------------------------------------

## 5. Alur Aplikasi

Alur awal aplikasi yang disiapkan:

1.  Aplikasi dibuka dan menampilkan Splash Screen.
2.  Jika onboarding belum selesai, pengguna diarahkan ke Onboarding.
3.  Jika onboarding sudah selesai tetapi belum masuk, pengguna diarahkan
    ke Login.
4.  Pengguna dapat melakukan Login demo atau masuk sebagai tamu.
5.  Setelah masuk, pengguna diarahkan ke Beranda.
6.  Pengguna dapat melihat daftar destinasi dan membuka halaman Detail
    Wisata.
7.  Dari Detail Wisata, pengguna dapat melihat galeri gambar, membagikan
    informasi/lokasi, menandai favorit, dan melanjutkan ke pemesanan
    tiket sesuai fitur yang tersedia.

## 6. File dan Komponen Utama yang Ditambahkan atau Diperbarui

### Kotlin

-   `Adapter/DetailImageAdapter.kt`
-   `Adapter/FavoriteAdapter.kt`
-   `Adapter/WisataHorizontalAdapter.kt`
-   `UI/BookingActivity.kt`
-   `UI/OnboardingActivity.kt`
-   `UI/SplashActivity.kt`
-   Pembaruan pada `LoginActivity.kt` dan `RegistrationActivity.kt`

### Layout XML

-   `activity_booking.xml`
-   `activity_onboarding.xml`
-   `activity_splash.xml`
-   `item_detail_image.xml`
-   `item_favorite.xml`
-   `item_wisata_horizontal.xml`
-   Pembaruan pada `activity_detail.xml`, `activity_main.xml`,
    `activity_login.xml`, dan `activity_registration.xml`

### Resource dan konfigurasi

-   Drawable untuk Splash Screen, Onboarding, Favorit, pencarian,
    kategori, dan autentikasi.
-   Gambar destinasi wisata beserta gambar galeri.
-   Ikon aplikasi dan konfigurasi launcher.
-   `AndroidManifest.xml`
-   `strings.xml`

## 7. Status GitHub

Seluruh perubahan yang dirangkum dalam dokumen ini telah di-commit pada
branch `main`.
