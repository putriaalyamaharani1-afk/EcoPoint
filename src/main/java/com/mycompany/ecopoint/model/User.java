package com.mycompany.ecopoint.model;

import java.io.Serializable;

/**
 * Kerangka akun pengguna. Class abstract yang diwarisi {@link Warga} dan {@link Petugas}.
 */
public abstract class User implements Serializable {
    private final String username;
    private final String password;
    private final String nama;

    /**
     * @param username username unik akun
     * @param password password akun
     * @param nama nama lengkap pemilik akun
     */
    public User(String username, String password, String nama) {
        this.username = username;
        this.password = password;
        this.nama = nama;
    }

    /** @return username akun */
    public String getUsername() {
        return username;
    }

    /** @return nama lengkap pemilik akun */
    public String getNama() {
        return nama;
    }

    /**
     * Mencocokkan kredensial. Username tidak membedakan huruf besar/kecil, password dibedakan.
     *
     * @param usernameInput username yang diketik pengguna
     * @param passwordInput password yang diketik pengguna
     * @return true jika username dan password cocok
     */
    public boolean login(String usernameInput, String passwordInput) {
        return username.equalsIgnoreCase(usernameInput) && password.equals(passwordInput);
    }

    /** @return nama peran akun, misalnya "Warga" atau "Petugas" */
    public abstract String getPeran();
}