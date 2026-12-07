package com.mycompany.ecopoint.view;

import java.util.List;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/** Tampilan layar warga: info akun dan pemilihan paket langganan. */
public class WargaView {
    private static final double UKURAN_JUDUL = 22;
    private static final double JARAK = 14;
    private static final double PADDING = 20;
    private static final double LEBAR_PILIHAN_PAKET = 380;

    private final Label lblInfo = new Label();
    private final ComboBox<String> cbPaket = new ComboBox<>();
    private final Button btnPilih = Tema.tombol("Pilih Paket");
    private final Button btnLogout = Tema.tombolAlt("Logout");
    private final VBox root;

    /**
     * @param namaWarga nama warga untuk sapaan
     * @param opsiPaket teks pilihan paket yang ditampilkan
     */
    public WargaView(String namaWarga, List<String> opsiPaket) {
        Label judul = new Label("Halo, " + namaWarga);
        judul.setFont(Font.font("System", FontWeight.BOLD, UKURAN_JUDUL));
        judul.setStyle(Tema.TEKS_PUTIH);

        lblInfo.setStyle(Tema.KARTU);
        lblInfo.setMaxWidth(Double.MAX_VALUE);

        cbPaket.getItems().addAll(opsiPaket);
        cbPaket.getSelectionModel().selectFirst();
        cbPaket.setPrefWidth(LEBAR_PILIHAN_PAKET);

        root = new VBox(JARAK, Tema.header(judul, btnLogout), lblInfo,
                new Label("Pilih paket langganan:"), cbPaket, btnPilih);
        root.setPadding(new Insets(PADDING));
        root.setStyle(Tema.LATAR);
    }

    /** @return komponen induk tampilan */
    public Parent getRoot() {
        return root;
    }

    /** @param teks isi kartu info (username, saldo, status langganan) */
    public void setInfo(String teks) {
        lblInfo.setText(teks);
    }

    /** @return nomor urut paket yang dipilih (mulai dari 0) */
    public int getIndeksPaket() {
        return cbPaket.getSelectionModel().getSelectedIndex();
    }

    /** @return tombol Pilih Paket */
    public Button getBtnPilih() {
        return btnPilih;
    }

    /** @return tombol Logout */
    public Button getBtnLogout() {
        return btnLogout;
    }
}