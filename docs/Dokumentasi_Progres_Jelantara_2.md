# Dokumentasi Progres Jelantara

**Tanggal:** 5 Desember 2026\
**Proyek:** UAS WisataApp -- Jelantara\
**Platform:** Android (Kotlin + XML)\
**Package:** `com.example.wisataapp`\
**Branch:** `main`

## 1. Gambaran Proyek

Jelantara adalah aplikasi panduan wisata lokal Indonesia yang
menyediakan informasi destinasi dan pemesanan tiket wisata.

**Slogan:** "Cerita Indah di Setiap Perjalanan."

Pengembangan mengikuti dokumen `Alur Progres 3.0.md`, yang menjadi acuan
struktur terbaru proyek: SQLite lokal, autentikasi multi-role, serta
alur Booking → Payment → penyimpanan pesanan.

## 2. Pekerjaan yang Sudah Dikerjakan

Bagian ini merangkum pekerjaan yang sudah dibuat atau diubah berdasarkan
progres pengembangan dan daftar perubahan Git. Fitur tetap perlu diuji
sebelum dinyatakan sepenuhnya selesai.

### A. Halaman Admin

-   **Dashboard Admin**
    -   Menampilkan ringkasan jumlah wisata, pesanan, dan pengguna.
    -   Menampilkan aktivitas terbaru.
    -   Menyediakan navigasi ke Kelola Wisata, Pesanan, Data Pengguna,
        dan Profil Admin.
-   **Kelola Wisata**
    -   Menampilkan daftar destinasi dari `WisataDao`.
    -   Menampilkan gambar, nama, lokasi, kategori, dan harga.
    -   Pencarian berdasarkan nama atau lokasi.
    -   Filter kategori Semua, Nature, Culture, dan Adventure.
    -   Tombol untuk menambah, mengedit, dan menghapus destinasi.
    -   Dialog konfirmasi sebelum menghapus data.
-   **Halaman Admin lainnya**
    -   Halaman Kelola Pesanan.
    -   Halaman Data Pengguna.
    -   Halaman Profil Admin.
    -   Form Tambah/Edit Wisata.

File Kotlin terkait: - `UI/admin/AdminDashboardActivity.kt` -
`UI/admin/AdminManageWisataActivity.kt` -
`UI/admin/AdminOrdersActivity.kt` - `UI/admin/AdminUsersActivity.kt` -
`UI/admin/AdminProfileActivity.kt` - `UI/admin/FormWisataActivity.kt`

### B. Perbaikan Error Kelola Wisata

Halaman Kelola Wisata sebelumnya menutup aplikasi ketika dibuka. Logcat
menunjukkan:

``` text
IllegalArgumentException: Cannot format given Object as a Number
AdminManageWisataActivity.buatKartuWisata()
```

Penyebabnya adalah nilai `hargaTiket` tidak selalu dapat langsung
diproses sebagai angka oleh `NumberFormat`.

Perbaikan: - Menambahkan fungsi `formatHarga(harga: Any?)`. - Menangani
nilai harga bertipe `Number` maupun `String`. - Menampilkan harga dalam
format Rupiah. - Menampilkan teks "Harga belum tersedia" jika nilai
tidak valid.

**Hasil:** Pengguna sudah mengonfirmasi bahwa halaman Kelola Wisata
kembali dapat dibuka dengan aman.

### C. Halaman Pengguna

File yang telah dibuat atau dikembangkan:

-   `UI/user/BookingActivity.kt`
-   `UI/user/PaymentActivity.kt`
-   `UI/user/ETicketActivity.kt`
-   `UI/user/PaymentFailedActivity.kt`
-   `UI/user/MyOrdersActivity.kt`
-   `UI/user/ProfileActivity.kt`
-   `UI/user/AboutActivity.kt`
-   `UI/user/MainActivity.kt`

Pekerjaan mencakup pengembangan halaman Booking dan Payment, tampilan
E-Ticket dan Payment Failed, halaman My Orders dan Profile, serta
pembaruan navigasi pengguna.

### D. Database dan Adapter

File yang ikut mengalami perubahan:

-   `Data/local/AppDatabase.kt`
-   `Adapter/OrderAdapter.kt`

Perubahan pada bagian ini perlu diperiksa bersama struktur tabel dan DAO
yang sudah menjadi acuan proyek. Pastikan perubahan database tetap
kompatibel dengan data wisata, pengguna, dan pesanan.

### E. Layout dan Drawable

Layout XML yang dibuat atau diperbarui:

