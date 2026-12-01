# Smart Governance – Aplikasi Pelaporan Kerusakan Fasilitas Umum Kampus

Project Kuis 2 mata kuliah **Pemrograman Berorientasi Objek (PBO)**
Program Studi S1 Sistem Informasi, Universitas Lampung.

Aplikasi desktop berbasis **Java + JavaFX** untuk melaporkan kerusakan fasilitas di lingkungan kampus (lampu mati, kursi/meja rusak, dan sebagainya). Project ini merupakan pengembangan dari program console sebelumnya yang diubah menjadi aplikasi GUI.

- **Nama: Ricky Darmawan** 
- **NPM: 2517052015** 

## Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa | Java |
| GUI | JavaFX |
| Build tool | Maven |
| IDE | Apache NetBeans |

## Fitur

Aplikasi memiliki dua tab:

**Tab Pelapor**
- Formulir pelaporan: nama pelapor, lokasi, jenis fasilitas, deskripsi kerusakan.
- Validasi kolom kosong dan validasi nama (hanya huruf dan spasi) dengan Alert.
- ID laporan dibuat otomatis (1, 2, 3, ...).
- Formulir dikosongkan setelah laporan berhasil dikirim.

**Tab Pengelola**
- Menampilkan daftar semua laporan yang masuk.
- Pengelola dapat mengubah status laporan: Menunggu, Diproses, Selesai.
- Alert muncul jika laporan atau status belum dipilih.

## Penerapan Konsep PBO

- **Class & Object:** `Laporan`, `LaporanFasilitas`; objek dibuat saat laporan dikirim.
- **Inheritance:** `LaporanFasilitas extends Laporan`.
- **Constructor:** subclass memanggil `super(...)` untuk meneruskan data ke superclass.
- **Encapsulation:** atribut `private` diakses lewat getter dan setter.
- **Event Handling:** `setOnAction` pada tombol Tambah Laporan dan Update Status.

## Struktur Project

```text
PelaporanKerusakan
├── src/main/java
│   ├── module-info.java
│   └── com/mycompany/pelaporankerusakan
│       ├── App.java              # aplikasi JavaFX (GUI)
│       ├── Main.java             # program console awal
│       ├── Laporan.java          # superclass
│       └── LaporanFasilitas.java # subclass
├── pom.xml
└── nbactions.xml
```

## Cara Menjalankan

1. Clone repository ini, lalu buka di Apache NetBeans.
2. Pastikan JDK dan Maven sudah terpasang.
3. Jalankan dengan goal Maven:

```bash
mvn javafx:run
```

Main class aplikasi: `com.mycompany.pelaporankerusakan.App`.

## Progress

- [x] Program console dasar (class, inheritance, constructor, getter/setter)
- [x] Konversi ke GUI JavaFX (`App.java`)
- [x] Layout GridPane dan VBox
- [x] Event handling `setOnAction`
- [x] Validasi input dengan Alert
- [x] ID laporan otomatis
- [x] Penyimpanan sementara (ArrayList) dan tampilan ListView
- [x] Konfigurasi Maven dan NetBeans (`javafx:run`)
- [x] Upload ke GitHub
- [x] Pemisahan UI menjadi tab Pelapor dan tab Pengelola
- [x] Pengelola dapat mengubah status laporan
- [ ] Screenshot dan pengumpulan Google Form

## Batasan Saat Ini

- Data hanya disimpan sementara di memori, sehingga hilang saat aplikasi ditutup.
- Belum ada database, penyimpanan file, login, serta fitur edit/hapus laporan.
- Belum ada try-catch; validasi input memakai if-else dan Alert.
