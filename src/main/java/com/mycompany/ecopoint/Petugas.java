package com.mycompany.ecopoint;

public class Petugas extends User {

    public Petugas(String username, String password, String nama) {
        super(username, password, nama);
    }

    @Override
    public String getPeran() { return "Petugas"; }

    public void konfirmasiPembayaran(Warga warga, Kas kas) throws InputTidakValidException {
        Paket paket = warga.getPaketMenunggu();
        warga.aktifkanPaket();               // melempar exception jika tidak ada yang menunggu
        kas.catatLangganan(paket.getHarga());
    }

    // Jemput sampah: hanya untuk langganan aktif, stok bertambah, tidak ada poin
    public void jemput(Warga warga, Stok stok, double beratKg) throws InputTidakValidException {
        if (!warga.isAktif()) {
            throw new InputTidakValidException("Langganan tidak aktif, jemputan ditolak!");
        }
        if (beratKg <= 0) {
            throw new InputTidakValidException("Berat tidak boleh nol atau negatif!");
        }
        stok.tambah(beratKg);
    }

    // 1 poin = Rp1
    public void tukarPoin(Warga warga, int poin, Kas kas) throws InputTidakValidException {
        warga.tukarPoin(poin);
        kas.catatPoinDicairkan(poin);
    }
}