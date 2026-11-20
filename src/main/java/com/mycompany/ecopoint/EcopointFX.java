package com.mycompany.ecopoint;

import java.net.URLEncoder;                    // BARU
import java.nio.charset.StandardCharsets;      // BARU
import java.util.function.Function;
import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class EcopointFX extends Application {
    private Stage stage;

    // BARU - GANTI dengan data milikmu
    private static final String NOMOR_WA = "6285381484415";   // GANTI: awali 62, tanpa 0 dan tanpa +
    private static final String NOMOR_DANA = "085381484415";  // GANTI: nomor DANA
    private static final String ATAS_NAMA = "Nama Pemilik";   // GANTI: nama pemilik DANA

    // dipakai layar petugas
    private TableView<Warga> tabel;
    private Label lblFooter;
    private TextArea areaLaporan;

    private interface Aksi { void jalan() throws Exception; }

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        stage.setTitle("Ecopoint");
        stage.setOnCloseRequest(e -> Ecopoint.simpan());
        tampilkanLogin();
        stage.show();
    }

    private void tampilkan(Parent root, double lebar, double tinggi) {
        stage.setScene(new Scene(root, lebar, tinggi));
        stage.sizeToScene();
        stage.centerOnScreen();
    }

    // ================= LAYAR LOGIN =================

    private void tampilkanLogin() {
        Label judul = new Label("Ecopoint - Bank Sampah Digital");
        judul.setFont(Font.font("System", FontWeight.BOLD, 22));

        // tab login
        ComboBox<String> cbPeran = new ComboBox<>();
        cbPeran.getItems().addAll("Warga", "Petugas");
        cbPeran.getSelectionModel().selectFirst();
        TextField tfUser = new TextField();
        PasswordField pfPass = new PasswordField();
        Button btnLogin = new Button("Login");
        btnLogin.setOnAction(e -> jalankan(() ->
                login(cbPeran.getValue(), tfUser.getText().trim(), pfPass.getText())));
        GridPane formLogin = susunForm(new String[] { "Masuk sebagai", "Username", "Password" },
                new Control[] { cbPeran, tfUser, pfPass }, btnLogin);

        // tab daftar akun warga
        TextField tfNama = new TextField();
        TextField tfUserBaru = new TextField();
        PasswordField pfPassBaru = new PasswordField();
        Button btnDaftar = new Button("Daftar");
        btnDaftar.setOnAction(e -> jalankan(() -> {
            daftarAkun(tfNama.getText().trim(), tfUserBaru.getText().trim(), pfPassBaru.getText());
            tfNama.clear();
            tfUserBaru.clear();
            pfPassBaru.clear();
            info("Pendaftaran berhasil. Silakan login.");
        }));
        GridPane formDaftar = susunForm(new String[] { "Nama lengkap", "Username", "Password" },
                new Control[] { tfNama, tfUserBaru, pfPassBaru }, btnDaftar);

        TabPane tab = new TabPane();
        tab.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tab.getTabs().addAll(new Tab("Login", formLogin), new Tab("Daftar Warga", formDaftar));

        Label catatan = new Label("Akun petugas: username petugas, password 123");

        VBox root = new VBox(12, judul, tab, catatan);
        root.setPadding(new Insets(20));
        tampilkan(root, 480, 400);
    }

    private void login(String peran, String username, String password) throws InputTidakValidException {
        if (username.isEmpty() || password.isEmpty()) {
            throw new InputTidakValidException("Username dan password wajib diisi!");
        }
        if (peran.equals("Petugas")) {
            if (!Ecopoint.petugas.login(username, password)) {
                throw new InputTidakValidException("Username atau password petugas salah!");
            }
            tampilkanPetugas();
            return;
        }
        for (Warga w : Ecopoint.daftarWarga) {
            if (w.login(username, password)) {
                tampilkanWarga(w);
                return;
            }
        }
        throw new InputTidakValidException("Username atau password warga salah!");
    }

    private void daftarAkun(String nama, String username, String password) throws InputTidakValidException {
        if (nama.isEmpty() || username.isEmpty() || password.isEmpty()) {
            throw new InputTidakValidException("Nama, username, dan password wajib diisi!");
        }
        if (username.equalsIgnoreCase(Ecopoint.petugas.getUsername())) {
            throw new InputTidakValidException("Username sudah dipakai!");
        }
        for (Warga w : Ecopoint.daftarWarga) {
            if (w.getUsername().equalsIgnoreCase(username)) {
                throw new InputTidakValidException("Username sudah dipakai!");
            }
        }
        Ecopoint.daftarWarga.add(new Warga(username, password, nama));
        Ecopoint.simpan();
    }

    // ================= LAYAR WARGA =================

    private void tampilkanWarga(Warga warga) {
        Label judul = new Label("Halo, " + warga.getNama());
        judul.setFont(Font.font("System", FontWeight.BOLD, 22));
        Button btnLogout = new Button("Logout");
        btnLogout.setOnAction(e -> tampilkanLogin());
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox atas = new HBox(10, judul, spacer, btnLogout);

        Label lblInfo = new Label(teksInfoWarga(warga));

        ComboBox<String> cbPaket = new ComboBox<>();
        for (Paket p : Ecopoint.daftarPaket) {
            cbPaket.getItems().add(p.getNama() + " - Rp" + p.getHarga() + " ("
                    + p.getDurasi() + " hari, bonus " + p.getBonusPoin() + " poin)");
        }
        cbPaket.getSelectionModel().selectFirst();
        cbPaket.setPrefWidth(380);

        Button btnPilih = new Button("Pilih Paket");
        btnPilih.setOnAction(e -> jalankan(() -> {
            Paket paket = Ecopoint.daftarPaket[cbPaket.getSelectionModel().getSelectedIndex()];
            warga.pilihPaket(paket);
            Ecopoint.simpan();
            lblInfo.setText(teksInfoWarga(warga));
            tampilkanPembayaran(warga, paket);     // BARU (sebelumnya info(...))
        }));

        VBox root = new VBox(14, atas, lblInfo, new Separator(),
                new Label("Pilih paket langganan:"), cbPaket, btnPilih);
        root.setPadding(new Insets(20));
        tampilkan(root, 520, 380);
    }

    // BARU - Pop-up pembayaran via DANA + tombol kirim bukti ke WhatsApp petugas
    private void tampilkanPembayaran(Warga warga, Paket paket) {
        TextField tfDana = new TextField(NOMOR_DANA);
        tfDana.setEditable(false);   // tidak bisa diubah, tapi bisa disalin

        Button btnWa = new Button("Kirim Bukti ke WhatsApp Petugas");
        btnWa.setOnAction(e -> {
            String pesan = "Halo petugas Ecopoint, saya " + warga.getNama()
                    + " (username: " + warga.getUsername() + ") sudah membayar paket "
                    + paket.getNama() + " Rp" + paket.getHarga()
                    + " lewat DANA. Mohon dikonfirmasi. Bukti pembayaran saya lampirkan.";
            String link = "https://wa.me/" + NOMOR_WA + "?text="
                    + URLEncoder.encode(pesan, StandardCharsets.UTF_8).replace("+", "%20");
            getHostServices().showDocument(link);
        });

        VBox isi = new VBox(10,
                new Label("Paket " + paket.getNama() + " - bayar Rp" + paket.getHarga()),
                new Label("Transfer ke DANA a.n. " + ATAS_NAMA + ":"),
                tfDana,
                new Label("Setelah membayar, kirim bukti ke petugas lewat WhatsApp."),
                btnWa);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Pembayaran");
        alert.setHeaderText(null);
        alert.getDialogPane().setContent(isi);
        alert.showAndWait();
    }

    private String teksInfoWarga(Warga w) {
        String teks = "Username    : " + w.getUsername() + "\n"
                + "Saldo poin  : " + w.getSaldoPoin() + "\n"
                + "Langganan   : " + w.getStatusPaket();
        if (w.isAktif()) {
            teks += "\nAktif sampai: " + w.getTanggalBerakhir();
        }
        return teks;
    }

    // ================= LAYAR PETUGAS =================

    private void tampilkanPetugas() {
        Label judul = new Label("Ecopoint - Dashboard Petugas");
        judul.setFont(Font.font("System", FontWeight.BOLD, 24));
        Label petunjuk = new Label("Login sebagai " + Ecopoint.petugas.getNama()
                + ". Pilih satu warga di tabel, lalu pakai tab di sebelah kanan.");
        Button btnLogout = new Button("Logout");
        btnLogout.setOnAction(e -> tampilkanLogin());
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox atas = new HBox(10, new VBox(6, judul, petunjuk), spacer, btnLogout);
        atas.setPadding(new Insets(0, 0, 12, 0));

        // tabel warga
        tabel = new TableView<>();
        tabel.getColumns().addAll(
                kolom("Nama", 140, Warga::getNama),
                kolom("Username", 100, Warga::getUsername),
                kolom("Paket", 170, Warga::getStatusPaket),
                kolom("Saldo Poin", 80, w -> String.valueOf(w.getSaldoPoin())));
        tabel.setPlaceholder(new Label("Belum ada warga terdaftar"));

        // tab konfirmasi pembayaran
        Button btnKonfirmasi = new Button("Konfirmasi Pembayaran");
        btnKonfirmasi.setOnAction(e -> jalankan(() -> {
            Warga warga = wargaTerpilih();
            Ecopoint.petugas.konfirmasiPembayaran(warga, Ecopoint.kas);
            segarkan();
            info("Pembayaran dikonfirmasi.\nSaldo poin " + warga.getNama() + ": " + warga.getSaldoPoin());
        }));
        VBox tabKonfirmasi = new VBox(12,
                new Label("Pilih warga yang menunggu pembayaran di tabel."), btnKonfirmasi);
        tabKonfirmasi.setPadding(new Insets(20));

        // tab catat setoran
        ComboBox<String> cbJenis = new ComboBox<>();
        for (Stok s : Ecopoint.daftarStok) {
            cbJenis.getItems().add(s.getJenis());
        }
        cbJenis.getSelectionModel().selectFirst();
        TextField tfBerat = new TextField();
        tfBerat.setPromptText("Contoh: 2.5");
        Button btnSetoran = new Button("Catat Setoran");
        btnSetoran.setOnAction(e -> jalankan(() -> {
            Warga warga = wargaTerpilih();
            Stok stok = Ecopoint.daftarStok[cbJenis.getSelectionModel().getSelectedIndex()];
            double berat = Double.parseDouble(tfBerat.getText().trim());
            Ecopoint.petugas.jemput(warga, stok, berat);
            tfBerat.clear();
            segarkan();
            info("Setoran dicatat.\nStok " + stok.getJenis() + ": " + stok.getJumlahKg() + " kg");
        }));
        GridPane tabSetoran = susunForm(new String[] { "Jenis sampah", "Berat (kg)" },
                new Control[] { cbJenis, tfBerat }, btnSetoran);

        // tab tukar poin
        TextField tfPoin = new TextField();
        tfPoin.setPromptText("Jumlah poin");
        Button btnTukar = new Button("Tukar Poin");
        btnTukar.setOnAction(e -> jalankan(() -> {
            Warga warga = wargaTerpilih();
            int poin = Integer.parseInt(tfPoin.getText().trim());
            Ecopoint.petugas.tukarPoin(warga, poin, Ecopoint.kas);
            tfPoin.clear();
            segarkan();
            info("Uang diberikan Rp" + poin + "\nSisa poin: " + warga.getSaldoPoin());
        }));
        GridPane tabPoin = susunForm(new String[] { "Jumlah poin" },
                new Control[] { tfPoin }, btnTukar);

        // tab laporan
        areaLaporan = new TextArea();
        areaLaporan.setEditable(false);
        VBox tabLaporan = new VBox(areaLaporan);
        tabLaporan.setPadding(new Insets(10));
        VBox.setVgrow(areaLaporan, Priority.ALWAYS);

        TabPane tab = new TabPane();
        tab.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tab.getTabs().addAll(
                new Tab("Konfirmasi", tabKonfirmasi),
                new Tab("Catat Setoran", tabSetoran),
                new Tab("Tukar Poin", tabPoin),
                new Tab("Laporan", tabLaporan));

        SplitPane tengah = new SplitPane(tabel, tab);
        tengah.setDividerPositions(0.55);

        lblFooter = new Label();
        lblFooter.setPadding(new Insets(10, 0, 0, 0));

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(16));
        root.setTop(atas);
        root.setCenter(tengah);
        root.setBottom(lblFooter);

        segarkan();
        tampilkan(root, 1000, 560);
    }

    private Warga wargaTerpilih() throws InputTidakValidException {
        Warga warga = tabel.getSelectionModel().getSelectedItem();
        if (warga == null) {
            throw new InputTidakValidException("Pilih satu warga di tabel dulu!");
        }
        return warga;
    }

    // Memperbarui tabel, footer, laporan, lalu menyimpan data ke file
    private void segarkan() {
        int terpilih = tabel.getSelectionModel().getSelectedIndex();
        tabel.getItems().setAll(Ecopoint.daftarWarga);
        tabel.refresh();
        if (terpilih >= 0 && terpilih < tabel.getItems().size()) {
            tabel.getSelectionModel().select(terpilih);
        }

        double totalKg = 0;
        String stok = "";
        for (Stok s : Ecopoint.daftarStok) {
            totalKg += s.getJumlahKg();
            stok += s.getJenis() + ": " + s.getJumlahKg() + " kg\n";
        }
        lblFooter.setText("Total warga: " + Ecopoint.daftarWarga.size()
                + "   |   Total sampah: " + totalKg + " kg");
        areaLaporan.setText(Ecopoint.kas.getLaporan() + "\n\nStok sampah:\n" + stok);

        Ecopoint.simpan();
    }

    // ================= FUNGSI BANTU =================

    private GridPane susunForm(String[] label, Control[] isian, Button tombol) {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setPadding(new Insets(20));
        for (int i = 0; i < label.length; i++) {
            isian[i].setPrefWidth(260);
            grid.add(new Label(label[i]), 0, i);
            grid.add(isian[i], 1, i);
        }
        grid.add(tombol, 1, label.length);
        return grid;
    }

    private TableColumn<Warga, String> kolom(String judul, double lebar, Function<Warga, String> isi) {
        TableColumn<Warga, String> k = new TableColumn<>(judul);
        k.setPrefWidth(lebar);
        k.setCellValueFactory(d -> new SimpleStringProperty(isi.apply(d.getValue())));
        return k;
    }

    private void jalankan(Aksi aksi) {
        try {
            aksi.jalan();
        } catch (NumberFormatException e) {
            peringatan("Input harus berupa angka!");
        } catch (Exception e) {
            peringatan(e.getMessage());
        }
    }

    private void peringatan(String pesan) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Peringatan");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    private void info(String pesan) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Informasi");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}