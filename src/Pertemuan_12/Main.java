package Pertemuan_12;


import java.util.Scanner;

public class Main {

    // Membuat Scanner untuk menerima input pengguna
    static Scanner input = new Scanner(System.in);

    // Array untuk menyimpan data pasien
    static DataPasien[] dataPasien = new DataPasien[100];

    // Menghitung jumlah pasien yang sudah terdaftar
    static int jumlahPasien = 0;

    // Method untuk membaca input angka
    public static int inputAngka(String pesan) {

        while (true) {
            try {
                System.out.print(pesan);

                // Mengubah input menjadi tipe data integer
                int angka = Integer.parseInt(input.nextLine());

                // Memeriksa agar angka tidak negatif
                if (angka < 0) {
                    throw new IllegalArgumentException();
                }

                return angka;

            } catch (NumberFormatException e) {

                // Menangani kesalahan jika pengguna memasukkan huruf
                System.out.println("Input harus berupa angka!");

            } catch (IllegalArgumentException e) {

                // Menangani kesalahan jika angka yang dimasukkan negatif
                System.out.println("Angka tidak boleh negatif!");
            }
        }
    }

    // Method untuk melakukan pendaftaran pasien
    public static void daftarPasien() {

        System.out.println("\n=== PENDAFTARAN PASIEN ===");

        // Memasukkan nama pasien
        System.out.print("Masukkan nama pasien: ");
        String nama = input.nextLine();

        // Memeriksa agar nama tidak kosong
        while (nama.trim().isEmpty()) {
            System.out.println("Nama tidak boleh kosong!");
            System.out.print("Masukkan nama pasien: ");
            nama = input.nextLine();
        }

        // Memasukkan umur pasien
        int umur;

        while (true) {
            umur = inputAngka("Masukkan umur: ");

            if (umur > 0 && umur <= 120) {
                break;
            }

            System.out.println("Umur harus antara 1 sampai 120 tahun!");
        }

        // Memilih jenis pasien
        System.out.println("\nPilih Jenis Pasien");
        System.out.println("1. Pasien Umum");
        System.out.println("2. Pasien BPJS");

        int jenis;

        while (true) {
            jenis = inputAngka("Pilih jenis pasien: ");

            if (jenis == 1 || jenis == 2) {
                break;
            }

            System.out.println("Pilihan tidak tersedia!");
        }

        // Memilih jenis layanan
        System.out.println("\nPilih Layanan");
        System.out.println("1. Konsultasi");
        System.out.println("2. Cek Kesehatan");
        System.out.println("3. Membeli Obat");

        int pilihanLayanan;

        while (true) {
            pilihanLayanan = inputAngka("Pilih layanan: ");

            if (pilihanLayanan >= 1 && pilihanLayanan <= 3) {
                break;
            }

            System.out.println("Layanan tidak tersedia!");
        }

        // Menentukan nama layanan berdasarkan pilihan
        String layanan;
        String poli = "-";
        int harga = 0;

        switch (pilihanLayanan) {
            case 1:
                layanan = "Konsultasi";
                break;

            case 2:
                layanan = "Cek Kesehatan";
                break;

            default:
                layanan = "Membeli Obat";
                break;
        }

        // Jika memilih membeli obat, pengguna memilih obat
        if (pilihanLayanan == 3) {

            System.out.println("\nPilihan Obat");
            System.out.println("1. Obat Umum - Rp25.000");

            int obat;

            while (true) {
                obat = inputAngka("Pilih obat: ");

                if (obat == 1) {
                    harga = 25000;
                    break;
                }

                System.out.println("Pilihan obat tidak tersedia!");
            }

        } else {

            // Jika tidak membeli obat, pengguna memilih poli
            System.out.println("\nPilih Poli");
            System.out.println("1. Poli Umum - Rp50.000");
            System.out.println("2. Poli Penyakit Dalam - Rp75.000");
            System.out.println("3. Poli THT - Rp65.000");

            int pilihanPoli;

            while (true) {
                pilihanPoli = inputAngka("Pilih poli: ");

                if (pilihanPoli >= 1 && pilihanPoli <= 3) {
                    break;
                }

                System.out.println("Poli tidak tersedia!");
            }

            // Menentukan nama poli dan harga
            switch (pilihanPoli) {
                case 1:
                    poli = "Poli Umum";
                    harga = 50000;
                    break;

                case 2:
                    poli = "Poli Penyakit Dalam";
                    harga = 75000;
                    break;

                case 3:
                    poli = "Poli THT";
                    harga = 65000;
                    break;
            }
        }

        // Membuat object sesuai jenis pasien yang dipilih
        DataPasien pasien;

        if (jenis == 1) {
            pasien = new PasienUmum(nama, umur, layanan, poli);
        } else {
            pasien = new PasienBPJS(nama, umur, layanan, poli);
        }

        // Memeriksa kapasitas array sebelum menyimpan data
        if (jumlahPasien >= dataPasien.length) {
            System.out.println("Data pasien sudah penuh!");
            return;
        }

        // Menyimpan object pasien ke dalam array
        dataPasien[jumlahPasien] = pasien;
        jumlahPasien++;

        // Menghitung pembayaran menggunakan polymorphism
        int total = pasien.hitungPembayaran(harga);

        System.out.println("\n=== PEMBAYARAN ===");

        // Jika pasien BPJS, pembayaran dianggap ditanggung BPJS
        if (jenis == 2) {

            System.out.println("Pembayaran menggunakan BPJS.");
            System.out.println("Total Pembayaran: Rp" + total);

        } else {

            // Jika pasien umum, masukkan uang pembayaran
            System.out.println("Total Pembayaran: Rp" + total);

            int uang;

            while (true) {
                uang = inputAngka("Masukkan uang pembayaran: ");

                // Memeriksa apakah uang cukup untuk membayar
                if (uang >= total) {
                    break;
                }

                System.out.println("Uang pembayaran kurang!");
            }

            // Menghitung dan menampilkan kembalian
            System.out.println("Kembalian: Rp" + (uang - total));
        }

        System.out.println("\nPendaftaran berhasil!");
    }

