package com.mycompany.pelaporankerusakan.repository;

import com.mycompany.pelaporankerusakan.model.DapatDisimpanCsv;
import com.mycompany.pelaporankerusakan.model.Laporan;
import com.mycompany.pelaporankerusakan.model.LaporanException;
import com.mycompany.pelaporankerusakan.model.LaporanFactory;
import com.mycompany.pelaporankerusakan.util.CsvUtil;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Menyimpan semua laporan: di memori (ArrayList + HashMap)
 * dan di file CSV supaya data tidak hilang saat aplikasi ditutup.
 */
public class LaporanRepository {

    private static final String LOKASI_DEFAULT = "data/laporan.csv";

    // ArrayList: daftar berurutan. HashMap: pencarian cepat berdasarkan ID
    private final ArrayList<Laporan> daftar = new ArrayList<>();
    private final HashMap<Integer, Laporan> indeksId = new HashMap<>();
    private final Path berkas;

    public LaporanRepository() {
        this(LOKASI_DEFAULT);
    }

    public LaporanRepository(String lokasiFile) {
        this.berkas = Path.of(lokasiFile);
    }

    public void tambah(Laporan laporan) throws LaporanException {
        if (indeksId.containsKey(laporan.getIdLaporan())) {
            throw new LaporanException("Laporan dengan ID "
                    + laporan.getIdLaporan() + " sudah ada.");
        }
        daftar.add(laporan);
        indeksId.put(laporan.getIdLaporan(), laporan);
    }

    // Overloading 1: cari berdasarkan ID (HashMap)
    public Laporan cari(int id) throws LaporanException {
        Laporan laporan = indeksId.get(id);
        if (laporan == null) {
            throw new LaporanException("Laporan dengan ID " + id
                    + " tidak ditemukan.");
        }
        return laporan;
    }

    // Overloading 2: cari berdasarkan nama pelapor (boleh sebagian)
    public List<Laporan> cari(String nama) {
        List<Laporan> hasil = new ArrayList<>();
        String kataKunci = nama.trim().toLowerCase();
        for (Laporan laporan : daftar) {
            if (laporan.getNamaPelapor().toLowerCase().contains(kataKunci)) {
                hasil.add(laporan);
            }
        }
        return hasil;
    }

    public void perbaruiStatus(int id, String statusBaru) throws LaporanException {
        cari(id).setStatus(statusBaru);
    }

    public List<Laporan> semua() {
        return new ArrayList<>(daftar);
    }

    // Menulis seluruh data ke file CSV
    public void simpan() throws IOException {
        Path folder = berkas.toAbsolutePath().getParent();
        if (folder != null) {
            Files.createDirectories(folder);
        }

        List<String> baris = new ArrayList<>();
        baris.add(DapatDisimpanCsv.HEADER_CSV);
        for (Laporan laporan : daftar) {
            baris.add(laporan.keBarisCsv());
        }
        Files.write(berkas, baris, StandardCharsets.UTF_8);
    }

    /**
     * Membaca data dari file CSV (jika file ada).
     * @return jumlah baris yang dilewati karena rusak/tidak valid
     */
    public int muat() throws IOException {
        daftar.clear();
        indeksId.clear();

        if (!Files.exists(berkas)) {
            return 0; // pertama kali dijalankan, belum ada data
        }

        int dilewati = 0;
        List<String> semuaBaris = Files.readAllLines(berkas, StandardCharsets.UTF_8);

        for (int i = 1; i < semuaBaris.size(); i++) { // i = 1 -> lewati header
            String baris = semuaBaris.get(i);
            if (baris.trim().isEmpty()) {
                continue;
            }
            try {
                List<String> k = CsvUtil.pisah(baris);
                if (k.size() != DapatDisimpanCsv.JUMLAH_KOLOM) {
                    dilewati++;
                    continue;
                }
                Laporan laporan = LaporanFactory.buat(k.get(0),
                        Integer.parseInt(k.get(1)), k.get(2), k.get(3),
                        k.get(4), k.get(5));
                laporan.setStatus(k.get(6));
                tambah(laporan);
            } catch (IllegalArgumentException | LaporanException e) {
                dilewati++; // NumberFormatException juga turunan IllegalArgumentException
            }
        }
        return dilewati;
    }
}
