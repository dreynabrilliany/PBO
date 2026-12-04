import java.util.Scanner;

public class LiveCode1 {
    static void pembayaran(String nama, String poli, int harga, Scanner input) {

        System.out.println("\n===== PEMBAYARAN =====");
        System.out.println("Poli: " + poli);
        System.out.println("Total harga: Rp" + harga);

        System.out.print("Uang pembayaran: Rp");
        int uang = input.nextInt();

        if (uang >= harga) {
            System.out.println("Pembayaran berhasil");
            System.out.println("Kembalian: Rp" + (uang - harga));
        } else {
            System.out.println("Pembayaran kurang");
            System.out.println("Kekurangan: Rp" + (harga - uang));
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama, poli = "";
        int umur, pilihan, harga = 0;

        System.out.println("========================");
        System.out.println("       RUMAH SAKIT       ");
        System.out.println("       MEDIKA PRIMA      ");
        System.out.println("========================");

        System.out.print("Nama pasien: ");
        nama = input.nextLine();

        System.out.print("Umur pasien: ");
        umur = input.nextInt();

        System.out.println("\n===== PILIH POLI =====");
        System.out.println("1. Poli Umum      - Rp50000");
        System.out.println("2. Poli Gigi      - Rp75000");
        System.out.println("3. Poli Kebidanan - Rp65000");

        System.out.print("Pilih poli: ");
        pilihan = input.nextInt();

        switch (pilihan) {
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

            default:
                poli = "Tidak tersedia";
        }

        if (umur > 0 && harga > 0) {

            pembayaran(nama, poli, harga, input);

            System.out.println("\n===== DATA PASIEN =====");
            System.out.println("Nama: " + nama);
            System.out.println("Umur: " + umur);
            System.out.println("Poli: " + poli);
            System.out.println("Harga: Rp" + harga);
            System.out.println("Terima kasih telah berkunjung. Semoga lekas sembuh.");
            System.out.println("------------------------------------------");

        } else {
            System.out.println("Umur atau pilihan poli tidak valid.");
        }
        input.close();
    }
}