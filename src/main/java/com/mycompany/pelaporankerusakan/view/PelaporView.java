package com.mycompany.pelaporankerusakan.view;

import com.mycompany.pelaporankerusakan.model.LaporanFactory;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Tampilan tab Pelapor: form laporan + cek status laporan.
 * Class ini hanya menyusun komponen. Logikanya ada di Controller.
 * Pelapor hanya bisa MELIHAT status (tidak ada komponen untuk mengubahnya).
 */
public class PelaporView extends VBox {

    private final TextField inputNama = new TextField();
    private final TextField inputLokasi = new TextField();
    private final ComboBox<String> pilihKategori = new ComboBox<>();
    private final TextField inputFasilitas = new TextField();
    private final TextField inputKerusakan = new TextField();
    private final Button tombolTambah = new Button("Tambah Laporan");

    private final TextField inputCari = new TextField();
    private final Button tombolCari = new Button("Cek Status");
    private final ListView<String> hasilCari = new ListView<>();

    public PelaporView() {
        super(12);
        setPadding(new Insets(20));

        inputNama.setPromptText("Masukkan nama pelapor");
        inputLokasi.setPromptText("Contoh: Gedung FMIPA");
        inputFasilitas.setPromptText("Contoh: Lampu");
        inputKerusakan.setPromptText("Jelaskan kerusakan fasilitas");
        pilihKategori.getItems().addAll(LaporanFactory.DAFTAR_KATEGORI);
        pilihKategori.setValue(LaporanFactory.DAFTAR_KATEGORI.get(0));

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(12);
        form.add(new Label("Nama Pelapor"), 0, 0);
        form.add(inputNama, 1, 0);
        form.add(new Label("Lokasi Kerusakan"), 0, 1);
        form.add(inputLokasi, 1, 1);
        form.add(new Label("Kategori"), 0, 2);
        form.add(pilihKategori, 1, 2);
        form.add(new Label("Jenis Fasilitas"), 0, 3);
        form.add(inputFasilitas, 1, 3);
        form.add(new Label("Deskripsi Kerusakan"), 0, 4);
        form.add(inputKerusakan, 1, 4);
        inputNama.setPrefWidth(380);

        inputCari.setPromptText("Masukkan ID laporan atau nama pelapor");
        HBox.setHgrow(inputCari, Priority.ALWAYS);
        HBox barisCari = new HBox(10, inputCari, tombolCari);

        hasilCari.setPrefHeight(150);
        hasilCari.setPlaceholder(new Label("Belum ada hasil pencarian."));

        getChildren().addAll(
                new Label("Form Pelaporan"),
                form,
                tombolTambah,
                new Separator(),
                new Label("Cek Status Laporan"),
                barisCari,
                hasilCari
        );
    }

    // Membersihkan form setelah laporan berhasil dikirim
    public void kosongkanForm() {
        inputNama.clear();
        inputLokasi.clear();
        inputFasilitas.clear();
        inputKerusakan.clear();
        pilihKategori.setValue(LaporanFactory.DAFTAR_KATEGORI.get(0));
    }

    public TextField getInputNama() {
        return inputNama;
    }

    public TextField getInputLokasi() {
        return inputLokasi;
    }

    public ComboBox<String> getPilihKategori() {
        return pilihKategori;
    }

    public TextField getInputFasilitas() {
        return inputFasilitas;
    }

    public TextField getInputKerusakan() {
        return inputKerusakan;
    }

    public Button getTombolTambah() {
        return tombolTambah;
    }

    public TextField getInputCari() {
        return inputCari;
    }

    public Button getTombolCari() {
        return tombolCari;
    }

    public ListView<String> getHasilCari() {
        return hasilCari;
    }
}
