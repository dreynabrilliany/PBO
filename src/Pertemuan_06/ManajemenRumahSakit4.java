import java.util.Scanner;

public class ManajemenRumahSakit4 {
    static class Pasien {
        static final int UMUR_MINIMAL = 1;

        private String nama;
        private int umur;

        // SETT
        public void setNama(String nama) {
            this.nama = nama;
        }

        public void setUmur(int umur) {
            this.umur = umur;
        }

        // GETT
        public String getNama() {
            return nama;
        }

        public int getUmur() {
            return umur;
        }
    }

    static class Pelayanan {
        static final int HARGA_OBAT = 25000;

        private int jenisLayanan;
        private String namaLayanan = "";
        private String poli = "";
        private int harga;

        // SETT
        public void setJenisLayanan(int jenis) {
            jenisLayanan = jenis;

            switch (jenis) {
                case 1:
                    namaLayanan = "Konsultasi";
                    break;
                case 2:
                    namaLayanan = "Cek Kesehatan";
                    break;
                case 3:
                    namaLayanan = "Membeli Obat";
                    break;
                default:
                    namaLayanan = "Tidak tersedia";
            }
        }

        public void setPoli(String poli) {
            this.poli = poli;
        }

        public void setHarga(int harga) {
            this.harga = harga;
        }

        // GETT
        public int getJenisLayanan() {
            return jenisLayanan;
        }

        public String getJenisLayananNama() {
            return namaLayanan;
        }

        public String getPoli() {
            return poli;
        }

        public int getHarga() {
            return harga;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // MATERI 6: OBJECT
        Pasien pasien = new Pasien();
        Pelayanan layanan = new Pelayanan();

        int antrian = 1;
        int pilihanLayanan, pilihanPoli, pilihanBayar;

        System.out.println("========================");
        System.out.println("       RUMAH SAKIT");
        System.out.println("       MEDIKA PRIMA");
        System.out.println("========================");

        System.out.print("Nama pasien: ");
        pasien.setNama(input.nextLine());

        System.out.print("Umur pasien: ");
        pasien.setUmur(input.nextInt());

        System.out.println("\n===== AMBIL ANTRIAN =====");
        System.out.println("Nomor antrian: " + antrian);

        System.out.println("\n===== PILIH LAYANAN =====");
        System.out.println("1. Konsultasi");
        System.out.println("2. Cek Kesehatan");
        System.out.println("3. Membeli Obat");
        System.out.print("Pilih layanan: ");
        pilihanLayanan = input.nextInt();

        layanan.setJenisLayanan(pilihanLayanan);

        if (pilihanLayanan == 3) {
            layanan.setPoli("Tidak memilih poli");
            layanan.setHarga(Pelayanan.HARGA_OBAT);
        } else if (pilihanLayanan == 1 || pilihanLayanan == 2) {

            System.out.println("\n===== PILIH POLI =====");
            System.out.println("1. Poli Umum - Rp50000");
            System.out.println("2. Poli Penyakit Dalam - Rp75000");
            System.out.println("3. Poli THT - Rp65000");
            System.out.print("Pilih poli: ");
            pilihanPoli = input.nextInt();

            switch (pilihanPoli) {
                case 1:
                    layanan.setPoli("Poli Umum");
                    layanan.setHarga(50000);
                    break;
                case 2:
                    layanan.setPoli("Poli Penyakit Dalam");
                    layanan.setHarga(75000);
                    break;
                case 3:
                    layanan.setPoli("Poli THT");
                    layanan.setHarga(65000);
                    break;
                default:
                    layanan.setPoli("Tidak tersedia");
                    layanan.setHarga(0);
            }
        } else {
            layanan.setPoli("Tidak tersedia");
            layanan.setHarga(0);
        }

        System.out.println("\n===== METODE PEMBAYARAN =====");
        System.out.println("1. BPJS");
        System.out.println("2. Mandiri");
        System.out.print("Pilih pembayaran: ");
        pilihanBayar = input.nextInt();

        if (pasien.getUmur() >= Pasien.UMUR_MINIMAL
                && layanan.getHarga() > 0
                && pilihanBayar >= 1 && pilihanBayar <= 2
                && layanan.getJenisLayanan() >= 1
                && layanan.getJenisLayanan() <= 3
                && layanan.getPoli() != "Tidak tersedia") {

            pembayaran(pasien, layanan, pilihanBayar, antrian, input);

            System.out.println("\n===== DATA PASIEN =====");
            System.out.println("Nama: " + pasien.getNama());
            System.out.println("Umur: " + pasien.getUmur());
            System.out.println("Layanan: " + layanan.getJenisLayananNama());
            System.out.println("Poli: " + layanan.getPoli());
            System.out.println("Harga: Rp" + layanan.getHarga());

        } else {
            System.out.println("Data atau pilihan tidak valid.");
        }

        System.out.println("Terima kasih telah berkunjung.");
        input.close();
    }

    static void pembayaran(Pasien p, Pelayanan l, int metode,
            int antrian, Scanner input) {

        System.out.println("\n===== PEMBAYARAN =====");
        System.out.println("Nomor antrian: " + antrian);
        System.out.println("Nama: " + p.getNama());
        System.out.println("Layanan: " + l.getJenisLayananNama());
        System.out.println("Poli: " + l.getPoli());
        System.out.println("Harga: Rp" + l.getHarga());

        if (metode == 1 && l.getJenisLayanan() != 3) {
            System.out.println("Biaya ditanggung BPJS (simulasi).");
            System.out.println("Total pembayaran: Rp0");
        } else {
            if (metode == 1) {
                System.out.println("Obat dibayar mandiri (simulasi).");
            }

            System.out.print("Uang pembayaran: Rp");
            int uang = input.nextInt();

            if (uang >= l.getHarga()) {
                System.out.println("Pembayaran berhasil");
                System.out.println("Kembalian: Rp" + (uang - l.getHarga()));
            } else {
                System.out.println("Pembayaran kurang");
                System.out.println("Kekurangan: Rp" + (l.getHarga() - uang));
            }
        }
    }
}