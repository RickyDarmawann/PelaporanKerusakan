package com.mycompany.pelaporankerusakan.model;

/**
 * Interface (kontrak) untuk objek yang bisa disimpan ke file CSV.
 * Class yang meng-implements interface ini wajib membuat method keBarisCsv().
 */
public interface DapatDisimpanCsv {

    // Konstanta (otomatis public static final)
    String HEADER_CSV = "kategori,id,nama,lokasi,fasilitas,deskripsi,status";
    int JUMLAH_KOLOM = 7;

    String keBarisCsv();
}
