import java.util.Scanner;
public class ManajemenRumahSakit9 {

    static int nomorAntrian = 1;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n===== RUMAH SAKIT MEDIKA PRIMA =====");
            System.out.println("1. Daftar Pasien");
            System.out.println("2. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {
                prosesPasien(input);
            } else if (pilihan == 2) {
                System.out.println("Terima kasih telah menggunakan layanan kami.");
            } else {
                System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 2);

        input.close();
    }

    // Method pendaftaran pasien
    public static void prosesPasien(Scanner input) {

        System.out.print("\nNama pasien: ");
        String nama = input.nextLine();

        System.out.print("Umur pasien: ");
        int umur = input.nextInt();

        System.out.println("\n===== PILIH LAYANAN =====");
        System.out.println("1. Konsultasi");
        System.out.println("2. Cek Kesehatan");
        System.out.println("3. Membeli Obat");
        System.out.print("Pilih layanan: ");
        int pilihanLayanan = input.nextInt();

        if (pilihanLayanan < 1 || pilihanLayanan > 3) {
            System.out.println("Pilihan layanan tidak tersedia.");
            return;
        }

        String layanan = "";
        String poli = "-";
        String namaObat = "-";
        int harga = 0;

        if (pilihanLayanan == 1) {
            layanan = "Konsultasi";
            harga = pilihPoli(input);
            poli = namaPoli;
        } else if (pilihanLayanan == 2) {
            layanan = "Cek Kesehatan";
            harga = pilihPoli(input);
            poli = namaPoli;
        } else {
            layanan = "Membeli Obat";
            harga = pilihObat(input);
            namaObat = obatDipilih;
        }

        if (harga == 0) {
            return;
        }

        // Memilih metode pembayaran
        int pilihanBayar = 1;

        if (pilihanLayanan != 3) {
            System.out.println("\n===== METODE PEMBAYARAN =====");
            System.out.println("1. Cash");
            System.out.println("2. BPJS");
            System.out.print("Pilih pembayaran: ");
            pilihanBayar = input.nextInt();

            if (pilihanBayar != 1 && pilihanBayar != 2) {
                System.out.println("Pilihan pembayaran tidak tersedia.");
                return;
            }
        } else {
            System.out.println("\nPembelian obat menggunakan pembayaran Cash.");
        }

        // Membuat objek class anak
        DataPasien pasien;
        PasienUmum pasienUmum = null;
        PasienBPJS pasienBPJS = null;

        if (pilihanBayar == 1) {
            pasienUmum = new PasienUmum("Cash");
            pasien = pasienUmum;
        } else {
            pasienBPJS = new PasienBPJS("BPJS");
            pasien = pasienBPJS;
        }

        // Mengisi data pasien dari class induk
        pasien.setNama(nama);
        pasien.setUmur(umur);
        pasien.setNomorAntrian(nomorAntrian);

        boolean bpjsDitanggung = pilihanBayar == 2;

        // Proses pembayaran
        pembayaran(harga, bpjsDitanggung, input);

        // Menampilkan data pasien
        tampilkanData(
            pasien, pasienUmum, pasienBPJS,
            layanan, poli, namaObat, harga
        );

        nomorAntrian++;
    }

    // Method untuk memilih poli
    static String namaPoli = "";

    public static int pilihPoli(Scanner input) {

        System.out.println("\n===== PILIH POLI =====");
        System.out.println("1. Poli Umum - Rp50000");
        System.out.println("2. Poli Penyakit Dalam - Rp75000");
        System.out.println("3. Poli THT - Rp65000");
        System.out.print("Pilih poli: ");

        int pilihanPoli = input.nextInt();

        if (pilihanPoli == 1) {
            namaPoli = "Poli Umum";
            return 50000;
        } else if (pilihanPoli == 2) {
            namaPoli = "Poli Penyakit Dalam";
            return 75000;
        } else if (pilihanPoli == 3) {
            namaPoli = "Poli THT";
            return 65000;
        } else {
            System.out.println("Pilihan poli tidak tersedia.");
            return 0;
        }
    }

    // Method untuk memilih obat
    static String obatDipilih = "";

    public static int pilihObat(Scanner input) {

        System.out.println("\n===== PILIH OBAT =====");
        System.out.println("1. Paracetamol - Rp10000");
        System.out.println("2. Vitamin C - Rp20000");
        System.out.println("3. Antasida - Rp15000");
        System.out.print("Pilih obat: ");

        int pilihanObat = input.nextInt();

        if (pilihanObat == 1) {
            obatDipilih = "Paracetamol";
            return 10000;
        } else if (pilihanObat == 2) {
            obatDipilih = "Vitamin C";
            return 20000;
        } else if (pilihanObat == 3) {
            obatDipilih = "Antasida";
            return 15000;
        } else {
            System.out.println("Pilihan obat tidak tersedia.");
            return 0;
        }
    }

    // Method untuk pembayaran
    public static void pembayaran(
        int harga, boolean bpjsDitanggung, Scanner input
    ) {

        if (bpjsDitanggung) {
            System.out.println("\nBiaya ditanggung oleh BPJS.");
            System.out.println("Total pembayaran: Rp0");
        } else {
            System.out.println("\nTotal biaya: Rp" + harga);

            int uang;

            do {
                System.out.print("Masukkan uang pembayaran: Rp");
                uang = input.nextInt();

                if (uang < harga) {
                    System.out.println("Uang belum cukup.");
                    System.out.println("Kekurangan: Rp" + (harga - uang));
                } else {
                    System.out.println("Pembayaran berhasil.");
                    System.out.println("Kembalian: Rp" + (uang - harga));
                }

            } while (uang < harga);
        }
    }

    // Method untuk menampilkan data pasien
    public static void tampilkanData(
        DataPasien pasien,
        PasienUmum pasienUmum,
        PasienBPJS pasienBPJS,
        String layanan,
        String poli,
        String namaObat,
        int harga
    ) {

        System.out.println("\n===== DATA PASIEN =====");
        System.out.println("Nomor Antrian : " + pasien.getNomorAntrian());
        System.out.println("Nama Pasien   : " + pasien.getNama());
        System.out.println("Umur          : " + pasien.getUmur());
        System.out.println("Layanan       : " + layanan);
        System.out.println("Poli          : " + poli);
        System.out.println("Obat          : " + namaObat);
        System.out.println("Total Tarif   : Rp" + harga);

        if (pasienUmum != null) {
            System.out.println("Metode Bayar  : "
                + pasienUmum.getMetodePembayaran());
        } else if (pasienBPJS != null) {
            System.out.println("Metode Bayar  : "
                + pasienBPJS.getMetodePembayaran());
        }
    }
}
