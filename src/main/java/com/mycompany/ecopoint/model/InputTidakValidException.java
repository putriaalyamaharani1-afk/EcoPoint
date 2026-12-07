package com.mycompany.ecopoint.model;

/**
 * Exception untuk pelanggaran aturan input atau aturan bisnis.
 * Semua kesalahan memakai class ini, hanya pesannya yang berbeda.
 */
public class InputTidakValidException extends Exception {

    /**
     * @param pesan penjelasan kesalahan yang ditampilkan ke pengguna
     */
    public InputTidakValidException(String pesan) {
        super(pesan);
    }
}