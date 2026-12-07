package com.mycompany.ecopoint.model;

import java.io.Serializable;

/** Stok sampah (dalam kilogram) untuk satu jenis sampah. */
public class Stok implements Serializable {
    private final String jenis;
    private double jumlahKg;

    /** @param jenis nama jenis sampah */
    public Stok(String jenis) {
        this.jenis = jenis;
    }

    /** @return nama jenis sampah */
    public String getJenis() {
        return jenis;
    }

    /** @return jumlah stok dalam kilogram */
    public double getJumlahKg() {
        return jumlahKg;
    }

    /** @param kg berat sampah yang ditambahkan ke stok */
    public void tambah(double kg) {
        jumlahKg += kg;
    }
}