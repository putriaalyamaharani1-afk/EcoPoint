package com.mycompany.ecopoint.model;

import java.io.Serializable;

/** Kas bank sampah: uang masuk dari langganan dikurangi poin yang dicairkan. */
public class Kas implements Serializable {
    private int pemasukanLangganan = 0;
    private int poinDicairkan = 0;

    /** @param jumlah uang langganan yang masuk (rupiah) */
    public void catatLangganan(int jumlah) {
        pemasukanLangganan += jumlah;
    }

    /** @param poin jumlah poin yang dicairkan (1 poin = Rp1) */
    public void catatPoinDicairkan(int poin) {
        poinDicairkan += poin;
    }

    /** @return total pemasukan dari langganan */
    public int getPemasukanLangganan() {
        return pemasukanLangganan;
    }

    /** @return total poin yang sudah dicairkan */
    public int getPoinDicairkan() {
        return poinDicairkan;
    }

    /** @return saldo kas: pemasukan langganan dikurangi poin dicairkan */
    public int getSaldo() {
        return pemasukanLangganan - poinDicairkan;
    }

    /** @return teks laporan kas tiga baris */
    public String getLaporan() {
        return "Pemasukan langganan : Rp" + pemasukanLangganan + "\n"
             + "Poin dicairkan      : Rp" + poinDicairkan + "\n"
             + "Saldo kas           : Rp" + getSaldo();
    }
}