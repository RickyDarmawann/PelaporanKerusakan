package com.mycompany.pelaporankerusakan.view;

import com.mycompany.pelaporankerusakan.model.Laporan;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Tampilan tab Pengelola: daftar semua laporan + ubah status.
 */
public class PengelolaView extends VBox {

    private final Label labelRingkasan = new Label("Total laporan: 0");
    private final ListView<Laporan> daftarLaporan = new ListView<>();
    private final ComboBox<String> pilihStatus = new ComboBox<>();
    private final Button tombolUpdate = new Button("Update Status");

    public PengelolaView() {
        super(12);
        setPadding(new Insets(20));

        pilihStatus.getItems().addAll(Laporan.DAFTAR_STATUS);
        pilihStatus.setPromptText("Pilih status");

        daftarLaporan.setPlaceholder(new Label("Belum ada laporan masuk."));
        VBox.setVgrow(daftarLaporan, Priority.ALWAYS);

        HBox barisStatus = new HBox(10, new Label("Status baru:"),
                pilihStatus, tombolUpdate);

        getChildren().addAll(
                new Label("Daftar Laporan Masuk"),
                labelRingkasan,
                daftarLaporan,
                barisStatus
        );
    }

    public void setRingkasan(String teks) {
        labelRingkasan.setText(teks);
    }

    public ListView<Laporan> getDaftarLaporan() {
        return daftarLaporan;
    }

    public ComboBox<String> getPilihStatus() {
        return pilihStatus;
    }

    public Button getTombolUpdate() {
        return tombolUpdate;
    }
}
