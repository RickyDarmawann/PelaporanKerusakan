package com.mycompany.pelaporankerusakan.model;

import java.util.List;

/**
 * Membuat objek laporan sesuai kategori.
 * Return type-nya Laporan (superclass), tapi objek aslinya subclass
 * (referensi polimorfik).
 */
public final class LaporanFactory {

    public static final List<String> DAFTAR_KATEGORI = List.of(
            LaporanFasilitas.KATEGORI,
            LaporanKelistrikan.KATEGORI,
            LaporanKebersihan.KATEGORI);

    private LaporanFactory() {
    }

    // ID otomatis
    public static Laporan buat(String kategori, String nama, String lokasi,
            String fasilitas, String deskripsi) {
        if (kategori == null) {
            throw new IllegalArgumentException("Kategori belum dipilih.");
        }
        switch (kategori) {
            case LaporanFasilitas.KATEGORI:
                return new LaporanFasilitas(nama, lokasi, fasilitas, deskripsi);
            case LaporanKelistrikan.KATEGORI:
                return new LaporanKelistrikan(nama, lokasi, fasilitas, deskripsi);
            case LaporanKebersihan.KATEGORI:
                return new LaporanKebersihan(nama, lokasi, fasilitas, deskripsi);
            default:
                throw new IllegalArgumentException(
                        "Kategori tidak dikenal: " + kategori);
        }
    }

    // Overloading: ID ditentukan (untuk membaca dari CSV)
    public static Laporan buat(String kategori, int id, String nama,
            String lokasi, String fasilitas, String deskripsi) {
        if (kategori == null) {
            throw new IllegalArgumentException("Kategori belum dipilih.");
        }
        switch (kategori) {
            case LaporanFasilitas.KATEGORI:
                return new LaporanFasilitas(id, nama, lokasi, fasilitas, deskripsi);
            case LaporanKelistrikan.KATEGORI:
                return new LaporanKelistrikan(id, nama, lokasi, fasilitas, deskripsi);
            case LaporanKebersihan.KATEGORI:
                return new LaporanKebersihan(id, nama, lokasi, fasilitas, deskripsi);
            default:
                throw new IllegalArgumentException(
                        "Kategori tidak dikenal: " + kategori);
        }
    }
}
