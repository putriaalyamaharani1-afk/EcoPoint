package com.mycompany.ecopoint.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

/** Tampilan login satu pintu untuk warga dan petugas. */
public class LoginView {
    private static final double UKURAN_JUDUL = 32;
    private static final double JARAK = 10;
    private static final double PADDING = 24;

    private final TextField tfUsername = new TextField();
    private final PasswordField pfPassword = new PasswordField();
    private final Button btnLogin = Tema.tombol("Login");
    private final Button btnDaftar = Tema.tombolAlt("Daftar Akun Warga");
    private final VBox root;

    /** Membuat tampilan login. */
    public LoginView() {
        VBox kartu = new VBox(Tema.form(new String[] { "Username", "Password" },
                new Control[] { tfUsername, pfPassword }, btnLogin));
        kartu.setStyle(Tema.KARTU);

        root = new VBox(JARAK, Tema.judul("Ecopoint", UKURAN_JUDUL), new Label("Bank Sampah Digital"),
                kartu, new Label("Belum punya akun?"), btnDaftar);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(PADDING));
        root.setStyle(Tema.LATAR);
    }

    /** @return komponen induk tampilan */
    public Parent getRoot() {
        return root;
    }

    /** @return username yang diketik (tanpa spasi di ujung) */
    public String getUsername() {
        return tfUsername.getText().trim();
    }

    /** @return password yang diketik */
    public String getPassword() {
        return pfPassword.getText();
    }

    /** @return tombol Login */
    public Button getBtnLogin() {
        return btnLogin;
    }

    /** @return tombol menuju pendaftaran */
    public Button getBtnDaftar() {
        return btnDaftar;
    }
}