package com.mycompany.ecopoint.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.nio.file.Path;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class BankSampahTest {
    private static final int INDEKS_PAKET_TAHUNAN = 2;

    @TempDir
    Path folderSementara;

    private String fileData;
    private BankSampah bank;

    @BeforeEach
    void siapkan() {
        fileData = folderSementara.resolve("data-tes.dat").toString();
        bank = new BankSampah(fileData);
    }

    @Test
    void loginPetugasMengembalikanPetugas() throws InputTidakValidException {
        assertInstanceOf(Petugas.class, bank.login("petugas", "123"));
    }

    @Test
    void loginWargaMengembalikanWarga() throws InputTidakValidException {
        bank.daftarkanWarga("Putria", "putria", "123");

        assertInstanceOf(Warga.class, bank.login("putria", "123"));
    }

    @Test
    void loginPasswordSalahMelemparException() throws InputTidakValidException {
        bank.daftarkanWarga("Putria", "putria", "123");

        assertThrows(InputTidakValidException.class, () -> bank.login("putria", "salah"));
    }

    @Test
    void loginKolomKosongMelemparException() {
        assertThrows(InputTidakValidException.class, () -> bank.login("", ""));
    }

    @Test
    void daftarDenganUsernameKembarMelemparExceptionWalauBedaHurufBesar() throws InputTidakValidException {
        bank.daftarkanWarga("Putria", "putria", "123");

        assertThrows(InputTidakValidException.class,
                () -> bank.daftarkanWarga("Orang Lain", "PUTRIA", "456"));
    }

    @Test
    void daftarDenganUsernamePetugasDitolak() {
        assertThrows(InputTidakValidException.class,
                () -> bank.daftarkanWarga("Palsu", "petugas", "123"));
    }

    @Test
    void daftarDenganKolomKosongDitolak() {
        assertThrows(InputTidakValidException.class, () -> bank.daftarkanWarga("", "abc", "123"));
        assertThrows(InputTidakValidException.class, () -> bank.daftarkanWarga("Abc", "", "123"));
        assertThrows(InputTidakValidException.class, () -> bank.daftarkanWarga("Abc", "abc", ""));
    }

    @Test
    void dataTersimpanDanDapatDimuatKembali() throws InputTidakValidException {
        Warga warga = bank.daftarkanWarga("Putria", "putria", "123");
        warga.pilihPaket(bank.getDaftarPaket()[INDEKS_PAKET_TAHUNAN]);
        bank.getPetugas().konfirmasiPembayaran(warga, bank.getKas());
        bank.simpan();

        BankSampah bankBaru = new BankSampah(fileData);

        assertEquals(1, bankBaru.getDaftarWarga().size());
        Warga dimuat = bankBaru.getDaftarWarga().get(0);
        assertEquals("putria", dimuat.getUsername());
        assertEquals(15000, dimuat.getSaldoPoin());
        assertEquals(300000, bankBaru.getKas().getPemasukanLangganan());
    }
}