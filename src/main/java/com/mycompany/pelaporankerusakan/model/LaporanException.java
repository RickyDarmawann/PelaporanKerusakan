package com.mycompany.pelaporankerusakan.model;

/**
 * Exception khusus untuk pelanggaran aturan bisnis,
 * misalnya laporan dengan ID tertentu tidak ditemukan.
 * Karena extends Exception, penggunanya wajib try-catch atau throws.
 */
public class LaporanException extends Exception {

    public LaporanException(String pesan) {
        super(pesan);
    }
}
