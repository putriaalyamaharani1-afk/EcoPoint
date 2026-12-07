package com.mycompany.ecopoint.view;

import com.mycompany.ecopoint.model.Warga;
import java.util.List;
import java.util.function.Function;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.SplitPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/** Tampilan dashboard petugas: tabel warga dan tab konfirmasi, setoran, tukar poin, laporan. */
public class PetugasView {
    private static final double UKURAN_JUDUL = 22;
    private static final double PADDING = 16;
    private static final double PADDING_TAB = 20;
    private static final double PADDING_KECIL = 10;
    private static final double JARAK = 12;
    private static final double JARAK_JUDUL = 6;
    private static final double POSISI_PEMBATAS = 0.55;
    private static final double LEBAR_NAMA = 140;
    private static final double LEBAR_USERNAME = 100;
    private static final double LEBAR_PAKET = 170;
    private static final double LEBAR_SALDO = 80;
    private static final String STYLE_TABEL =
            "-fx-selection-bar: #2E8B57; -fx-selection-bar-non-focused: #8FC9A5;";

    private final TableView<Warga> tabel = new TableView<>();
    private final Label lblRingkasan = new Label();
    private final TextArea areaLaporan = new TextArea();
    private final ComboBox<String> cbJenis = new ComboBox<>();
    private final TextField tfBerat = new TextField();
    private final TextField tfPoin = new TextField();
    private final Button btnKonfirmasi = Tema.tombol("Konfirmasi Pembayaran");
    private final Button btnSetoran = Tema.tombol("Catat Setoran");
    private final Button btnTukar = Tema.tombol("Tukar Poin");
    private final Button btnLogout = Tema.tombolAlt("Logout");
    private final BorderPane root = new BorderPane();

    /**
     * @param infoPetugas teks identitas petugas yang sedang login
     * @param jenisSampah nama-nama jenis sampah untuk pilihan setoran
     */
    public PetugasView(String infoPetugas, List<String> jenisSampah) {
        cbJenis.getItems().addAll(jenisSampah);
        cbJenis.getSelectionModel().selectFirst();

        HBox atas = buatHeader(infoPetugas);
        lblRingkasan.setPadding(new Insets(PADDING_KECIL, 0, 0, 0));
        lblRingkasan.setStyle(Tema.TEKS_HIJAU + " -fx-font-weight: bold;");

        root.setPadding(new Insets(PADDING));
        root.setStyle(Tema.LATAR);
        root.setTop(atas);
        BorderPane.setMargin(atas, new Insets(0, 0, JARAK, 0));
        root.setCenter(buatBagianTengah());
        root.setBottom(lblRingkasan);
    }

    private HBox buatHeader(String infoPetugas) {
        Label judul = new Label("Ecopoint - Dashboard Petugas");
        judul.setFont(Font.font("System", FontWeight.BOLD, UKURAN_JUDUL));
        judul.setStyle(Tema.TEKS_PUTIH);
        Label petunjuk = new Label("Login sebagai " + infoPetugas
                + ". Pilih satu warga di tabel, lalu pakai tab di sebelah kanan.");
        petunjuk.setStyle(Tema.TEKS_PUTIH);
        return Tema.header(new VBox(JARAK_JUDUL, judul, petunjuk), btnLogout);
    }

    private SplitPane buatBagianTengah() {
        aturTabel();
        SplitPane tengah = new SplitPane(tabel, buatTab());
        tengah.setDividerPositions(POSISI_PEMBATAS);
        return tengah;
    }

    private void aturTabel() {
        tabel.getColumns().addAll(
                kolom("Nama", LEBAR_NAMA, Warga::getNama),
                kolom("Username", LEBAR_USERNAME, Warga::getUsername),
                kolom("Paket", LEBAR_PAKET, Warga::getStatusPaket),
                kolom("Saldo Poin", LEBAR_SALDO, warga -> String.valueOf(warga.getSaldoPoin())));
        tabel.setPlaceholder(new Label("Belum ada warga terdaftar"));
        tabel.setStyle(STYLE_TABEL);
    }

