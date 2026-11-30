package com.mycompany.ecopoint;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import javafx.application.Application;

public class Ecopoint {
    static final String FILE_DATA = "ecopoint.dat";

    static ArrayList<Warga> daftarWarga = new ArrayList<>();
    static Kas kas = new Kas();
    static Petugas petugas = new Petugas("petugas", "123", "Petugas Ecopoint");

    static Paket[] daftarPaket = {
        new Paket("Mingguan", 10000, 7, 200),
        new Paket("Bulanan", 30000, 30, 1000),
        new Paket("Tahunan", 300000, 365, 15000)
    };

    static Stok[] daftarStok = {
        new Stok("Campuran"),
        new Stok("Non Organik"),
        new Stok("Organik"),
        new Stok("Logam")
    };

    // Serialization: buat nyiimpan data warga, kas, dan stok ke file
    static void simpan() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_DATA))) {
            out.writeObject(daftarWarga);
            out.writeObject(kas);
            out.writeObject(daftarStok);
        } catch (Exception e) {
            System.out.println("Gagal menyimpan data: " + e.getMessage());
        }
    }

    // Deserialization: buat ngebaca data dari file (kalau file belum ada, mulai dari kosong)
    @SuppressWarnings("unchecked")
    static void muat() {
        File file = new File(FILE_DATA);
        if (!file.exists()) {
            return;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            ArrayList<Warga> wargaTersimpan = (ArrayList<Warga>) in.readObject();
            Kas kasTersimpan = (Kas) in.readObject();
            Stok[] stokTersimpan = (Stok[]) in.readObject();
            daftarWarga = wargaTersimpan;
            kas = kasTersimpan;
            daftarStok = stokTersimpan;
            Warga.totalWarga = daftarWarga.size();
        } catch (Exception e) {
            System.out.println("Gagal memuat data: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        muat();
        Application.launch(EcopointFX.class, args);
    }
}