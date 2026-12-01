package com.mycompany.pelaporankerusakan;

import com.mycompany.pelaporankerusakan.controller.LaporanController;
import com.mycompany.pelaporankerusakan.repository.LaporanRepository;
import com.mycompany.pelaporankerusakan.view.PelaporView;
import com.mycompany.pelaporankerusakan.view.PengelolaView;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Class utama aplikasi JavaFX. Tugasnya hanya merakit
 * Model (repository), View, dan Controller.
 */
public class App extends Application {

    @Override
    public void start(Stage stage) {
        // Model
        LaporanRepository repository = new LaporanRepository();

        // View
        PelaporView pelaporView = new PelaporView();
        PengelolaView pengelolaView = new PengelolaView();

        // Controller (menghubungkan View dengan Model)
        new LaporanController(repository, pelaporView, pengelolaView);

        Label judul = new Label("SMART GOVERNANCE");
        judul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        Label subjudul = new Label(
                "Aplikasi Pelaporan Kerusakan Fasilitas Umum Kampus");

        Tab tabPelapor = new Tab("Pelapor", pelaporView);
        Tab tabPengelola = new Tab("Pengelola", pengelolaView);
        TabPane tabPane = new TabPane(tabPelapor, tabPengelola);
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        VBox.setVgrow(tabPane, javafx.scene.layout.Priority.ALWAYS);

        VBox root = new VBox(12, judul, subjudul, tabPane);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 800, 700);
        stage.setTitle("Smart Governance - Pelaporan Kerusakan");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
