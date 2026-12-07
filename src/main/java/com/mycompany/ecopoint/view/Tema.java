package com.mycompany.ecopoint.view;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.geometry.Insets;

/** Warna tema hijau dan komponen tampilan yang dipakai bersama oleh semua view. */
public final class Tema {
    /** Latar halaman. */
    public static final String LATAR = "-fx-background-color: #F1F8F3;";
    /** Bar judul. */
    public static final String HEADER =
            "-fx-background-color: #1B6B3A; -fx-padding: 14; -fx-background-radius: 8;";
    /** Kartu putih berbingkai. */
    public static final String KARTU =
            "-fx-background-color: white; -fx-padding: 12; -fx-background-radius: 8;"
            + " -fx-border-color: #C8E1D0; -fx-border-radius: 8;";
    /** Teks putih. */
    public static final String TEKS_PUTIH = "-fx-text-fill: white;";
    /** Teks hijau tua. */
    public static final String TEKS_HIJAU = "-fx-text-fill: #1B6B3A;";

    private static final String TOMBOL =
            "-fx-background-color: #1B6B3A; -fx-text-fill: white; -fx-font-weight: bold;"
            + " -fx-background-radius: 6; -fx-cursor: hand;";
    private static final String TOMBOL_ALT =
            "-fx-background-color: white; -fx-text-fill: #1B6B3A; -fx-font-weight: bold;"
            + " -fx-border-color: #1B6B3A; -fx-border-radius: 6; -fx-background-radius: 6;"
            + " -fx-cursor: hand;";

    private static final double LEBAR_ISIAN = 260;
    private static final double JARAK_HORIZONTAL = 10;
    private static final double JARAK_VERTIKAL = 12;
    private static final double PADDING_FORM = 20;

    private Tema() {
    }

    /**
     * @param teks tulisan pada tombol
     * @return tombol hijau utama
     */
    public static Button tombol(String teks) {
        Button tombol = new Button(teks);
        tombol.setStyle(TOMBOL);
        return tombol;
    }

    /**
     * @param teks tulisan pada tombol
     * @return tombol putih berbingkai hijau (aksi sekunder)
     */
    public static Button tombolAlt(String teks) {
        Button tombol = new Button(teks);
        tombol.setStyle(TOMBOL_ALT);
        return tombol;
    }

    /**
     * @param teks isi judul
     * @param ukuran ukuran huruf
     * @return label judul tebal berwarna hijau
     */
    public static Label judul(String teks, double ukuran) {
        Label label = new Label(teks);
        label.setFont(Font.font("System", FontWeight.BOLD, ukuran));
        label.setStyle(TEKS_HIJAU);
        return label;
    }

    /**
     * Menyusun form: label di kiri, isian di kanan, tombol di baris terakhir.
     *
     * @param label daftar teks label
     * @param isian daftar kolom isian (sejajar dengan label)
     * @param tombol tombol aksi form
     * @return form dalam bentuk GridPane
     */
    public static GridPane form(String[] label, Control[] isian, Button tombol) {
        GridPane grid = new GridPane();
        grid.setHgap(JARAK_HORIZONTAL);
        grid.setVgap(JARAK_VERTIKAL);
        grid.setPadding(new Insets(PADDING_FORM));
        for (int i = 0; i < label.length; i++) {
            isian[i].setPrefWidth(LEBAR_ISIAN);
            grid.add(new Label(label[i]), 0, i);
            grid.add(isian[i], 1, i);
        }
        grid.add(tombol, 1, label.length);
        return grid;
    }

    /**
     * @param kiri komponen di sisi kiri (judul)
     * @param tombolKanan tombol di sisi kanan (logout)
     * @return bar judul hijau
     */
    public static HBox header(Node kiri, Button tombolKanan) {
        Region pengisi = new Region();
        HBox.setHgrow(pengisi, Priority.ALWAYS);
        HBox bar = new HBox(JARAK_HORIZONTAL, kiri, pengisi, tombolKanan);
        bar.setAlignment(Pos.CENTER_LEFT);
        bar.setStyle(HEADER);
        return bar;
    }

    /** @param pesan isi pop-up peringatan */
    public static void peringatan(String pesan) {
        tampilkanAlert(Alert.AlertType.WARNING, "Peringatan", pesan);
    }

    /** @param pesan isi pop-up informasi */
    public static void info(String pesan) {
        tampilkanAlert(Alert.AlertType.INFORMATION, "Informasi", pesan);
    }

    private static void tampilkanAlert(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}