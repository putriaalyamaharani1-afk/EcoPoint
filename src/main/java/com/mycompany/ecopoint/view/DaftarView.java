package com.mycompany.ecopoint.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Control;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

/** Tampilan pendaftaran akun warga. */
public class DaftarView {
    private static final double UKURAN_JUDUL = 24;
    private static final double JARAK = 12;
    private static final double PADDING = 24;

    private final TextField tfNama = new TextField();
    private final TextField tfUsername = new TextField();
    private final PasswordField pfPassword = new PasswordField();
    private final Button btnDaftar = Tema.tombol("Daftar");
    private final Button btnKembali = Tema.tombolAlt("Kembali ke Login");
    private final VBox root;

    /** Membuat tampilan pendaftaran. */
    public DaftarView() {
        VBox kartu = new VBox(Tema.form(new String[] { "Nama lengkap", "Username", "Password" },
                new Control[] { tfNama, tfUsername, pfPassword }, btnDaftar));
        kartu.setStyle(Tema.KARTU);

        root = new VBox(JARAK, Tema.judul("Daftar Akun Warga", UKURAN_JUDUL), kartu, btnKembali);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(PADDING));
        root.setStyle(Tema.LATAR);
    }

    /** @return komponen induk tampilan */
    public Parent getRoot() {
        return root;
    }

    /** @return nama lengkap yang diketik */
    public String getNama() {
        return tfNama.getText().trim();
    }

    /** @return username yang diketik */
    public String getUsername() {
        return tfUsername.getText().trim();
    }

    /** @return password yang diketik */
    public String getPassword() {
        return pfPassword.getText();
    }

    /** @return tombol Daftar */
    public Button getBtnDaftar() {
        return btnDaftar;
    }

    /** @return tombol kembali ke login */
    public Button getBtnKembali() {
        return btnKembali;
    }
}