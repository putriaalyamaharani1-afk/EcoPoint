package com.mycompany.ecopoint.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WargaTest {
    private static final Paket PAKET_TAHUNAN = new Paket("Tahunan", 300000, 365, 15000);

    private Warga warga;

    @BeforeEach
    void siapkanWarga() {
        warga = new Warga("putria", "123", "Putria");
    }

    private void aktifkanPaketTahunan() throws InputTidakValidException {
        warga.pilihPaket(PAKET_TAHUNAN);
        warga.aktifkanPaket();
    }

    @Test
    void statusBelumAdaSebelumMemilihPaket() {
        assertEquals("Belum ada", warga.getStatusPaket());
        assertFalse(warga.isAktif());
    }

    @Test
    void pilihPaketBelumMengaktifkanLangganan() throws InputTidakValidException {
        warga.pilihPaket(PAKET_TAHUNAN);

        assertFalse(warga.isAktif());
        assertEquals(0, warga.getSaldoPoin());
        assertEquals("Menunggu bayar: Tahunan", warga.getStatusPaket());
    }

    @Test
    void aktifkanPaketMengaktifkanLanggananDanMenambahBonusPoin() throws InputTidakValidException {
        aktifkanPaketTahunan();

        assertTrue(warga.isAktif());
        assertEquals(15000, warga.getSaldoPoin());
    }

    @Test
    void aktifkanPaketTanpaPesananMelemparException() {
        assertThrows(InputTidakValidException.class, () -> warga.aktifkanPaket());
    }

    @Test
    void pilihPaketSaatLanggananAktifMelemparException() throws InputTidakValidException {
        aktifkanPaketTahunan();

        assertThrows(InputTidakValidException.class, () -> warga.pilihPaket(PAKET_TAHUNAN));
    }

    @Test
    void tukarPoinTepatMinimalBerhasil() throws InputTidakValidException {
        aktifkanPaketTahunan();

        warga.tukarPoin(Warga.MINIMAL_TUKAR);

        assertEquals(15000 - Warga.MINIMAL_TUKAR, warga.getSaldoPoin());
    }

    @Test
    void tukarPoinDiBawahMinimalDitolakDanSaldoTetap() throws InputTidakValidException {
        aktifkanPaketTahunan();

        assertThrows(InputTidakValidException.class,
                () -> warga.tukarPoin(Warga.MINIMAL_TUKAR - 1));
        assertEquals(15000, warga.getSaldoPoin());
    }

    @Test
    void tukarPoinNolDitolak() throws InputTidakValidException {
        aktifkanPaketTahunan();

        assertThrows(InputTidakValidException.class, () -> warga.tukarPoin(0));
    }

    @Test
    void tukarPoinMelebihiSaldoDitolak() throws InputTidakValidException {
        aktifkanPaketTahunan();

        assertThrows(InputTidakValidException.class, () -> warga.tukarPoin(15001));
    }
}