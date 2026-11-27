import java.util.Scanner;

public class ManajemenRumahSakit9 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int ulang = 1;

        while (ulang == 1) { // Menu utama

            System.out.println("\n===== RUMAH SAKIT MEDIKA PRIMA =====");
            prosesPasien(input);

            System.out.println("\n===== MENU SELANJUTNYA =====");
            System.out.println("1. Kembali ke Menu Utama");
            System.out.println("2. Keluar");
            System.out.print("Pilih: ");
            ulang = input.nextInt();
            input.nextLine();

            if (ulang == 2) {
                System.out.println("Terima kasih telah menggunakan layanan kami.");
            } else if (ulang != 1) {
                System.out.println("Pilihan tidak tersedia.");
                ulang = 0;
            }
        }

        input.close();
    }

    // Method untuk pendaftaran dan pemilihan layanan
    public static void prosesPasien(Scanner input) {

        PasienUmum pasienUmum = null;
        PasienBPJS pasienBPJS = null;
        DataPasien pasien = null;

        String layanan = "";
        String poli = "-";
        String namaObat = "-";

        int harga = 0;
        int hargaObat = 0;

        // Mengisi data pasien
        System.out.print("Nama pasien: ");
        String nama = input.nextLine();

        System.out.print("Umur pasien: ");
        int umur = input.nextInt();

        // Memilih layanan
        System.out.println("\n===== PILIH LAYANAN =====");
        System.out.println("1. Konsultasi");
        System.out.println("2. Cek Kesehatan");
        System.out.println("3. Membeli Obat");
        System.out.print("Pilih layanan: ");
        int pilihanLayanan = input.nextInt();

        if (pilihanLayanan == 1) {
            layanan = "Konsultasi";
        } else if (pilihanLayanan == 2) {
            layanan = "Cek Kesehatan";
        } else if (pilihanLayanan == 3) {
            layanan = "Membeli Obat";
        } else {
            System.out.println("Pilihan layanan tidak tersedia.");
            return;
        }

        // Memilih poli jika konsultasi atau cek kesehatan
        if (pilihanLayanan != 3) {

            System.out.println("\n===== PILIH POLI =====");
            System.out.println("1. Poli Umum - Rp50000");
            System.out.println("2. Poli Penyakit Dalam - Rp75000");
            System.out.println("3. Poli THT - Rp65000");
            System.out.print("Pilih poli: ");
            int pilihanPoli = input.nextInt();

            if (pilihanPoli == 1) {
                poli = "Poli Umum";
                harga = 50000;
            } else if (pilihanPoli == 2) {
                poli = "Poli Penyakit Dalam";
                harga = 75000;
            } else if (pilihanPoli == 3) {
                poli = "Poli THT";
                harga = 65000;
            } else {
                System.out.println("Pilihan poli tidak tersedia.");
                return;
            }

        } else {

            // Memilih obat jika membeli obat
            System.out.println("\n===== PILIH OBAT =====");
            System.out.println("1. Paracetamol - Rp10000");
            System.out.println("2. Vitamin C - Rp20000");
            System.out.println("3. Antasida - Rp15000");
            System.out.print("Pilih obat: ");
            int pilihanObat = input.nextInt();

            if (pilihanObat == 1) {
                namaObat = "Paracetamol";
                hargaObat = 10000;
            } else if (pilihanObat == 2) {
                namaObat = "Vitamin C";
                hargaObat = 20000;
            } else if (pilihanObat == 3) {
                namaObat = "Antasida";
                hargaObat = 15000;
            } else {
                System.out.println("Pilihan obat tidak tersedia.");
                return;
            }

            harga = hargaObat;
        }

        // Memilih metode pembayaran
        System.out.println("\n===== METODE PEMBAYARAN =====");
        System.out.println("1. Cash");
        System.out.println("2. BPJS");
        System.out.print("Pilih pembayaran: ");
        int pilihanBayar = input.nextInt();

        if (pilihanBayar == 1) {
            pasienUmum = new PasienUmum();
            pasien = pasienUmum;
        } else if (pilihanBayar == 2) {
            pasienBPJS = new PasienBPJS();
            pasien = pasienBPJS;
        } else {
            System.out.println("Pilihan pembayaran tidak tersedia.");
            return;
        }

        // Mengisi data ke objek pasien
        pasien.setNama(nama);
        pasien.setUmur(umur);
        pasien.setNomorAntrian(1);

        // Konsultasi dan cek kesehatan ditanggung BPJS
        boolean bpjsDitanggung = (pilihanBayar == 2 && pilihanLayanan != 3);

        pembayaran(harga, bpjsDitanggung, input);

        // Menampilkan data pasien
        tampilkanData(pasien, pasienUmum, pasienBPJS,
                layanan, poli, namaObat, harga);
    }

    // Method untuk pembayaran
    public static void pembayaran(int harga, boolean bpjsDitanggung,
            Scanner input) {

        if (bpjsDitanggung) {
            System.out.println("\nBiaya ditanggung oleh BPJS.");
            System.out.println("Total pembayaran: Rp0");

        } else {
            System.out.println("\nTotal biaya: Rp" + harga);
            int uang;

            while (true) { // Mengulang jika uang belum cukup

                System.out.print("Masukkan uang pembayaran: Rp");
                uang = input.nextInt();

                if (uang >= harga) {
                    System.out.println("Pembayaran berhasil.");
                    System.out.println("Kembalian: Rp" + (uang - harga));
                    break;
                } else {
                    System.out.println("Uang belum cukup.");
                    System.out.println("Kekurangan: Rp" + (harga - uang));
                }
            }
        }
    }

    // Method untuk menampilkan data pasien
    public static void tampilkanData(
            DataPasien pasien, PasienUmum pasienUmum, PasienBPJS pasienBPJS,
            String layanan, String poli, String namaObat, int harga) {

        System.out.println("\n===== DATA PASIEN =====");
        System.out.println("Nomor Antrian : " + pasien.getNomorAntrian());
        System.out.println("Nama Pasien   : " + pasien.getNama());
        System.out.println("Umur          : " + pasien.getUmur());
        System.out.println("Layanan       : " + layanan);
        System.out.println("Poli          : " + poli);
        System.out.println("Obat          : " + namaObat);
        System.out.println("Total Tarif   : Rp" + harga);

        if (pasienUmum != null) {
            System.out.println("Metode Bayar  : " + pasienUmum.getMetodePembayaran());
        } else if (pasienBPJS != null) {
            System.out.println("Metode Bayar  : " + pasienBPJS.getMetodePembayaran());
        }
    }
}