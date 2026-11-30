package com.mycompany.ecopoint;

import java.time.LocalDate;

public class Warga extends User {
    private int saldoPoin;
    private Paket paket;             // paket yang aktif / pernah aktif
    private Paket paketMenunggu;     // paket yang dipilih, menunggu konfirmasi petugas
    private LocalDate tanggalBerakhir;

    public static int totalWarga = 0;
    
    public static final int MINIMAL_TUKAR = 5000;

    public Warga(String username, String password, String nama) {
        super(username, password, nama);
        totalWarga++;
    }

    public int getSaldoPoin() { return saldoPoin; }
    public Paket getPaketMenunggu() { return paketMenunggu; }
    public LocalDate getTanggalBerakhir() { return tanggalBerakhir; }

    public boolean isAktif() {
        return paket != null && !LocalDate.now().isAfter(tanggalBerakhir);
    }

    // Dipanggil warga: memilih paket (belum aktif sebelum petugas konfirmasi)
    public void pilihPaket(Paket paketBaru) throws InputTidakValidException {
        if (isAktif()) {
            throw new InputTidakValidException("Langganan kamu masih aktif!");
        }
        paketMenunggu = paketBaru;
    }

    // Dipanggil saat petugas mengonfirmasi pembayaran: langganan aktif, bonus poin masuk
    public void aktifkanPaket() throws InputTidakValidException {
        if (paketMenunggu == null) {
            throw new InputTidakValidException("Tidak ada pembayaran yang menunggu!");
        }
        paket = paketMenunggu;
        paketMenunggu = null;
        tanggalBerakhir = LocalDate.now().plusDays(paket.getDurasi());
        saldoPoin += paket.getBonusPoin();
    }

        public void tukarPoin(int poin) throws InputTidakValidException {
        if (poin < MINIMAL_TUKAR) {
            throw new InputTidakValidException("Minimal penukaran " + MINIMAL_TUKAR + " poin!");
        }
        if (poin > saldoPoin) {
            throw new InputTidakValidException("Saldo poin tidak cukup! Saldo: " + saldoPoin);
        }
        saldoPoin -= poin;
    }

    public String getStatusPaket() {
        if (isAktif()) {
            return paket.getNama() + " (Aktif)";
        }
        if (paketMenunggu != null) {
            return "Menunggu bayar: " + paketMenunggu.getNama();
        }
        if (paket != null) {
            return paket.getNama() + " (Kedaluwarsa)";
        }
        return "Belum ada";
    }

    @Override // hanya bisa di akses di dalam clas turunan
    public String getPeran() { return "Warga"; }
}