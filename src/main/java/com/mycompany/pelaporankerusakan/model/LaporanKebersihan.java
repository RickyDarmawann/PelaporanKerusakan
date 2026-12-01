package com.mycompany.pelaporankerusakan.model;

/**
 * Subclass dari Laporan: kerusakan pada toilet, tempat sampah, atau saluran air.
 */
public class LaporanKebersihan extends Laporan {

    public static final String KATEGORI = "Kebersihan";

    // Constructor dengan ID (dipakai saat membaca CSV dan program console)
    public LaporanKebersihan(int idLaporan, String namaPelapor, String lokasi,
            String jenisFasilitas, String deskripsiKerusakan) {
        super(idLaporan, namaPelapor, lokasi, jenisFasilitas, deskripsiKerusakan);
    }

    // Constructor tanpa ID (overloading): ID dibuat otomatis
    public LaporanKebersihan(String namaPelapor, String lokasi,
            String jenisFasilitas, String deskripsiKerusakan) {
        super(namaPelapor, lokasi, jenisFasilitas, deskripsiKerusakan);
    }

    @Override
    public String getKategori() {
        return KATEGORI;
    }

    @Override
    public String getTingkatPrioritas() {
        return "Rendah";
    }
}
