import java.util.Scanner;

public class ManajemenRumahSakit1 { // deklarasi kelas dengan nama ManajemenRumahSakit1
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama = ""; //nama pasien
        String poli = ""; //nama poli
        int umur = 0; //umur pasien
        int pilihan = 0; //pilihan poli
        int harga = 0; //harga poli
        int uang = 0; //uang pembayaran
        String status = ""; //status pembayaran

        System.out.println("====================");
        System.out.println("    RUMAH SAKIT    ");
        System.out.println("    MEDIKA PRIMA   ");
        System.out.println("====================");
        System.out.print("Nama pasien: "); //input nama pasien
        nama = input.nextLine();
        System.out.print("Umur pasien: "); //input umur pasien
        umur = input.nextInt();

        System.out.println("\n===== PILIH POLI ====="); // menampilkan daftar poli dan harga
        System.out.println("1. Poli Umum      - Rp50000");
        System.out.println("2. Poli Gigi      - Rp75000");
        System.out.println("3. Poli Kebidanan - Rp65000");
        System.out.print("Pilih poli: ");
        pilihan = input.nextInt();

        switch (pilihan) { // switch case untuk menentukan poli dan harga berdasarkan pilihan
            case 1:
                poli = "Poli Umum";
                harga = 50000;
                break;
            case 2:
                poli = "Poli Gigi";
                harga = 75000;
                break;
            case 3:
                poli = "Poli Kebidanan";
                harga = 65000;
                break;
            default: // jika pilihan tidak valid
                poli = "Tidak tersedia";
        }

        if (umur > 0 && harga > 0) { // jika umur pasien valid dan harga poli valid
            System.out.println("\n===== PEMBAYARAN =====");
            System.out.println("Nama: " + nama);
            System.out.println("Poli: " + poli);
            System.out.println("Total harga: Rp" + harga);

            System.out.print("Uang pembayaran: Rp");
            uang = input.nextInt();

            if (uang >= harga) { // jika uang pembayaran mencukupi
                status = "Pembayaran berhasil";
                System.out.println(status);
                System.out.println("Kembalian: Rp" + (uang - harga));
                System.out.println("------------------------------");

            } else { // jika uang pembayaran tidak mencukupi
                status = "Pembayaran kurang";
                System.out.println(status);
                System.out.println("Uang pembayaran tidak mencukupi.");
            }
        }

        System.out.println("\n===== DATA PASIEN ====="); // menampilkan data pasien
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
        System.out.println("Poli: " + poli);
        System.out.println("Harga: Rp" + harga);
        System.out.println("Status pembayaran: " + status);
        System.out.println("Terima kasih telah berkunjung. Semoga lekas sembuh.");
        System.out.println("------------------------------");

        input.close();
    }
}