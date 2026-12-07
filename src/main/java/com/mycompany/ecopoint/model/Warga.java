package com.mycompany.ecopoint.model;

import java.time.LocalDate;

/** Akun warga (pelanggan): menyimpan saldo poin dan status langganan. */
public class Warga extends User {
    /** Batas minimal poin yang boleh ditukar menjadi uang. */
    public static final int MINIMAL_TUKAR = 5000;

    private static int totalWarga = 0;

    private int saldoPoin;
    private Paket paket;
    private Paket paketMenunggu;
    private LocalDate tanggalBerakhir;

    /**
     * @param username username unik warga
     * @param password password warga
     * @param nama nama lengkap warga
     */
    public Warga(String username, String password, String nama) {
        super(username, password, nama);
        totalWarga++;
    }

    /** @return jumlah warga yang sudah dibuat */
    public static int getTotalWarga() {
        return totalWarga;
    }

    /** Mengatur ulang penghitung setelah data dimuat dari file. */
    static void aturTotalWarga(int jumlah) {
        totalWarga = jumlah;
    }

    /** @return saldo poin warga */
    public int getSaldoPoin() {
        return saldoPoin;
    }

    /** @return paket yang dipilih dan menunggu konfirmasi petugas, atau null */
    public Paket getPaketMenunggu() {
        return paketMenunggu;
    }

    /** @return tanggal terakhir langganan berlaku, atau null jika belum pernah aktif */
    public LocalDate getTanggalBerakhir() {
        return tanggalBerakhir;
    }

    /** @return true jika langganan sedang aktif */
    public boolean isAktif() {
        return paket != null && !LocalDate.now().isAfter(tanggalBerakhir);
    }

    /**
     * Memilih paket. Langganan baru aktif setelah petugas mengonfirmasi pembayaran.
     *
     * @param paketBaru paket yang dipilih
     * @throws InputTidakValidException jika langganan masih aktif
     */
    public void pilihPaket(Paket paketBaru) throws InputTidakValidException {
        if (isAktif()) {
            throw new InputTidakValidException("Langganan kamu masih aktif!");
        }
        paketMenunggu = paketBaru;
    }

    /**
     * Mengaktifkan paket yang menunggu dan menambahkan bonus poin ke saldo.
     *
     * @throws InputTidakValidException jika tidak ada paket yang menunggu pembayaran
     */
    public void aktifkanPaket() throws InputTidakValidException {
        if (paketMenunggu == null) {
            throw new InputTidakValidException("Tidak ada pembayaran yang menunggu!");
        }
        paket = paketMenunggu;
        paketMenunggu = null;
        tanggalBerakhir = LocalDate.now().plusDays(paket.getDurasi());
        saldoPoin += paket.getBonusPoin();
    }

    /**
     * Mengurangi saldo poin untuk ditukar menjadi uang (1 poin = Rp1).
     *
     * @param poin jumlah poin yang ditukar
     * @throws InputTidakValidException jika kurang dari minimal penukaran atau melebihi saldo
     */
    public void tukarPoin(int poin) throws InputTidakValidException {
        if (poin < MINIMAL_TUKAR) {
            throw new InputTidakValidException("Minimal penukaran " + MINIMAL_TUKAR + " poin!");
        }
        if (poin > saldoPoin) {
            throw new InputTidakValidException("Saldo poin tidak cukup! Saldo: " + saldoPoin);
        }
        saldoPoin -= poin;
    }

    /** @return teks status langganan: Aktif, Menunggu bayar, Kedaluwarsa, atau Belum ada */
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

    @Override
    public String getPeran() {
        return "Warga";
    }
}