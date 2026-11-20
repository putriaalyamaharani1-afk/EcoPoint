package com.mycompany.ecopoint;

import java.io.Serializable;

public class Kas implements Serializable {
    private int pemasukanLangganan = 0;
    private int poinDicairkan = 0;

    public void catatLangganan(int jumlah) { pemasukanLangganan += jumlah; }
    public void catatPoinDicairkan(int poin) { poinDicairkan += poin; }

    public String getLaporan() {
        return "Pemasukan langganan : Rp" + pemasukanLangganan + "\n"
             + "Poin dicairkan      : Rp" + poinDicairkan + "\n"
             + "Saldo kas           : Rp" + (pemasukanLangganan - poinDicairkan);
    }
}