# Smart Governance – Aplikasi Pelaporan Kerusakan Fasilitas Umum Kampus

Project Kuis 2 mata kuliah **Pemrograman Berorientasi Objek (PBO)**
Program Studi S1 Sistem Informasi, Universitas Lampung.

Aplikasi desktop berbasis **Java + JavaFX** untuk melaporkan kerusakan fasilitas di lingkungan kampus (lampu mati, kursi/meja rusak, toilet bocor, dan sebagainya). Project ini merupakan pengembangan dari program console sebelumnya yang diubah menjadi aplikasi GUI dengan arsitektur **MVC**.

- **Nama: Ricky Darmawan** 
- **NPM: 2517052015** 

## Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa | Java 11 |
| GUI | JavaFX |
| Build tool | Maven |
| IDE | Apache NetBeans |
| Penyimpanan | File CSV (`data/laporan.csv`) |

## Fitur

Aplikasi memiliki dua tab:

**Tab Pelapor**
- Formulir pelaporan: nama pelapor, lokasi, kategori, jenis fasilitas, deskripsi kerusakan.
- Validasi input (kolom kosong, format nama dengan regex, rentang panjang teks) dengan Alert.
- ID laporan dibuat otomatis dan ditampilkan setelah laporan berhasil dikirim.
- **Cek status laporan** berdasarkan ID atau nama pelapor. Pelapor hanya bisa melihat, tidak bisa mengubah status.

**Tab Pengelola**
- Menampilkan semua laporan beserta ringkasan (total, prioritas tinggi, menunggu).
- Mengubah status laporan: Menunggu, Diproses, Selesai (dengan dialog konfirmasi).

**Penyimpanan data**
- Data disimpan otomatis ke `data/laporan.csv` setiap ada laporan baru atau perubahan status.
- Data dibaca kembali saat aplikasi dibuka, sehingga tidak hilang setelah restart.

## Arsitektur (MVC)

```text
src/main/java/com/mycompany/pelaporankerusakan
├── App.java                      # Application JavaFX, merakit Model-View-Controller
├── Main.java                     # program console awal (dipertahankan)
├── model
│   ├── DapatDisimpanCsv.java     # interface (konstanta + kontrak keBarisCsv)
│   ├── Laporan.java              # abstract class (superclass)
│   ├── LaporanFasilitas.java     # subclass
│   ├── LaporanKelistrikan.java   # subclass
│   ├── LaporanKebersihan.java    # subclass
│   ├── LaporanFactory.java       # pembuat objek sesuai kategori
│   └── LaporanException.java     # exception khusus (aturan bisnis)
├── repository
│   └── LaporanRepository.java    # ArrayList + HashMap + baca/tulis CSV
├── util
│   └── CsvUtil.java              # bantu format CSV
├── view
│   ├── PelaporView.java          # tampilan tab Pelapor
│   ├── PengelolaView.java        # tampilan tab Pengelola
│   └── AlertUtil.java            # Alert INFORMATION/WARNING/ERROR/CONFIRMATION
└── controller
    └── LaporanController.java    # penghubung event View dengan Model
```

## Penerapan Konsep PBO

| Konsep | Penerapan |
|---|---|
| Class, object, constructor | `Laporan` dan subclass; constructor dengan dan tanpa ID |
| Encapsulation | field `private`, getter/setter dengan validasi, `this` |
| Static | `Laporan.counterId` untuk ID otomatis |
| Abstract class | `Laporan` dengan `abstract getKategori()` dan `getTingkatPrioritas()` |
| Inheritance | `LaporanFasilitas`, `LaporanKelistrikan`, `LaporanKebersihan` `extends Laporan` + `super(...)` |
| Interface | `DapatDisimpanCsv` (konstanta `HEADER_CSV`, method `keBarisCsv()`) |
| Overloading | constructor, `LaporanFactory.buat(...)`, `LaporanRepository.cari(int)` dan `cari(String)` |
| Overriding | `@Override` pada `getKategori()`, `getTingkatPrioritas()`, `toString()`, `keBarisCsv()` |
| Polymorphism | `ObservableList<Laporan>` berisi berbagai subclass, method yang jalan sesuai objek aslinya |
| Collection | `ArrayList` (daftar) dan `HashMap` (cari berdasarkan ID) |
| Exception | `throw`/`throws` di Model, `try-catch-finally` di Controller |
| Event handling | `setOnAction(e -> ...)` |

## Format File CSV

```text
kategori,id,nama,lokasi,fasilitas,deskripsi,status
"Kelistrikan","1","Ricky Darmawan","Gedung FMIPA","Lampu","Lampu di lorong tidak menyala","Menunggu"
```

## Cara Menjalankan

1. Clone repository ini, lalu buka di Apache NetBeans.
2. Pastikan JDK 11 atau lebih baru dan Maven sudah terpasang.
3. Jalankan:

```bash
mvn javafx:run
```

Main class aplikasi: `com.mycompany.pelaporankerusakan.App`.
File data dibuat otomatis di folder `data/` pada saat laporan pertama disimpan.

## Progress

- [x] Program console dasar (class, inheritance, constructor, getter/setter)
- [x] Konversi ke GUI JavaFX
- [x] Pemisahan UI menjadi tab Pelapor dan tab Pengelola
- [x] Pengelola dapat mengubah status laporan
- [x] Refactor ke arsitektur MVC (model, view, controller, repository)
- [x] Abstract class, interface, overloading, overriding, polymorphism
- [x] Exception handling (`throw`, `throws`, `try-catch-finally`)
- [x] Penyimpanan permanen ke file CSV
- [x] Pelapor dapat melihat status laporan (tanpa bisa mengubah)
- [ ] Pengujian akhir, screenshot, dan pengumpulan Google Form

## Batasan Saat Ini

- Belum ada login: tab Pengelola bisa dibuka siapa saja.
- Belum ada fitur edit isi dan hapus laporan.
- Belum memakai database (data disimpan di file CSV).