-   `activity_about.xml`
-   `activity_admin_dashboard.xml`
-   `activity_admin_manage_wisata.xml`
-   `activity_admin_orders.xml`
-   `activity_admin_profile.xml`
-   `activity_admin_users.xml`
-   `activity_e_ticket.xml`
-   `activity_form_wisata.xml`
-   `activity_my_orders.xml`
-   `activity_payment.xml`
-   `activity_payment_failed.xml`
-   `activity_profile.xml`
-   `dialog_confirm_delete.xml`
-   `item_order.xml`

Drawable yang dibuat atau diperbarui:

-   `bg_dialog_delete.xml`
-   `bg_payment_option.xml`
-   `bg_status_active.xml`
-   `bg_status_done.xml`
-   `bg_tab_selected.xml`
-   `bg_tab_unselected.xml`
-   `ic_arrow_back.xml`
-   `ic_profile.xml`

`AndroidManifest.xml` juga mengalami perubahan untuk pendaftaran
Activity.

## 3. Pekerjaan yang Belum Selesai atau Perlu Diuji

Status berikut berarti belum ada konfirmasi pengujian akhir, bukan
berarti seluruh fiturnya belum dibuat.

### A. Admin

-   [ ] Uji tambah wisata dan pastikan data masuk ke SQLite.
-   [ ] Uji edit wisata dan pastikan perubahan tersimpan.
-   [ ] Uji hapus wisata dan pastikan data terhapus.
-   [ ] Uji pencarian dan semua filter kategori.
-   [ ] Uji halaman Kelola Pesanan.
-   [ ] Uji halaman Data Pengguna.
-   [ ] Uji halaman Profil Admin.
-   [ ] Pastikan Dashboard menampilkan jumlah dan aktivitas sesuai
    database.

### B. Pengguna

-   [ ] Uji alur Detail → Booking → Payment.
-   [ ] Pastikan pesanan tersimpan ke SQLite.
-   [ ] Uji tampilan E-Ticket setelah proses pembayaran sesuai alur
    aplikasi.
-   [ ] Uji halaman Payment Failed.
-   [ ] Uji My Orders dan filter status pesanan.
-   [ ] Uji Profile, About, dan navigasi bawah.
-   [ ] Pastikan pengguna hanya melihat pesanan miliknya sendiri.

### C. Integrasi dan Pengujian Aplikasi

-   [ ] Uji login sebagai pengguna dan admin.
-   [ ] Pastikan masing-masing role diarahkan ke halaman yang benar.
-   [ ] Pastikan logout mengakhiri sesi.
-   [ ] Pastikan semua Activity terdaftar di `AndroidManifest.xml`.
-   [ ] Pastikan semua layout dan drawable tersedia.
-   [ ] Pastikan aplikasi tidak force close saat berpindah halaman.
-   [ ] Build project dan uji aplikasi dari awal sampai akhir.
-   [ ] Pastikan data tetap tersimpan setelah aplikasi ditutup dan
    dibuka kembali.

**Pembayaran:** Tampilan dan pemilihan metode pembayaran tidak berarti
payment gateway sungguhan sudah terintegrasi. Transaksi QRIS, bank, atau
e-wallet sungguhan masih perlu integrasi penyedia pembayaran jika memang
menjadi kebutuhan proyek.

## 4. Ringkasan Status

  -----------------------------------------------------------------------
  Bagian                              Progres
  ----------------------------------- -----------------------------------
  Dashboard Admin                     Sudah dibuat/dikembangkan; perlu
                                      uji semua tombol dan data

  Kelola Wisata                       Sudah dibuat; error format harga
                                      sudah diperbaiki

  Form Tambah/Edit Wisata             File tersedia; perlu uji simpan dan
                                      ubah data

  Kelola Pesanan Admin                File tersedia; perlu uji data dan
                                      tampilan

  Data Pengguna Admin                 File tersedia; perlu uji

  Profil Admin                        File tersedia; perlu uji

  Booking dan Payment                 Sudah dikembangkan; perlu uji alur
                                      lengkap

  E-Ticket dan Payment Failed         File tersedia; perlu uji alur

  My Orders dan Profile Pengguna      File tersedia/dikembangkan; perlu
                                      uji

  Database dan Adapter                Mengalami perubahan; perlu cek
                                      kompatibilitas

  Integrasi payment gateway sungguhan Belum dikonfirmasi

  Pengujian akhir seluruh aplikasi    Belum dikonfirmasi selesai
  -----------------------------------------------------------------------


