# QA Technical Test - Venue Booking Automation

**Author:** Mafasyafa Annisa Zukhruff  
**Tech Stack:** Katalon Studio (Groovy) | Data-Driven Testing | Generic Object Repository  

Project ini adalah kerangka kerja automation testing berbasis **Data-Driven Testing (DDT)** dengan arsitektur **Generic Object Repository**. Pendekatan ini digunakan untuk meminimalkan redundansi kode dan mempermudah *maintenance* script apabila terjadi perubahan UI di masa mendatang.

---

## Assumptions

Mengingat sifat dari studi kasus yang diberikan, project ini dibangun dengan beberapa asumsi teknis:

- Studi kasus tidak menyediakan akses ke aplikasi, API, maupun database yang sebenarnya.
- Locator pada Object Repository menggunakan *generic* dan *parameterized* XPath sebagai *placeholder*.
- Struktur tabel `booking` dan `schedule` dibuat berdasarkan informasi yang tersedia pada studi kasus.
- Script automation disusun sebagai *proof of concept* dan memerlukan penyesuaian ketika *environment* aplikasi telah tersedia.

---

## 📂 Struktur Project

Struktur direktori disusun secara ringkas dan terfokus pada skalabilitas:

- **`Data Files/Venue_Booking/`**  
  Menyimpan data uji internal (format `.dat`). Data seperti `VenueID`, tanggal, atau ekspektasi harga dikelola langsung melalui UI Katalon Studio.
- **`Object Repository/General/`**  
  Berisi *generic locator* dengan XPath dinamis (contoh: `//input[@name='${field}']`). Hal ini membuat satu object bisa digunakan kembali di berbagai halaman.
- **`Test Cases/` & `Scripts/`**  
  Memuat 12 skenario pengujian yang terbagi dalam kategori: Booking, Validation, Database, dan Concurrency.
- **`Test Suites/`**  
  Suite untuk menjalankan test case secara *batch* sesuai kategorinya.
- **`Keywords/com/booking/`**  
  Fungsi *custom* pendukung yang ditulis dengan Groovy:
  - `AuthHelper`: Eksekusi tahapan login.
  - `DBHelper`: Setup koneksi JDBC dan eksekusi instruksi SQL.
  - `LogHelper`: Custom logger untuk menangkap hasil uji *concurrency*.

---

## 🚀 Panduan Eksekusi

Meskipun aplikasi asli tidak tersedia, skrip dapat dijalankan menggunakan simulasi atau setelah *environment* disiapkan:

1. Pastikan Katalon Studio telah terinstall. 
2. Khusus pengujian *database* (TC-007 s/d TC-010), sesuaikan kredensial koneksi di `Keywords/com/booking/database/DBHelper.groovy`.
3. Buka tab **Data Files** jika ingin melakukan penyesuaian parameter *test data*.
4. Eksekusi dilakukan melalui folder `Test Suites/`. Buka file suite, klik tombol **Run**, lalu pilih *browser*.
   > *Catatan: `TS_Concurrency` dirancang untuk berjalan paralel menggunakan Test Suite Collection.*
5. Laporan hasil eksekusi akan di-generate secara otomatis di folder `Reports/`.

---

## 📊 Skenario Pengujian

| Kategori | Skenario Validasi | Tujuan |
|---|---|---|
| **Booking** | TC-001, TC-004, TC-005 | Memastikan *user* sukses mem-*booking* slot yang tersedia, baik pada tanggal/waktu yang berbeda maupun pada *venue* yang berbeda. |
| **Validation** | TC-002, TC-003, TC-006 | Memvalidasi akurasi perhitungan total harga, serta memastikan sistem menolak booking pada slot yang telah digunakan sebelumnya. |
| **Database** | TC-007, TC-008, TC-009, TC-010 | Menguji berjalannya *constraint* DB, integritas input data, dan sinkronisasi waktu serta harga terhadap *master schedule*. |
| **Concurrency** | TC-011, TC-012 | Menguji *race-condition*. Jika ada 2 *user* mem-*booking* slot yang sama secara bersamaan, hanya 1 transaksi yang tersimpan. |

---

## Automation Coverage

- **Total Test Scenario :** 12
- **Total Test Case :** 12
- **Automation Coverage :** 100%

---

## Konvensi Kode

- Deklarasi `import` wajib diletakkan di baris paling atas.
- Setiap file *script* memiliki komentar *header* (*Author*, *Description*, *Note*) untuk menjaga kejelasan konteks pengujian.
- Pemanggilan fungsi *keyword* menggunakan standar Katalon: `CustomKeywords.'package.ClassName.methodName'()`.
