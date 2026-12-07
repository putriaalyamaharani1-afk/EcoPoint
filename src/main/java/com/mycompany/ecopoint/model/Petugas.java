package com.mycompany.ecopoint.model;

/** Akun petugas: menjalankan konfirmasi pembayaran, penjemputan sampah, dan penukaran poin. */
public class Petugas extends User {

    /**
     * @param username username petugas
     * @param password password petugas
     * @param nama nama petugas
     */
    public Petugas(String username, String password, String nama) {
        super(username, password, nama);
    }

    /**
     * Mengonfirmasi pembayaran: langganan warga aktif, bonus poin masuk, uang tercatat di kas.
     *
     * @param warga warga yang pembayarannya dikonfirmasi
     * @param kas kas bank sampah
     * @throws InputTidakValidException jika warga tidak punya paket yang menunggu pembayaran
     */
    public void konfirmasiPembayaran(Warga warga, Kas kas) throws InputTidakValidException {
        Paket paketDibayar = warga.getPaketMenunggu();
        warga.aktifkanPaket();
        kas.catatLangganan(paketDibayar.getHarga());
    }

    /**
     * Mencatat penjemputan sampah. Hanya menambah stok, tidak memberi poin.
     *
     * @param warga warga yang sampahnya dijemput
     * @param stok stok jenis sampah yang bertambah
     * @param beratKg berat sampah dalam kilogram
     * @throws InputTidakValidException jika langganan tidak aktif atau berat nol/negatif
     */
    public void jemput(Warga warga, Stok stok, double beratKg) throws InputTidakValidException {
        if (!warga.isAktif()) {
            throw new InputTidakValidException("Langganan tidak aktif, jemputan ditolak!");
        }
        if (beratKg <= 0) {
            throw new InputTidakValidException("Berat tidak boleh nol atau negatif!");
        }
        stok.tambah(beratKg);
    }

    /**
     * Memproses penukaran poin warga menjadi uang (1 poin = Rp1) dan mencatatnya di kas.
     *
     * @param warga warga yang menukar poin
     * @param poin jumlah poin yang ditukar
     * @param kas kas bank sampah
     * @throws InputTidakValidException jika poin kurang dari minimal atau melebihi saldo
     */
    public void tukarPoin(Warga warga, int poin, Kas kas) throws InputTidakValidException {
        warga.tukarPoin(poin);
        kas.catatPoinDicairkan(poin);
    }

    @Override
    public String getPeran() {
        return "Petugas";
    }
}