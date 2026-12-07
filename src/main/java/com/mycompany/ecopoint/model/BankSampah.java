package com.mycompany.ecopoint.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Pusat data dan logika bisnis Ecopoint: daftar warga, kas, stok, paket, petugas,
 * serta login, pendaftaran, dan penyimpanan data ke file.
 */
public class BankSampah {
    /** Nama file penyimpanan bawaan. */
    public static final String FILE_DEFAULT = "ecopoint.dat";

    private static final String USERNAME_PETUGAS = "petugas";
    private static final String PASSWORD_PETUGAS = "123";
    private static final String NAMA_PETUGAS = "Petugas Ecopoint";

    private static final Paket PAKET_MINGGUAN = new Paket("Mingguan", 10000, 7, 200);
    private static final Paket PAKET_BULANAN = new Paket("Bulanan", 30000, 30, 1000);
    private static final Paket PAKET_TAHUNAN = new Paket("Tahunan", 300000, 365, 15000);

    private final String fileData;
    private final Petugas petugas = new Petugas(USERNAME_PETUGAS, PASSWORD_PETUGAS, NAMA_PETUGAS);
    private final Paket[] daftarPaket = { PAKET_MINGGUAN, PAKET_BULANAN, PAKET_TAHUNAN };

    private ArrayList<Warga> daftarWarga = new ArrayList<>();
    private Kas kas = new Kas();
    private Stok[] daftarStok = {
        new Stok("Campuran"), new Stok("Non Organik"), new Stok("Organik"), new Stok("Logam")
    };

    /**
     * @param fileData lokasi file penyimpanan; data dimuat jika file sudah ada
     */
    public BankSampah(String fileData) {
        this.fileData = fileData;
        muat();
    }

    /** Membuat bank sampah dengan file penyimpanan bawaan. */
    public BankSampah() {
        this(FILE_DEFAULT);
    }

    /** @return petugas bank sampah */
    public Petugas getPetugas() {
        return petugas;
    }

    /** @return salinan daftar paket langganan */
    public Paket[] getDaftarPaket() {
        return daftarPaket.clone();
    }

    /** @return daftar warga yang tidak dapat diubah langsung */
    public List<Warga> getDaftarWarga() {
        return Collections.unmodifiableList(daftarWarga);
    }

    /** @return kas bank sampah */
    public Kas getKas() {
        return kas;
    }

    /** @return daftar stok per jenis sampah */
    public Stok[] getDaftarStok() {
        return daftarStok.clone();
    }

    /** @return total berat semua jenis sampah dalam kilogram */
    public double getTotalSampahKg() {
        double total = 0;
        for (Stok stok : daftarStok) {
            total += stok.getJumlahKg();
        }
        return total;
    }

    /** @return rincian stok per jenis, satu baris per jenis */
    public String getRingkasanStok() {
        StringBuilder teks = new StringBuilder();
        for (Stok stok : daftarStok) {
            teks.append(stok.getJenis()).append(": ").append(stok.getJumlahKg()).append(" kg\n");
        }
        return teks.toString();
    }

    /**
     * Login satu pintu: otomatis dikenali sebagai petugas atau warga.
     *
     * @param username username yang diketik
     * @param password password yang diketik
     * @return {@link Petugas} atau {@link Warga} yang cocok
     * @throws InputTidakValidException jika kosong atau tidak cocok dengan akun mana pun
     */
    public User login(String username, String password) throws InputTidakValidException {
        if (username.isEmpty() || password.isEmpty()) {
            throw new InputTidakValidException("Username dan password wajib diisi!");
        }
        if (petugas.login(username, password)) {
            return petugas;
        }
        for (Warga warga : daftarWarga) {
            if (warga.login(username, password)) {
                return warga;
            }
        }
        throw new InputTidakValidException("Username atau password salah!");
    }

    /**
     * Mendaftarkan akun warga baru dan langsung menyimpan data.
     *
     * @param nama nama lengkap warga
     * @param username username unik
     * @param password password
     * @return warga yang baru terdaftar
     * @throws InputTidakValidException jika ada kolom kosong atau username sudah dipakai
     */
    public Warga daftarkanWarga(String nama, String username, String password)
            throws InputTidakValidException {
        if (nama.isEmpty() || username.isEmpty() || password.isEmpty()) {
            throw new InputTidakValidException("Nama, username, dan password wajib diisi!");
        }
        if (usernameSudahDipakai(username)) {
            throw new InputTidakValidException("Username sudah dipakai!");
        }
        Warga warga = new Warga(username, password, nama);
        daftarWarga.add(warga);
        simpan();
        return warga;
    }

    private boolean usernameSudahDipakai(String username) {
        if (username.equalsIgnoreCase(petugas.getUsername())) {
            return true;
        }
        for (Warga warga : daftarWarga) {
            if (warga.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }

    /** Menyimpan daftar warga, kas, dan stok ke file (serialization). */
    public void simpan() {
        try (ObjectOutputStream keluar = new ObjectOutputStream(new FileOutputStream(fileData))) {
            keluar.writeObject(daftarWarga);
            keluar.writeObject(kas);
            keluar.writeObject(daftarStok);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void muat() {
        File file = new File(fileData);
        if (!file.exists()) {
            return;
        }
        try (ObjectInputStream masuk = new ObjectInputStream(new FileInputStream(file))) {
            ArrayList<Warga> wargaTersimpan = (ArrayList<Warga>) masuk.readObject();
            Kas kasTersimpan = (Kas) masuk.readObject();
            Stok[] stokTersimpan = (Stok[]) masuk.readObject();
            daftarWarga = wargaTersimpan;
            kas = kasTersimpan;
            daftarStok = stokTersimpan;
            Warga.aturTotalWarga(daftarWarga.size());
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            System.out.println("Gagal memuat data: " + e.getMessage());
        }
    }
}