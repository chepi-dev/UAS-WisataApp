# Dokumentasi Revisi Aplikasi Jelantara

**Tanggal:** 18 Desember 2026  
**Proyek:** Jelantara — Aplikasi Wisata Android  
**Package:** `com.example.wisataapp`  
**Branch:** `main`  

---

## 1. Ringkasan Revisi

Dokumen ini merangkum empat perubahan utama yang telah dilakukan pada aplikasi Jelantara:

1. **Fitur Lihat Tiket Permanen** — E-Ticket kini dibaca langsung dari database SQLite sehingga tetap dapat dibuka kembali melalui halaman *Pesanan Saya* meskipun pengguna sudah menutup aplikasi.
2. **Peningkatan Tampilan Detail & Rating** — Penambahan kartu ringkasan rating (`RatingBar`, skor besar, dan jumlah ulasan) serta perbaikan hierarki visual pada halaman detail wisata.
3. **Pemilihan Lokasi Menggunakan Peta (Mengganti GPS)** — Pencarian rekomendasi wisata di halaman utama kini menggunakan `MapPickerActivity` (OpenStreetMap) dan `Geocoder` untuk memfilter destinasi berdasarkan provinsi/kota pilihan pengguna.
4. **Pembaruan Halaman Pembayaran** — Menyediakan metode **QRIS statis** (dengan gambar kode QRIS Jelantara) dan **Transfer Bank BCA** (1 nomor rekening statis dengan fitur salin nomor rekening).

---

## 2. Daftar File yang Diubah & Ditambahkan

| No | File | Jenis Perubahan | Keterangan |
| :-: | :--- | :--- | :--- |
| 1 | `Data/local/OrderDao.kt` | Diubah | Menambahkan fungsi `getOrderByBookingCode(bookingCode: String): Order?` untuk mengambil data 1 tiket langsung dari SQLite. |
| 2 | `UI/user/ETicketActivity.kt` | Diubah | Membaca data tiket dari SQLite berdasarkan `EXTRA_KODE_BOOKING` dan menyesuaikan aksi tombol kembali saat dibuka dari riwayat pesanan. |
| 3 | `UI/user/MyOrdersActivity.kt` | Diubah | Menambahkan tombol **"Lihat E-Ticket"** (`setNeutralButton`) pada dialog detail pesanan untuk membuka `ETicketActivity`. |
| 4 | `res/layout/activity_detail.xml` | Diubah | Memperbarui *elevation*, merapikan kartu informasi/deskripsi, dan menambahkan kartu ringkasan rating (`rb_detail_rating`, `tv_detail_rating_big`, `tv_detail_ulasan_count`). |
| 5 | `UI/user/DetailActivity.kt` | Diubah | Mengisi data rating dan jumlah ulasan ke kartu ringkasan rating pada fungsi `tampilkanInformasi()`. |
| 6 | `UI/user/MainActivity.kt` | Diubah | Mengganti deteksi GPS (`LocationManager`) dengan `ActivityResultLauncher` menuju `MapPickerActivity` dan memfilter daftar rekomendasi berdasarkan hasil `Geocoder` (provinsi/kota). |
| 7 | `res/layout/activity_payment.xml` | Diubah | Menghapus opsi E-Wallet, menambahkan panel **QRIS statis** dan panel **Transfer Bank BCA** (`1234567890`) beserta tombol salin nomor rekening. |
| 8 | `UI/user/PaymentActivity.kt` | Diubah | Mengatur visibilitas panel metode pembayaran (QRIS / BCA), menambahkan fungsi salin nomor rekening via `ClipboardManager`, dan menyimpan metode bayar ke SQLite. |
| 9 | `res/drawable/qris_statis.jpeg` | Ditambahkan | Aset gambar kode QRIS statis Jelantara untuk ditampilkan pada halaman pembayaran. |

---

## 3. Cara Push Perubahan ke GitHub

Jalankan perintah berikut di terminal (di dalam folder root proyek Android Studio Anda):

### Langkah 1: Cek Status Perubahan
```bash
git status
```

### Langkah 2: Tambahkan Semua File yang Diubah
```bash
git add .
```

### Langkah 3: Buat Commit Baru
```bash
git commit -m "Revisi lihat tiket, tampilan detail & rating, map picker user, dan pembayaran QRIS/BCA"
```

### Langkah 4: Kirim (Push) ke GitHub
```bash
git push origin main
```

### Catatan Tambahan
Jika saat `git push` muncul pesan penolakan karena ada perubahan baru di remote repository, tarik perubahan terbaru terlebih dahulu lalu *push* ulang:
```bash
git pull origin main --rebase
git push origin main
```