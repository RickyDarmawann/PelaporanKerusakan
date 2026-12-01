package com.mycompany.pelaporankerusakan.model;

/**
 * Subclass dari Laporan: kerusakan pada lampu, stop kontak, atau instalasi listrik (berisiko, prioritas tinggi).
 */
public class LaporanKelistrikan extends Laporan {

    public static final String KATEGORI = "Kelistrikan";

    // Constructor dengan ID (dipakai saat membaca CSV dan program console)
    public LaporanKelistrikan(int idLaporan, String namaPelapor, String lokasi,
            String jenisFasilitas, String deskripsiKerusakan) {
        super(idLaporan, namaPelapor, lokasi, jenisFasilitas, deskripsiKerusakan);
    }

    // Constructor tanpa ID (overloading): ID dibuat otomatis
    public LaporanKelistrikan(String namaPelapor, String lokasi,
            String jenisFasilitas, String deskripsiKerusakan) {
        super(namaPelapor, lokasi, jenisFasilitas, deskripsiKerusakan);
    }

    @Override
    public String getKategori() {
        return KATEGORI;
    }

    @Override
    public String getTingkatPrioritas() {
        return "Tinggi";
    }
}
