package com.mycompany.ecopoint;

import java.io.Serializable;

public abstract class User implements Serializable {
    private String username;
    private String password;
    private String nama;

    public User(String username, String password, String nama) {
        this.username = username;
        this.password = password;
        this.nama = nama;
    }

    public String getUsername() { return username; }
    public String getNama() { return nama; }

    public boolean login(String username, String password) {
        return this.username.equalsIgnoreCase(username) && this.password.equals(password);
    }

    public abstract String getPeran();
}