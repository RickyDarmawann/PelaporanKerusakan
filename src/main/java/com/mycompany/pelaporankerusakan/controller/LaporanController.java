package com.mycompany.pelaporankerusakan.controller;

import com.mycompany.pelaporankerusakan.model.Laporan;
import com.mycompany.pelaporankerusakan.model.LaporanException;
import com.mycompany.pelaporankerusakan.model.LaporanFactory;
import com.mycompany.pelaporankerusakan.repository.LaporanRepository;
import com.mycompany.pelaporankerusakan.view.AlertUtil;
import com.mycompany.pelaporankerusakan.view.PelaporView;
import com.mycompany.pelaporankerusakan.view.PengelolaView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Controller: menghubungkan event dari View dengan data di Model/Repository.
 * Semua try-catch-finally ada di sini supaya aplikasi tidak crash.
 */
public class LaporanController {

    private final LaporanRepository repository;
    private final PelaporView pelaporView;
    private final PengelolaView pengelolaView;

    // Tipe elemennya Laporan (superclass), isinya bisa subclass apa saja
    private final ObservableList<Laporan> dataLaporan =
            FXCollections.observableArrayList();

    public LaporanController(LaporanRepository repository,
            PelaporView pelaporView, PengelolaView pengelolaView) {
        this.repository = repository;
        this.pelaporView = pelaporView;
        this.pengelolaView = pengelolaView;

        this.pengelolaView.getDaftarLaporan().setItems(dataLaporan);
        pasangEvent();
        muatData();
    }

    private void pasangEvent() {
        pelaporView.getTombolTambah().setOnAction(e -> tambahLaporan());
        pelaporView.getTombolCari().setOnAction(e -> cariStatus());
        pengelolaView.getTombolUpdate().setOnAction(e -> ubahStatus());
    }

    // Dipanggil sekali saat aplikasi dibuka: baca data dari CSV
    private void muatData() {
        try {
            int dilewati = repository.muat();
            if (dilewati > 0) {
                AlertUtil.peringatan("Sebagian data dilewati",
                        dilewati + " baris di file CSV rusak atau tidak valid, "
                        + "sehingga tidak dimuat.");
            }
        } catch (IOException ex) {
            AlertUtil.error("Gagal membaca data",
                    "File data tidak bisa dibaca: " + ex.getMessage());
        } finally {
            segarkanDaftar();
        }
    }

    // ===== TAB PELAPOR: tambah laporan =====
    private void tambahLaporan() {
        String nama = pelaporView.getInputNama().getText().trim();
        String lokasi = pelaporView.getInputLokasi().getText().trim();
        String kategori = pelaporView.getPilihKategori().getValue();
        String fasilitas = pelaporView.getInputFasilitas().getText().trim();
        String kerusakan = pelaporView.getInputKerusakan().getText().trim();

        if (nama.isEmpty() || lokasi.isEmpty() || kategori == null
                || fasilitas.isEmpty() || kerusakan.isEmpty()) {
            AlertUtil.peringatan("Data belum lengkap",
                    "Silakan isi semua kolom terlebih dahulu.");
            return;
        }

        try {
            // Model yang melakukan validasi (throw IllegalArgumentException)
            Laporan laporan = LaporanFactory.buat(
                    kategori, nama, lokasi, fasilitas, kerusakan);
            repository.tambah(laporan);
            repository.simpan();

            AlertUtil.informasi("Laporan berhasil ditambahkan",
                    "ID laporan kamu: " + laporan.getIdLaporan()
                    + "\nSimpan ID ini untuk mengecek status laporan.");
            pelaporView.kosongkanForm();

        } catch (IllegalArgumentException | LaporanException ex) {
            AlertUtil.peringatan("Data tidak valid", ex.getMessage());
        } catch (IOException ex) {
            AlertUtil.error("Gagal menyimpan data",
                    "Laporan sudah masuk, tetapi gagal ditulis ke file: "
                    + ex.getMessage());
        } finally {
            segarkanDaftar();
        }
    }

    // ===== TAB PELAPOR: cek status (hanya melihat) =====
    private void cariStatus() {
        String kataKunci = pelaporView.getInputCari().getText().trim();
        if (kataKunci.isEmpty()) {
            AlertUtil.peringatan("Kolom pencarian kosong",
                    "Masukkan ID laporan atau nama pelapor.");
            return;
        }

        List<String> hasil = new ArrayList<>();
        try {
            if (kataKunci.matches("\\d+")) {
                // Semua angka -> cari berdasarkan ID
                int id = Integer.parseInt(kataKunci);
                hasil.add(repository.cari(id).ringkasanStatus());
            } else {
                // Selain itu -> cari berdasarkan nama
                for (Laporan laporan : repository.cari(kataKunci)) {
                    hasil.add(laporan.ringkasanStatus());
                }
                if (hasil.isEmpty()) {
                    throw new LaporanException(
                            "Tidak ada laporan atas nama \"" + kataKunci + "\".");
                }
            }
        } catch (NumberFormatException ex) {
            AlertUtil.peringatan("ID tidak valid",
                    "Angka ID terlalu besar.");
        } catch (LaporanException ex) {
            AlertUtil.peringatan("Laporan tidak ditemukan", ex.getMessage());
        } finally {
            pelaporView.getHasilCari().getItems().setAll(hasil);
        }
    }

    // ===== TAB PENGELOLA: ubah status =====
    private void ubahStatus() {
        Laporan terpilih = pengelolaView.getDaftarLaporan()
                .getSelectionModel().getSelectedItem();
        String statusBaru = pengelolaView.getPilihStatus().getValue();

        if (terpilih == null) {
            AlertUtil.peringatan("Laporan belum dipilih",
                    "Pilih salah satu laporan di daftar terlebih dahulu.");
            return;
        }
        if (statusBaru == null) {
            AlertUtil.peringatan("Status belum dipilih",
                    "Pilih status baru terlebih dahulu.");
            return;
        }

        boolean setuju = AlertUtil.konfirmasi("Ubah status laporan?",
                "Laporan ID " + terpilih.getIdLaporan() + ": "
                + terpilih.getStatus() + " -> " + statusBaru);
        if (!setuju) {
            return;
        }

        try {
            repository.perbaruiStatus(terpilih.getIdLaporan(), statusBaru);
            repository.simpan();
            AlertUtil.informasi("Status laporan diperbarui",
                    "Laporan ID " + terpilih.getIdLaporan()
                    + " sekarang berstatus: " + statusBaru);
        } catch (IllegalArgumentException | LaporanException ex) {
            AlertUtil.peringatan("Status gagal diubah", ex.getMessage());
        } catch (IOException ex) {
            AlertUtil.error("Gagal menyimpan data",
                    "Status berubah, tetapi gagal ditulis ke file: "
                    + ex.getMessage());
        } finally {
            segarkanDaftar();
        }
    }

    // Menyamakan tampilan dengan isi repository
    private void segarkanDaftar() {
        List<Laporan> semua = repository.semua();
        dataLaporan.setAll(semua);

        int prioritasTinggi = 0;
        int menunggu = 0;
        for (Laporan laporan : semua) {
            // Dynamic binding: method yang jalan tergantung subclass-nya
            if ("Tinggi".equals(laporan.getTingkatPrioritas())) {
                prioritasTinggi++;
            }
            if (Laporan.STATUS_MENUNGGU.equals(laporan.getStatus())) {
                menunggu++;
            }
        }
        pengelolaView.setRingkasan("Total laporan: " + semua.size()
                + " | Prioritas tinggi: " + prioritasTinggi
                + " | Menunggu: " + menunggu);
    }
}
