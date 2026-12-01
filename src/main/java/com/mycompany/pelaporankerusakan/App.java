package com.mycompany.pelaporankerusakan;

import java.util.ArrayList;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    // Data dipakai bersama oleh tab Pelapor dan tab Pengelola
    private final ArrayList<LaporanFasilitas> daftarLaporan = new ArrayList<>();
    private final ObservableList<String> tampilanLaporan =
            FXCollections.observableArrayList();

    private int nomorLaporan = 1;

    @Override
    public void start(Stage stage) {
        Label judul = new Label("SMART GOVERNANCE");
        Label subjudul = new Label(
                "Aplikasi Pelaporan Kerusakan Fasilitas Umum Kampus");

        // ===== TAB 1: PELAPOR (USER) =====
        TextField inputNama = new TextField();
        TextField inputLokasi = new TextField();
        TextField inputFasilitas = new TextField();
        TextField inputKerusakan = new TextField();

        inputNama.setPromptText("Masukkan nama pelapor");
        inputLokasi.setPromptText("Contoh: Gedung FMIPA");
        inputFasilitas.setPromptText("Contoh: Lampu");
        inputKerusakan.setPromptText("Jelaskan kerusakan fasilitas");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(12);

        form.add(new Label("Nama Pelapor"), 0, 0);
        form.add(inputNama, 1, 0);
        form.add(new Label("Lokasi Kerusakan"), 0, 1);
        form.add(inputLokasi, 1, 1);
        form.add(new Label("Jenis Fasilitas"), 0, 2);
        form.add(inputFasilitas, 1, 2);
        form.add(new Label("Deskripsi Kerusakan"), 0, 3);
        form.add(inputKerusakan, 1, 3);

        Button tombolTambah = new Button("Tambah Laporan");

        VBox kontenPelapor = new VBox(12);
        kontenPelapor.setPadding(new Insets(20));
        kontenPelapor.getChildren().addAll(
                new Label("Form Pelaporan"),
                form,
                tombolTambah
        );

        // ===== TAB 2: PENGELOLA (ADMIN) =====
        ListView<String> daftarTampilan = new ListView<>(tampilanLaporan);
        daftarTampilan.setPrefHeight(300);

        ComboBox<String> pilihStatus = new ComboBox<>();
        pilihStatus.getItems().addAll("Menunggu", "Diproses", "Selesai");
        pilihStatus.setPromptText("Pilih status");

        Button tombolUpdate = new Button("Update Status");

        HBox barisStatus = new HBox(10, new Label("Status baru:"),
                pilihStatus, tombolUpdate);

        VBox kontenPengelola = new VBox(12);
        kontenPengelola.setPadding(new Insets(20));
        kontenPengelola.getChildren().addAll(
                new Label("Daftar Laporan Masuk"),
                daftarTampilan,
                barisStatus
        );

        // ===== EVENT: TAMBAH LAPORAN =====
        tombolTambah.setOnAction(event -> {
            String nama = inputNama.getText().trim();
            String lokasi = inputLokasi.getText().trim();
            String fasilitas = inputFasilitas.getText().trim();
            String kerusakan = inputKerusakan.getText().trim();

            if (nama.isEmpty() || lokasi.isEmpty()
                    || fasilitas.isEmpty() || kerusakan.isEmpty()) {

                tampilkanPeringatan("Data belum lengkap",
                        "Silakan isi semua kolom terlebih dahulu.");

            } else if (!nama.matches("[a-zA-Z ]+")) {

                tampilkanPeringatan("Nama tidak valid",
                        "Nama pelapor hanya boleh berisi huruf dan spasi.");

            } else {

                LaporanFasilitas laporan = new LaporanFasilitas(
                        nomorLaporan, nama, lokasi, fasilitas, kerusakan);

                daftarLaporan.add(laporan);
                tampilanLaporan.add(formatLaporan(laporan));
                nomorLaporan++;

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Berhasil");
                alert.setHeaderText("Laporan berhasil ditambahkan");
                alert.setContentText(
                        "Terima kasih telah melaporkan kerusakan fasilitas.");
                alert.showAndWait();

                inputNama.clear();
                inputLokasi.clear();
                inputFasilitas.clear();
                inputKerusakan.clear();
            }
        });

        // ===== EVENT: UPDATE STATUS (ADMIN) =====
        tombolUpdate.setOnAction(event -> {
            int index = daftarTampilan.getSelectionModel().getSelectedIndex();
            String statusBaru = pilihStatus.getValue();

            if (index < 0) {
                tampilkanPeringatan("Laporan belum dipilih",
                        "Pilih salah satu laporan di daftar terlebih dahulu.");
            } else if (statusBaru == null) {
                tampilkanPeringatan("Status belum dipilih",
                        "Pilih status baru terlebih dahulu.");
            } else {
                LaporanFasilitas laporan = daftarLaporan.get(index);
                laporan.setStatus(statusBaru);
                tampilanLaporan.set(index, formatLaporan(laporan));

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Berhasil");
                alert.setHeaderText("Status laporan diperbarui");
                alert.setContentText("Laporan ID " + laporan.getIdLaporan()
                        + " sekarang berstatus: " + statusBaru);
                alert.showAndWait();
            }
        });

        // ===== TABPANE =====
        Tab tabPelapor = new Tab("Pelapor", kontenPelapor);
        Tab tabPengelola = new Tab("Pengelola", kontenPengelola);

        TabPane tabPane = new TabPane(tabPelapor, tabPengelola);
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        VBox root = new VBox(12);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(judul, subjudul, tabPane);

        Scene scene = new Scene(root, 700, 600);

        stage.setTitle("Smart Governance - Pelaporan Kerusakan");
        stage.setScene(scene);
        stage.show();
    }

    // Membuat teks satu baris untuk ditampilkan di ListView
    private String formatLaporan(LaporanFasilitas laporan) {
        return "ID: " + laporan.getIdLaporan()
                + " | Pelapor: " + laporan.getNamaPelapor()
                + " | Lokasi: " + laporan.getLokasi()
                + " | Fasilitas: " + laporan.getJenisFasilitas()
                + " | Kerusakan: " + laporan.getDeskripsiKerusakan()
                + " | Status: " + laporan.getStatus();
    }

    // Alert peringatan supaya tidak menulis kode yang sama berulang
    private void tampilkanPeringatan(String header, String isi) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Peringatan");
        alert.setHeaderText(header);
        alert.setContentText(isi);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
