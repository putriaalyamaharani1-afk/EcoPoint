package com.mycompany.ecopoint.controller;

import com.mycompany.ecopoint.model.BankSampah;
import com.mycompany.ecopoint.model.InputTidakValidException;
import com.mycompany.ecopoint.model.Petugas;
import com.mycompany.ecopoint.model.Stok;
import com.mycompany.ecopoint.model.Warga;
import com.mycompany.ecopoint.view.PetugasView;
import com.mycompany.ecopoint.view.Tema;
import java.util.ArrayList;
import java.util.List;

/** Pengendali layar petugas: konfirmasi pembayaran, setoran sampah, tukar poin, laporan. */
public class PetugasController {
    private static final double LEBAR = 1000;
    private static final double TINGGI = 560;

    private final AppController app;
    private final BankSampah bank;
    private final Petugas petugas;
    private final PetugasView view;

    /**
     * @param app pengendali utama untuk navigasi
     * @param bank model data dan logika bisnis
     */
    public PetugasController(AppController app, BankSampah bank) {
        this.app = app;
        this.bank = bank;
        this.petugas = bank.getPetugas();
        this.view = new PetugasView(petugas.getPeran() + ": " + petugas.getNama(), buatNamaJenis());
        view.getBtnKonfirmasi().setOnAction(e -> AppController.jalankan(this::konfirmasiPembayaran));
        view.getBtnSetoran().setOnAction(e -> AppController.jalankan(this::catatSetoran));
        view.getBtnTukar().setOnAction(e -> AppController.jalankan(this::tukarPoin));
        view.getBtnLogout().setOnAction(e -> app.tampilkanLogin());
        segarkan();
    }

    /** Menampilkan layar petugas. */
    public void tampilkan() {
        app.tampilkan(view.getRoot(), LEBAR, TINGGI);
    }

    private List<String> buatNamaJenis() {
        List<String> nama = new ArrayList<>();
        for (Stok stok : bank.getDaftarStok()) {
            nama.add(stok.getJenis());
        }
        return nama;
    }

    private Warga wargaTerpilih() throws InputTidakValidException {
        Warga warga = view.getWargaTerpilih();
        if (warga == null) {
            throw new InputTidakValidException("Pilih satu warga di tabel dulu!");
        }
        return warga;
    }

    private void konfirmasiPembayaran() throws InputTidakValidException {
        Warga warga = wargaTerpilih();
        petugas.konfirmasiPembayaran(warga, bank.getKas());
        segarkan();
        Tema.info("Pembayaran dikonfirmasi.\nSaldo poin " + warga.getNama() + ": " + warga.getSaldoPoin());
    }

    private void catatSetoran() throws InputTidakValidException {
        Warga warga = wargaTerpilih();
        Stok stok = bank.getDaftarStok()[view.getIndeksJenis()];
        double beratKg = Double.parseDouble(view.getBeratTeks());
        petugas.jemput(warga, stok, beratKg);
        view.kosongkanBerat();
        segarkan();
        Tema.info("Setoran dicatat.\nStok " + stok.getJenis() + ": " + stok.getJumlahKg() + " kg");
    }

    private void tukarPoin() throws InputTidakValidException {
        Warga warga = wargaTerpilih();
        int poin = Integer.parseInt(view.getPoinTeks());
        petugas.tukarPoin(warga, poin, bank.getKas());
        view.kosongkanPoin();
        segarkan();
        Tema.info("Uang diberikan Rp" + poin + "\nSisa poin: " + warga.getSaldoPoin());
    }

    private void segarkan() {
        view.tampilkanWarga(bank.getDaftarWarga());
        view.setRingkasan("Total warga: " + Warga.getTotalWarga()
                + "   |   Total sampah: " + bank.getTotalSampahKg() + " kg");
        view.setLaporan(bank.getKas().getLaporan() + "\n\nStok sampah:\n" + bank.getRingkasanStok());
        bank.simpan();
    }
}