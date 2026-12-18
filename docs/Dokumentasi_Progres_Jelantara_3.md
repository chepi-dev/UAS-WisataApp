# Dokumentasi Progres Pengembangan Jelantara

**Tanggal:** 18 Desember 2026\
**Proyek:** Jelantara -- Aplikasi Wisata Android\
**Package:** `com.example.wisataapp`\
**Branch:** `main`\
**Commit terbaru:** `a160708`\
**Pesan commit:** `Memperbarui fitur dan tampilan aplikasi Jelantara`

------------------------------------------------------------------------

## 1. Ringkasan Pekerjaan

Pada pembaruan ini, saya melakukan pengembangan dan penyesuaian pada
beberapa bagian aplikasi Jelantara, meliputi:

-   Tampilan dan alur halaman pengguna.
-   Halaman dan fitur pengelolaan admin.
-   Proses login serta alur autentikasi.
-   Penambahan halaman lupa kata sandi dan reset kata sandi.
-   Penambahan halaman pemilihan lokasi melalui peta.
-   Pengelolaan gambar wisata.
-   Penyesuaian model data, database lokal, dan DAO.
-   Penyesuaian tampilan XML, aset gambar, serta konfigurasi aplikasi.

Perubahan dilakukan pada 67 file di dalam folder `app/`, dengan total
3.149 penambahan baris dan 1.055 penghapusan baris menurut hasil commit
Git.

## 2. Perubahan Berdasarkan Bagian

### A. Pengelolaan Gambar Wisata

Ditambahkan helper:

-   `Helper/WisataImageHelper.kt`

Helper ini menjadi bagian dari penyesuaian pengelolaan gambar wisata.
Perubahan terkait gambar juga dilakukan pada:

-   `Adapter/DetailImageAdapter.kt`
-   `UI/admin/AdminManageWisataActivity.kt`
-   `UI/admin/FormWisataActivity.kt`
-   `UI/user/DetailActivity.kt`
-   `Model/Wisata.kt`
-   `Data/local/WisataDao.kt`

Bagian ini berkaitan dengan pemuatan dan pengelolaan gambar wisata,
termasuk gambar pada daftar dan halaman detail.

### B. Fitur Admin

Bagian admin yang diperbarui:

-   `AdminDashboardActivity.kt`
-   `AdminManageWisataActivity.kt`
-   `AdminOrdersActivity.kt`
-   `AdminProfileActivity.kt`
-   `FormWisataActivity.kt`

Halaman yang ikut disesuaikan:

-   `activity_admin_dashboard.xml`
-   `activity_admin_manage_wisata.xml`
-   `activity_admin_orders.xml`
-   `activity_admin_profile.xml`
-   `activity_admin_users.xml`
-   `activity_form_wisata.xml`

Perubahan mencakup penyesuaian tampilan dan kode pada dashboard,
pengelolaan data wisata, pesanan, profil admin, dan formulir wisata.

### C. Pemilihan Lokasi pada Peta

Ditambahkan:

-   `UI/admin/MapPickerActivity.kt`
-   `res/layout/activity_map_picker.xml`

Fitur ini menambahkan halaman khusus untuk proses pemilihan lokasi
melalui peta. Integrasinya juga perlu diperhatikan pada
`AndroidManifest.xml` dan formulir wisata.

### D. Login dan Autentikasi

Ditambahkan halaman:

-   `UI/auth/ForgotPasswordActivity.kt`
-   `UI/auth/ResetPasswordActivity.kt`
-   `res/layout/activity_forgot_password.xml`
-   `res/layout/activity_reset_password.xml`

File autentikasi yang diperbarui:

-   `LoginActivity.kt`
-   `OnboardingActivity.kt`
-   `SplashActivity.kt`
-   `Data/SessionManager.kt`

Perubahan ini mencakup penyesuaian alur autentikasi dan penambahan
halaman lupa kata sandi serta reset kata sandi. Mohon cek implementasi
langsung di kode sebelum menganggap seluruh proses pemulihan kata sandi
sudah terhubung ke layanan eksternal.

### E. Database dan Model Data

File database dan DAO yang diperbarui:

-   `Data/local/AppDatabase.kt`
-   `Data/local/OrderDao.kt`
-   `Data/local/UserDao.kt`
-   `Data/local/WisataDao.kt`

Model yang diperbarui:

-   `Model/Order.kt`
-   `Model/Wisata.kt`

Penyesuaian dilakukan pada struktur dan pengelolaan data wisata,
pengguna, serta pesanan agar sesuai dengan perubahan fitur aplikasi.

### F. Halaman dan Alur Pengguna

File Activity yang diperbarui:

-   `BookingActivity.kt`
-   `DetailActivity.kt`
-   `ETicketActivity.kt`
-   `FavoriteActivity.kt`
-   `MainActivity.kt`
-   `PaymentActivity.kt`
-   `ProfileActivity.kt`

Adapter yang diperbarui:

-   `FavoriteAdapter.kt`
-   `OrderAdapter.kt`
-   `WisataAdapter.kt`
-   `WisataHorizontalAdapter.kt`
-   `DetailImageAdapter.kt`

Perubahan menyentuh halaman beranda, detail wisata, favorit, pemesanan,
pembayaran, e-ticket, profil, serta tampilan daftar wisata dan pesanan.

### G. Tampilan dan Aset

Sejumlah layout XML diperbarui, antara lain:

