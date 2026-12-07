package com.mycompany.ecopoint.model;

import java.io.Serializable;

/** Data satu paket langganan jemput sampah. */
public class Paket implements Serializable {
    private final String nama;
    private final int harga;
    private final int durasiHari;
    private final int bonusPoin;

    /**
     * @param nama nama paket
     * @param harga harga paket dalam rupiah
     * @param durasiHari lama langganan dalam hari
     * @param bonusPoin poin bonus yang diterima warga
     */
    public Paket(String nama, int harga, int durasiHari, int bonusPoin) {
        this.nama = nama;
        this.harga = harga;
        this.durasiHari = durasiHari;
        this.bonusPoin = bonusPoin;
    }

    /** @return nama paket */
    public String getNama() {
        return nama;
    }

    /** @return harga paket dalam rupiah */
    public int getHarga() {
        return harga;
    }

    /** @return durasi langganan dalam hari */
    public int getDurasi() {
        return durasiHari;
    }

    /** @return jumlah poin bonus */
    public int getBonusPoin() {
        return bonusPoin;
    }
}