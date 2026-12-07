# Ecopoint - Bank Sampah Digital

Aplikasi desktop (Java + JavaFX) bank sampah digital dengan layanan jemput sampah berlangganan
dan poin bonus. Proyek akhir mata kuliah Pemrograman Berorientasi Objek,
Prodi Sistem Informasi, Universitas Lampung.

Penulis: Putria Alya Maharani (2517052014)

## Deskripsi
Warga membeli paket langganan (Mingguan, Bulanan, Tahunan). Setelah pembayaran dikonfirmasi
petugas, langganan aktif dan bonus poin masuk ke saldo warga. Selama langganan aktif, petugas
mencatat setoran sampah (menambah stok). Poin dapat ditukar menjadi uang (1 poin = Rp1,
minimal 5.000 poin). Poin hanya berasal dari langganan, bukan dari berat sampah.

| Paket | Harga | Durasi | Bonus poin |
|---|---|---|---|
| Mingguan | Rp10.000 | 7 hari | 200 |
| Bulanan | Rp30.000 | 30 hari | 1.000 |
| Tahunan | Rp300.000 | 365 hari | 15.000 |

## Peran dan fitur
- **Warga:** daftar akun, login, pilih paket, petunjuk pembayaran (DANA + kirim bukti ke WhatsApp),
  melihat saldo poin dan status langganan.
- **Petugas:** konfirmasi pembayaran, catat setoran sampah per jenis (Campuran, Non Organik,
  Organik, Logam), proses tukar poin, lihat laporan kas dan stok.
- Satu form login untuk kedua peran (peran dikenali otomatis).
- Data tersimpan otomatis ke `ecopoint.dat` (Serialization).
- Akun petugas bawaan: username `petugas`, password `123`.

## Struktur MVC
src/main/java/com/mycompany/ecopoint/
Ecopoint.java, EcopointApp.java titik awal program
model/ data dan logika bisnis (User, Warga, Petugas, Paket, Stok, Kas,
InputTidakValidException, BankSampah)
view/ tampilan JavaFX tanpa logika bisnis (LoginView, DaftarView, WargaView,
PetugasView, PembayaranView, Tema)
controller/ penanganan event dan penghubung Model-View (AppController,
WargaController, PetugasController)
src/test/java/com/mycompany/ecopoint/model/ unit test JUnit 5


## Prasyarat
- JDK 21 atau versi yang kompatibel
- Apache NetBeans IDE
- Apache Maven
- JavaFX 21
- JUnit 5

## Cara Menjalankan Program
1. Buka Apache NetBeans IDE.
2. Pilih File > Open Project.
3. Pilih folder Ecopoint.
4. Klik kanan project dan pilih Clean and Build.
5. Pilih Run atau tekan F6.

## Cara Menjalankan Pengujian
1. Klik kanan project Ecopoint.
2. Pilih Test atau tekan Alt + F6.
3. Periksa hasil pengujian pada Output.

Pengujian dilakukan menggunakan JUnit 5 melalui
BankSampahTest.java dan WargaTest.java.

## Hasil Pengujian
- Total pengujian: 17
- Berhasil: 17
- Failures: 0
- Errors: 0
- Skipped: 0

## Penyimpanan Data
Data aplikasi disimpan secara otomatis menggunakan
Java Serialization pada file ecopoint.dat.