    // Method untuk melihat seluruh data pasien
    public static void lihatDataPasien() {

        System.out.println("\n=== DATA PASIEN ===");

        // Memeriksa apakah sudah ada pasien yang terdaftar
        if (jumlahPasien == 0) {
            System.out.println("Belum ada data pasien.");
            return;
        }

        // Menampilkan data pasien menggunakan perulangan
        for (int i = 0; i < jumlahPasien; i++) {

            System.out.println("\nPasien ke-" + (i + 1));

            DataPasien pasien = dataPasien[i];

            // Menampilkan jenis pasien berdasarkan object
            if (pasien instanceof PasienUmum) {
                ((PasienUmum) pasien).tampilkanJenis();

            } else if (pasien instanceof PasienBPJS) {
                ((PasienBPJS) pasien).tampilkanJenis();
            }

            // Memanggil method dari class parent
            pasien.tampilkanData();
        }
    }

    // Method main sebagai awal program dijalankan
    public static void main(String[] args) {

        int pilihan;

        // Perulangan menu utama
        do {

            System.out.println("\n================================");
            System.out.println("   RUMAH SAKIT MEDIKA PRIMA");
            System.out.println("================================");
            System.out.println("1. Daftar Pasien");
            System.out.println("2. Lihat Data Pasien");
            System.out.println("3. Keluar");

            // Meminta pengguna memilih menu
            pilihan = inputAngka("Pilih menu: ");

            // Menjalankan menu sesuai pilihan pengguna
            switch (pilihan) {

                case 1:
                    daftarPasien();
                    break;

                case 2:
                    lihatDataPasien();
                    break;

                case 3:
                    System.out.println("Terima kasih telah menggunakan layanan kami.");
                    break;

                default:
                    System.out.println("Menu tidak tersedia!");
            }

        } while (pilihan != 3);

        // Menutup Scanner setelah program selesai
        input.close();
    }
}
