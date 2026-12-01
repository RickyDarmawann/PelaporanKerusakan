package com.mycompany.pelaporankerusakan.view;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

/**
 * Kumpulan method untuk menampilkan Alert, supaya kode Alert
 * tidak ditulis berulang di banyak tempat.
 */
public final class AlertUtil {

    private AlertUtil() {
    }

    public static void informasi(String header, String isi) {
        tampilkan(Alert.AlertType.INFORMATION, "Informasi", header, isi);
    }

    public static void peringatan(String header, String isi) {
        tampilkan(Alert.AlertType.WARNING, "Peringatan", header, isi);
    }

    public static void error(String header, String isi) {
        tampilkan(Alert.AlertType.ERROR, "Terjadi Kesalahan", header, isi);
    }

    // Mengembalikan true jika pengguna menekan OK
    public static boolean konfirmasi(String header, String isi) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Konfirmasi");
        alert.setHeaderText(header);
        alert.setContentText(isi);
        return alert.showAndWait()
                .filter(tombol -> tombol == ButtonType.OK)
                .isPresent();
    }

    private static void tampilkan(Alert.AlertType tipe, String judul,
            String header, String isi) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(header);
        alert.setContentText(isi);
        alert.showAndWait();
    }
}
