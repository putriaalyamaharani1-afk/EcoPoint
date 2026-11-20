package com.mycompany.ecopoint;

import java.io.Serializable;

public class Paket implements Serializable {
    private String nama;
    private int harga;
    private int durasi;     // dalam hari
    private int bonusPoin;

    public Paket(String nama, int harga, int durasi, int bonusPoin) {
        this.nama = nama;
        this.harga = harga;
        this.durasi = durasi;
        this.bonusPoin = bonusPoin;
    }

    public String getNama() { return nama; }
    public int getHarga() { return harga; }
    public int getDurasi() { return durasi; }
    public int getBonusPoin() { return bonusPoin; }
}