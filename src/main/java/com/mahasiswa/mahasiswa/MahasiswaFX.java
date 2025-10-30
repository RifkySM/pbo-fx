package com.mahasiswa.mahasiswa;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.Date;

public class MahasiswaFX extends Application {

    @Override
    public void start(Stage stage) {
        // --- Input Fields ---
        TextField tfNama = new TextField();
        TextField tfNim = new TextField();
        TextField tfJurusan = new TextField();
        TextField tfUmur = new TextField();
        DatePicker dpTglLahir = new DatePicker();
        TextField tfSkills = new TextField(); // pisahkan dengan koma

        Button btnSimpan = new Button("Simpan");

        // --- Layout Grid ---
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setVgap(10);
        grid.setHgap(10);

        grid.addRow(0, new Label("Nama:"), tfNama);
        grid.addRow(1, new Label("NIM:"), tfNim);
        grid.addRow(2, new Label("Jurusan:"), tfJurusan);
        grid.addRow(3, new Label("Umur:"), tfUmur);
        grid.addRow(4, new Label("Tanggal Lahir:"), dpTglLahir);
        grid.addRow(5, new Label("Keahlian (pisahkan koma):"), tfSkills);
        grid.add(btnSimpan, 1, 6);

        // --- Tombol Simpan ---
        btnSimpan.setOnAction(e -> {
            try {
                String nama = tfNama.getText();
                String nim = tfNim.getText();
                String jurusan = tfJurusan.getText();
                int umur = Integer.parseInt(tfUmur.getText());
                Date tglLahir = java.sql.Date.valueOf(dpTglLahir.getValue());
                String[] skills = tfSkills.getText().split(",");

                Mahasiswa m = new Mahasiswa(nama, nim, jurusan, umur, tglLahir, skills);

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setHeaderText("Data Mahasiswa Tersimpan");
                alert.setContentText(m.tampilkanInfo());
                alert.showAndWait();

            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText("Kesalahan Input");
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });

        // --- Scene ---
        stage.setScene(new Scene(grid, 480, 360));
        stage.setTitle("Form Data Mahasiswa");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
