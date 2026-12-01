package com.mycompany.pelaporankerusakan.model;

/**
 * Subclass dari Laporan: kerusakan pada kursi, meja, pintu, atau fasilitas umum lainnya.
 */
public class LaporanFasilitas extends Laporan {

    public static final String KATEGORI = "Fasilitas Umum";

    // Constructor dengan ID (dipakai saat membaca CSV dan program console)
    public LaporanFasilitas(int idLaporan, String namaPelapor, String lokasi,
            String jenisFasilitas, String deskripsiKerusakan) {
        super(idLaporan, namaPelapor, lokasi, jenisFasilitas, deskripsiKerusakan);
    }

    // Constructor tanpa ID (overloading): ID dibuat otomatis
    public LaporanFasilitas(String namaPelapor, String lokasi,
            String jenisFasilitas, String deskripsiKerusakan) {
        super(namaPelapor, lokasi, jenisFasilitas, deskripsiKerusakan);
    }

    @Override
    public String getKategori() {
        return KATEGORI;
    }

    @Override
    public String getTingkatPrioritas() {
        return "Sedang";
    }
}
