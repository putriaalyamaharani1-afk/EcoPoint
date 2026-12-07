package com.mycompany.ecopoint.controller;

import com.mycompany.ecopoint.model.BankSampah;
import com.mycompany.ecopoint.model.InputTidakValidException;
import com.mycompany.ecopoint.model.Petugas;
import com.mycompany.ecopoint.model.User;
import com.mycompany.ecopoint.model.Warga;
import com.mycompany.ecopoint.view.DaftarView;
import com.mycompany.ecopoint.view.LoginView;
import com.mycompany.ecopoint.view.Tema;
import javafx.application.HostServices;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/** Pengendali utama: navigasi antar layar, login, dan pendaftaran. */
public class AppController {
    private static final double LEBAR_LOGIN = 480;
    private static final double TINGGI_LOGIN = 440;
    private static final double TINGGI_DAFTAR = 480;

    private final Stage stage;
    private final BankSampah bank;
    private final HostServices hostServices;

    /** Aksi tombol yang boleh melempar exception. */
    public interface Aksi {
        /** @throws Exception jika aturan dilanggar atau input salah */
        void jalan() throws Exception;
    }

    /**
     * @param stage jendela utama aplikasi
     * @param bank model data dan logika bisnis
     * @param hostServices layanan untuk membuka tautan di browser
     */
    public AppController(Stage stage, BankSampah bank, HostServices hostServices) {
        this.stage = stage;
        this.bank = bank;
        this.hostServices = hostServices;
    }

    /**
     * Menjalankan aksi dan menampilkan semua kesalahan sebagai pop-up peringatan.
     *
     * @param aksi aksi yang dijalankan
     */
    public static void jalankan(Aksi aksi) {
        try {
            aksi.jalan();
        } catch (NumberFormatException e) {
            Tema.peringatan("Input harus berupa angka!");
        } catch (Exception e) {
            Tema.peringatan(e.getMessage());
        }
    }

    /** Membuka jendela dan menampilkan layar login. */
    public void mulai() {
        stage.setTitle("Ecopoint");
        stage.setOnCloseRequest(e -> bank.simpan());
        tampilkanLogin();
        stage.show();
    }

    /**
     * Memasang layar baru ke jendela.
     *
     * @param root tampilan yang dipasang
     * @param lebar lebar jendela
     * @param tinggi tinggi jendela
     */
    public void tampilkan(Parent root, double lebar, double tinggi) {
        stage.setScene(new Scene(root, lebar, tinggi));
        stage.sizeToScene();
        stage.centerOnScreen();
    }

    /** Menampilkan layar login. */
    public void tampilkanLogin() {
        LoginView view = new LoginView();
        view.getBtnLogin().setOnAction(e -> jalankan(() -> prosesLogin(view)));
        view.getBtnDaftar().setOnAction(e -> tampilkanDaftar());
        tampilkan(view.getRoot(), LEBAR_LOGIN, TINGGI_LOGIN);
    }

    /** Menampilkan layar pendaftaran warga. */
    public void tampilkanDaftar() {
        DaftarView view = new DaftarView();
        view.getBtnDaftar().setOnAction(e -> jalankan(() -> prosesDaftar(view)));
        view.getBtnKembali().setOnAction(e -> tampilkanLogin());
        tampilkan(view.getRoot(), LEBAR_LOGIN, TINGGI_DAFTAR);
    }

    private void prosesLogin(LoginView view) throws InputTidakValidException {
        User user = bank.login(view.getUsername(), view.getPassword());
        if (user instanceof Petugas) {
            new PetugasController(this, bank).tampilkan();
        } else {
            new WargaController(this, bank, (Warga) user, hostServices).tampilkan();
        }
    }

    private void prosesDaftar(DaftarView view) throws InputTidakValidException {
        bank.daftarkanWarga(view.getNama(), view.getUsername(), view.getPassword());
        Tema.info("Pendaftaran berhasil. Silakan login.");
        tampilkanLogin();
    }
}