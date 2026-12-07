package com.mycompany.ecopoint.controller;

import com.mycompany.ecopoint.model.BankSampah;
import com.mycompany.ecopoint.model.InputTidakValidException;
import com.mycompany.ecopoint.model.Paket;
import com.mycompany.ecopoint.model.Warga;
import com.mycompany.ecopoint.view.PembayaranView;
import com.mycompany.ecopoint.view.WargaView;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import javafx.application.HostServices;

/** Pengendali layar warga: pilih paket dan petunjuk pembayaran. */
public class WargaController {
    private static final double LEBAR = 520;
    private static final double TINGGI = 420;

    // Data pembayaran (GANTI jika perlu): WhatsApp diawali 62 tanpa 0 dan tanpa +
    private static final String NOMOR_WA = "6285381484415";
    private static final String NOMOR_DANA = "085381484415";
    private static final String ATAS_NAMA = "Putria Alya Maharani";

    private final AppController app;
    private final BankSampah bank;
    private final Warga warga;
    private final HostServices hostServices;
    private final WargaView view;

    /**
     * @param app pengendali utama untuk navigasi
     * @param bank model data dan logika bisnis
     * @param warga warga yang sedang login
     * @param hostServices layanan untuk membuka tautan WhatsApp
     */
    public WargaController(AppController app, BankSampah bank, Warga warga, HostServices hostServices) {
        this.app = app;
        this.bank = bank;
        this.warga = warga;
        this.hostServices = hostServices;
        this.view = new WargaView(warga.getNama(), buatOpsiPaket());
        view.setInfo(buatTeksInfo());
        view.getBtnPilih().setOnAction(e -> AppController.jalankan(this::pilihPaket));
        view.getBtnLogout().setOnAction(e -> app.tampilkanLogin());
    }

    /** Menampilkan layar warga. */
    public void tampilkan() {
        app.tampilkan(view.getRoot(), LEBAR, TINGGI);
    }

    private List<String> buatOpsiPaket() {
        List<String> opsi = new ArrayList<>();
        for (Paket paket : bank.getDaftarPaket()) {
            opsi.add(paket.getNama() + " - Rp" + paket.getHarga() + " (" + paket.getDurasi()
                    + " hari, bonus " + paket.getBonusPoin() + " poin)");
        }
        return opsi;
    }

    private String buatTeksInfo() {
        String teks = "Username    : " + warga.getUsername() + "\n"
                + "Saldo poin  : " + warga.getSaldoPoin() + "\n"
                + "Langganan   : " + warga.getStatusPaket();
        if (warga.isAktif()) {
            teks += "\nAktif sampai: " + warga.getTanggalBerakhir();
        }
        return teks;
    }

    private void pilihPaket() throws InputTidakValidException {
        Paket paket = bank.getDaftarPaket()[view.getIndeksPaket()];
        warga.pilihPaket(paket);
        bank.simpan();
        view.setInfo(buatTeksInfo());
        tampilkanPembayaran(paket);
    }

    private void tampilkanPembayaran(Paket paket) {
        PembayaranView pembayaran = new PembayaranView(
                "Paket " + paket.getNama() + " - bayar Rp" + paket.getHarga(), ATAS_NAMA, NOMOR_DANA);
        pembayaran.getBtnKirimBukti().setOnAction(
                e -> hostServices.showDocument(buatTautanWhatsApp(paket)));
        pembayaran.tampilkan();
    }

    private String buatTautanWhatsApp(Paket paket) {
        String pesan = "Halo petugas Ecopoint, saya " + warga.getNama()
                + " (username: " + warga.getUsername() + ") sudah membayar paket "
                + paket.getNama() + " Rp" + paket.getHarga()
                + " lewat DANA. Mohon dikonfirmasi. Bukti pembayaran saya lampirkan.";
        return "https://wa.me/" + NOMOR_WA + "?text="
                + URLEncoder.encode(pesan, StandardCharsets.UTF_8).replace("+", "%20");
    }
}