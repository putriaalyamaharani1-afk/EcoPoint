package com.mycompany.ecopoint.view;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

/** Pop-up petunjuk pembayaran via DANA dengan tombol kirim bukti ke WhatsApp. */
public class PembayaranView {
    private static final double JARAK = 10;

    private final Button btnKirimBukti = Tema.tombol("Kirim Bukti ke WhatsApp Petugas");
    private final VBox isi;

    /**
     * @param ringkasan ringkasan paket dan nominal yang harus dibayar
     * @param atasNama nama pemilik rekening DANA
     * @param nomorDana nomor DANA tujuan
     */
    public PembayaranView(String ringkasan, String atasNama, String nomorDana) {
        TextField tfDana = new TextField(nomorDana);
        tfDana.setEditable(false);

        isi = new VBox(JARAK, new Label(ringkasan),
                new Label("Transfer ke DANA a.n. " + atasNama + ":"), tfDana,
                new Label("Setelah membayar, kirim bukti ke petugas lewat WhatsApp."), btnKirimBukti);
    }

    /** @return tombol kirim bukti ke WhatsApp */
    public Button getBtnKirimBukti() {
        return btnKirimBukti;
    }

    /** Menampilkan pop-up dan menunggu sampai ditutup. */
    public void tampilkan() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Pembayaran");
        alert.setHeaderText(null);
        alert.getDialogPane().setContent(isi);
        alert.showAndWait();
    }
}