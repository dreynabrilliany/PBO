// POLIMORPIS

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Menampilkan judul program
        System.out.println("=================================");
        System.out.println("    RUMAH SAKIT MEDIKA PRIMA");
        System.out.println("=================================");

        // Input data pasien
        System.out.print("Masukkan Nama Pasien: ");
        String nama = input.nextLine();

        System.out.print("Masukkan Umur: ");
        int umur = input.nextInt();

        // Memilih jenis pasien
        System.out.println("\nPilih Jenis Pasien:");
        System.out.println("1. Pasien Umum");
        System.out.println("2. Pasien BPJS");
        System.out.print("Pilihan: ");
        int jenis = input.nextInt();

        // Memilih poli
        System.out.println("\nPilih Poli:");
        System.out.println("1. Poli Umum - Rp50000");
        System.out.println("2. Penyakit Dalam - Rp75000");
        System.out.println("3. THT - Rp65000");
        System.out.print("Pilihan: ");
        int pilihanPoli = input.nextInt();

        String poli = "";
        int harga = 0;

        // Menentukan poli dan harga
        switch (pilihanPoli) {
            case 1:
                poli = "Umum";
                harga = 50000;
                break;

            case 2:
                poli = "Penyakit Dalam";
                harga = 75000;
                break;

            case 3:
                poli = "THT";
                harga = 65000;
                break;

            default:
                System.out.println("Pilihan poli tidak tersedia!");
                input.close();
                return;
        }

        // Membuat referensi parent
        DataPasien pasien;

        // Membuat objek sesuai jenis pasien
        if (jenis == 1) {
            pasien = new PasienUmum(nama, umur, poli, harga);
        } else if (jenis == 2) {
            pasien = new PasienBPJS(nama, umur, poli, harga);
        } else {
            System.out.println("Jenis pasien tidak tersedia!");
            input.close();
            return;
        }

        // Menampilkan hasil pembayaran
        System.out.println("\n=================================");
        System.out.println("       HASIL PEMBAYARAN");
        System.out.println("=================================");

        // Memanggil method pembayaran sesuai objek
        pasien.pembayaran();

        // Pembayaran khusus pasien umum
        if (jenis == 1) {

            System.out.print("\nMasukkan Uang Pembayaran: Rp");
            int uang = input.nextInt();

            // Memeriksa kecukupan uang
            if (uang >= pasien.getHarga()) {

                int kembalian = uang - pasien.getHarga();

                System.out.println("Uang Diterima: Rp" + uang);
                System.out.println("Kembalian: Rp" + kembalian);

            } else {
                System.out.println("Uang pembayaran tidak mencukupi!");
                System.out.println("Silakan melakukan pembayaran kembali.");
            }
        }

        System.out.println("=================================");

        input.close();
    }
}