    private TableColumn<Warga, String> kolom(String judul, double lebar, Function<Warga, String> isi) {
        TableColumn<Warga, String> kolom = new TableColumn<>(judul);
        kolom.setPrefWidth(lebar);
        kolom.setCellValueFactory(data -> new SimpleStringProperty(isi.apply(data.getValue())));
        return kolom;
    }

    private TabPane buatTab() {
        TabPane tab = new TabPane();
        tab.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tab.getTabs().addAll(
                new Tab("Konfirmasi", buatTabKonfirmasi()),
                new Tab("Catat Setoran", buatTabSetoran()),
                new Tab("Tukar Poin", buatTabPoin()),
                new Tab("Laporan", buatTabLaporan()));
        return tab;
    }

    private Node buatTabKonfirmasi() {
        VBox isi = new VBox(JARAK,
                new Label("Pilih warga yang menunggu pembayaran di tabel."), btnKonfirmasi);
        isi.setPadding(new Insets(PADDING_TAB));
        return isi;
    }

    private Node buatTabSetoran() {
        tfBerat.setPromptText("Contoh: 2.5");
        return Tema.form(new String[] { "Jenis sampah", "Berat (kg)" },
                new Control[] { cbJenis, tfBerat }, btnSetoran);
    }

    private Node buatTabPoin() {
        tfPoin.setPromptText("Minimal " + Warga.MINIMAL_TUKAR + " poin");
        return Tema.form(new String[] { "Jumlah poin" }, new Control[] { tfPoin }, btnTukar);
    }

    private Node buatTabLaporan() {
        areaLaporan.setEditable(false);
        VBox isi = new VBox(areaLaporan);
        isi.setPadding(new Insets(PADDING_KECIL));
        VBox.setVgrow(areaLaporan, Priority.ALWAYS);
        return isi;
    }

    /** @return komponen induk tampilan */
    public Parent getRoot() {
        return root;
    }

    /** @return warga yang dipilih di tabel, atau null jika belum ada yang dipilih */
    public Warga getWargaTerpilih() {
        return tabel.getSelectionModel().getSelectedItem();
    }

    /**
     * Mengisi ulang tabel dan mempertahankan baris yang sedang dipilih.
     *
     * @param daftar daftar warga terbaru
     */
    public void tampilkanWarga(List<Warga> daftar) {
        int terpilih = tabel.getSelectionModel().getSelectedIndex();
        tabel.getItems().setAll(daftar);
        tabel.refresh();
        if (terpilih >= 0 && terpilih < tabel.getItems().size()) {
            tabel.getSelectionModel().select(terpilih);
        }
    }

    /** @param teks ringkasan di bagian bawah layar */
    public void setRingkasan(String teks) {
        lblRingkasan.setText(teks);
    }

    /** @param teks isi tab laporan */
    public void setLaporan(String teks) {
        areaLaporan.setText(teks);
    }

    /** @return nomor urut jenis sampah yang dipilih (mulai dari 0) */
    public int getIndeksJenis() {
        return cbJenis.getSelectionModel().getSelectedIndex();
    }

    /** @return teks berat yang diketik */
    public String getBeratTeks() {
        return tfBerat.getText().trim();
    }

    /** @return teks jumlah poin yang diketik */
    public String getPoinTeks() {
        return tfPoin.getText().trim();
    }

    /** Mengosongkan kolom berat. */
    public void kosongkanBerat() {
        tfBerat.clear();
    }

    /** Mengosongkan kolom jumlah poin. */
    public void kosongkanPoin() {
        tfPoin.clear();
    }

    /** @return tombol Konfirmasi Pembayaran */
    public Button getBtnKonfirmasi() {
        return btnKonfirmasi;
    }

    /** @return tombol Catat Setoran */
    public Button getBtnSetoran() {
        return btnSetoran;
    }

    /** @return tombol Tukar Poin */
    public Button getBtnTukar() {
        return btnTukar;
    }

    /** @return tombol Logout */
    public Button getBtnLogout() {
        return btnLogout;
    }
}