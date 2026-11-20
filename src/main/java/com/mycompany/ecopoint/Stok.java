package com.mycompany.ecopoint;

import java.io.Serializable;

public class Stok implements Serializable {
    private String jenis;
    private double jumlahKg;

    public Stok(String jenis) {
        this.jenis = jenis;
    }

    public String getJenis() { return jenis; }
    public double getJumlahKg() { return jumlahKg; }

    public void tambah(double kg) { jumlahKg += kg; }
}