-   `activity_about.xml`
-   `activity_booking.xml`
-   `activity_detail.xml`
-   `activity_e_ticket.xml`
-   `activity_favorite.xml`
-   `activity_login.xml`
-   `activity_main.xml`
-   `activity_my_orders.xml`
-   `activity_onboarding.xml`
-   `activity_payment.xml`
-   `activity_profile.xml`
-   Layout halaman admin, formulir wisata, dan autentikasi.

Aset gambar baru yang ditambahkan:

-   `add.jpg`
-   `dashboard.jpg`
-   `destinasi.jpg`
-   `favorite.jpg`
-   `home.jpg`
-   `kalender.jpg`
-   `pengguna.jpg`
-   `pesanan.jpg`
-   `pesanan_nav.jpg`
-   `profil.jpg`
-   `remove.jpg`
-   `wisata.jpg`

Juga ditambahkan drawable `bg_circle_soft.xml`.

### H. Konfigurasi Aplikasi

File konfigurasi yang diperbarui:

-   `app/build.gradle.kts`
-   `app/src/main/AndroidManifest.xml`

Manifest perlu diperiksa ketika mengintegrasikan Activity baru, terutama
`MapPickerActivity`, `ForgotPasswordActivity`, dan
`ResetPasswordActivity`.

------------------------------------------------------------------------

## 3. Gambaran Struktur Data dan Alur Aplikasi

Proyek Jelantara menggunakan database SQLite lokal melalui lapisan
database dan DAO. Bagian yang diperbarui pada commit ini mencakup
`AppDatabase`, `WisataDao`, `UserDao`, dan `OrderDao`.

Alur utama aplikasi yang perlu tetap diperhatikan saat melanjutkan
pengembangan:

1.  Pengguna membuka aplikasi melalui Splash dan onboarding sesuai
    status pengguna.
2.  Pengguna masuk, mendaftar, atau menggunakan akses tamu sesuai alur
    yang tersedia.
3.  Pengguna menjelajahi wisata, melihat detail, dan menyimpan favorit.
4.  Pengguna melakukan pemesanan melalui halaman booking.
5.  Pengguna melanjutkan ke pembayaran simulasi dan melihat e-ticket
    atau riwayat pesanan.
6.  Admin mengelola data wisata, pesanan, pengguna, dan profil melalui
    halaman admin.

**Catatan:** Pembayaran pada aplikasi merupakan simulasi lokal, bukan
transaksi melalui payment gateway sungguhan. Data aplikasi disimpan
secara lokal pada perangkat dan belum berarti tersinkron ke
server/cloud.

## 4. File yang Perlu Diperhatikan Saat Melanjutkan

Jika teman ingin melanjutkan pengembangan, bagian yang saling berkaitan
dan sebaiknya diperiksa bersama adalah:

  -----------------------------------------------------------------------
  Bagian                              File utama
  ----------------------------------- -----------------------------------
  Gambar wisata                       `WisataImageHelper.kt`,
                                      `Wisata.kt`, `WisataDao.kt`,
                                      `DetailImageAdapter.kt`

  Form wisata dan peta                `FormWisataActivity.kt`,
                                      `MapPickerActivity.kt`,
                                      `activity_map_picker.xml`

  Lupa/reset kata sandi               `ForgotPasswordActivity.kt`,
                                      `ResetPasswordActivity.kt`, layout
                                      terkait, `AndroidManifest.xml`

  Database                            `AppDatabase.kt`, `WisataDao.kt`,
                                      `UserDao.kt`, `OrderDao.kt`

  Pesanan dan pembayaran              `BookingActivity.kt`,
                                      `PaymentActivity.kt`,
                                      `ETicketActivity.kt`, `Order.kt`,
                                      `OrderDao.kt`

  Beranda dan detail                  `MainActivity.kt`,
                                      `DetailActivity.kt`, adapter wisata
  -----------------------------------------------------------------------

## 5. Status Git

Perubahan di atas sudah dibuat dalam commit lokal:

``` text
a160708 Memperbarui fitur dan tampilan aplikasi Jelantara
```

Commit dibuat pada branch `main`. Pada saat dokumentasi ini disusun,
perintah `git push origin main` **belum dijalankan**, sehingga commit
tersebut masih perlu dikirim ke repository GitHub.

Perintah untuk mengirim commit:

``` bash
git push origin main
```

Setelah push, periksa status dengan:

``` bash
git status
```

## 6. Catatan untuk Teman yang Melanjutkan

Sebelum mengubah kode, disarankan untuk:

1.  Mengambil perubahan terbaru dari branch `main` setelah commit
    tersedia di GitHub.
2.  Membaca file progres/dokumentasi proyek yang sudah ada agar
    perubahan tidak bertentangan dengan struktur terbaru.
3.  Memeriksa implementasi langsung pada Activity, DAO, dan layout yang
    berkaitan sebelum menambah fitur.
4.  Menjalankan pemeriksaan/build aplikasi setelah integrasi untuk
    memastikan tidak ada error akibat perubahan.
5.  Memastikan halaman baru sudah terdaftar di `AndroidManifest.xml` dan
    seluruh navigasinya sudah terhubung.

Dokumen ini merangkum file dan area yang berubah pada commit `a160708`.
Rincian perilaku setiap fitur tetap perlu dicocokkan dengan implementasi
kode terbaru sebelum dianggap selesai sepenuhnya.
