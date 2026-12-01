package com.mycompany.pelaporankerusakan.model;

import com.mycompany.pelaporankerusakan.util.CsvUtil;
import java.util.List;

/**
 * Abstract superclass untuk semua jenis laporan.
 * Tidak bisa di-new langsung, harus lewat subclass
 * (LaporanFasilitas, LaporanKelistrikan, LaporanKebersihan).
 */
public abstract class Laporan implements DapatDisimpanCsv {

    public static final String STATUS_MENUNGGU = "Menunggu";
    public static final String STATUS_DIPROSES = "Diproses";
    public static final String STATUS_SELESAI = "Selesai";
    public static final List<String> DAFTAR_STATUS =
            List.of(STATUS_MENUNGGU, STATUS_DIPROSES, STATUS_SELESAI);

    // Static: dipakai bersama oleh semua objek, untuk ID otomatis
    private static int counterId = 0;

    private int idLaporan;
    private String namaPelapor;
    private String lokasi;
    private String jenisFasilitas;
    private String deskripsiKerusakan;
    private String status;

    // Constructor 1: ID ditentukan sendiri (dipakai saat membaca dari CSV)
    protected Laporan(int idLaporan, String namaPelapor, String lokasi,
            String jenisFasilitas, String deskripsiKerusakan) {
        setNamaPelapor(namaPelapor);
        setLokasi(lokasi);
        setJenisFasilitas(jenisFasilitas);
        setDeskripsiKerusakan(deskripsiKerusakan);
        this.status = STATUS_MENUNGGU;
        setIdLaporan(idLaporan); // paling akhir, supaya counter tidak naik kalau data tidak valid
    }

    // Constructor 2 (overloading): ID dibuat otomatis dari counter static
    protected Laporan(String namaPelapor, String lokasi,
            String jenisFasilitas, String deskripsiKerusakan) {
        this(counterId + 1, namaPelapor, lokasi, jenisFasilitas, deskripsiKerusakan);
    }

    // ===== Method abstract: wajib di-override oleh subclass =====
    public abstract String getKategori();

    public abstract String getTingkatPrioritas();

    // ===== Method static =====
    public static int getCounterId() {
        return counterId;
    }

    // ===== Getter dan Setter (setter memakai validasi) =====
    public int getIdLaporan() {
        return idLaporan;
    }

    // private: ID tidak boleh diubah dari luar class
    private void setIdLaporan(int idLaporan) {
        if (idLaporan <= 0) {
            throw new IllegalArgumentException("ID laporan harus lebih dari 0.");
        }
        this.idLaporan = idLaporan;
        if (idLaporan > counterId) {
            counterId = idLaporan;
        }
    }

    public String getNamaPelapor() {
        return namaPelapor;
    }

    public void setNamaPelapor(String namaPelapor) {
        String nilai = periksaTeks(namaPelapor, "Nama pelapor", 3, 50);
        if (!nilai.matches("[a-zA-Z ]+")) {
            throw new IllegalArgumentException(
                    "Nama pelapor hanya boleh berisi huruf dan spasi.");
        }
        this.namaPelapor = nilai;
    }

    public String getLokasi() {
        return lokasi;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = periksaTeks(lokasi, "Lokasi", 3, 100);
    }

    public String getJenisFasilitas() {
        return jenisFasilitas;
    }

    public void setJenisFasilitas(String jenisFasilitas) {
        this.jenisFasilitas = periksaTeks(jenisFasilitas, "Jenis fasilitas", 2, 50);
    }

    public String getDeskripsiKerusakan() {
        return deskripsiKerusakan;
    }

    public void setDeskripsiKerusakan(String deskripsiKerusakan) {
        this.deskripsiKerusakan =
                periksaTeks(deskripsiKerusakan, "Deskripsi kerusakan", 5, 200);
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || !DAFTAR_STATUS.contains(status)) {
            throw new IllegalArgumentException(
                    "Status harus salah satu dari: " + DAFTAR_STATUS);
        }
        this.status = status;
    }

    // Validasi teks: tidak kosong dan panjangnya dalam rentang min..max
    private static String periksaTeks(String nilai, String namaField,
            int min, int max) {
        if (nilai == null || nilai.trim().isEmpty()) {
            throw new IllegalArgumentException(namaField + " tidak boleh kosong.");
        }
        String bersih = nilai.trim();
        if (bersih.length() < min || bersih.length() > max) {
            throw new IllegalArgumentException(namaField + " harus "
                    + min + " sampai " + max + " karakter.");
        }
        return bersih;
    }

    // ===== Implementasi interface DapatDisimpanCsv =====
    @Override
    public String keBarisCsv() {
        return CsvUtil.gabung(getKategori(), String.valueOf(idLaporan),
                namaPelapor, lokasi, jenisFasilitas,
                deskripsiKerusakan, status);
    }

    // Ringkasan yang ditampilkan ke pelapor (tanpa data pelapor lain)
    public String ringkasanStatus() {
        return "ID " + idLaporan + " | " + jenisFasilitas + " di " + lokasi
                + " | Status: " + status;
    }

    // Overriding method milik class Object
    @Override
    public String toString() {
        return "ID: " + idLaporan
                + " | " + getKategori()
                + " (Prioritas " + getTingkatPrioritas() + ")"
                + " | Pelapor: " + namaPelapor
                + " | Lokasi: " + lokasi
                + " | Fasilitas: " + jenisFasilitas
                + " | Kerusakan: " + deskripsiKerusakan
                + " | Status: " + status;
    }

    // Dipertahankan dari versi console (dipakai Main.java)
    public void tampilkanLaporan() {
        System.out.println("----------------------------");
        System.out.println("ID Laporan : " + idLaporan);
        System.out.println("Kategori   : " + getKategori());
        System.out.println("Prioritas  : " + getTingkatPrioritas());
        System.out.println("Pelapor    : " + namaPelapor);
        System.out.println("Lokasi     : " + lokasi);
        System.out.println("Fasilitas  : " + jenisFasilitas);
        System.out.println("Kerusakan  : " + deskripsiKerusakan);
        System.out.println("Status     : " + status);
        System.out.println("----------------------------");
    }
}
