import java.util.Scanner; // Mengimpor Scanner untuk menerima input dari pengguna
public class ManajemenRumahSakit2 {
    // Method: Bagian kode pembayaran
    // Parameter: nama, poli, harga, dan input
    static void pembayaran(String nama, String poli, int harga, Scanner input) {

        // Menampilkan informasi pembayaran pasien
        System.out.println("\n===== PEMBAYARAN =====");
        System.out.println("Nama: " + nama);
        System.out.println("Poli: " + poli);
        System.out.println("Total harga: Rp" + harga);
        System.out.print("Uang pembayaran: Rp"); // Masukkan jumlah uang pembayaran
        int uang = input.nextInt();

        if (uang >= harga) { // Untuk memeriksa kecukupan uang
            System.out.println("Pembayaran berhasil");
            System.out.println("Kembalian: Rp" + (uang - harga)); // Menghitung uang kembalian
            System.out.println("------------------------");

        } else {
            System.out.println("Pembayaran kurang");
            System.out.println("Uang pembayaran tidak mencukupi.");
        }
    }

    public static void main(String[] args) {

        // Membuat Scanner untuk membaca input pengguna
        Scanner input = new Scanner(System.in);

        // Menyimpan data pasien dan pilihan poli
        String nama, poli = "";
        int umur, pilihan, harga = 0;

        System.out.println("====================");
        System.out.println("    RUMAH SAKIT    ");
        System.out.println("    MEDIKA PRIMA   ");
        System.out.println("====================");

        // Meminta nama dan umur pasien
        System.out.print("Nama pasien: ");
        nama = input.nextLine();

        System.out.print("Umur pasien: ");
        umur = input.nextInt();

        // Menampilkan daftar poli dan biaya pelayanan
        System.out.println("\n===== PILIH POLI =====");
        System.out.println("1. Poli Umum      - Rp50000");
        System.out.println("2. Poli Gigi      - Rp75000");
        System.out.println("3. Poli Kebidanan - Rp65000");

        // Meminta pasien memilih poli
        System.out.print("Pilih poli: ");
        pilihan = input.nextInt();

        switch (pilihan) {// switch case untuk menentukan poli dan harga berdasarkan pilihan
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
                // Jika pilihan bukan 1, 2, atau 3
                poli = "Tidak tersedia";
        }

        // Memeriksa umur dan pilihan poli
        if (umur >= 0 && harga > 0) {

            // Untuk mengirim data ke method pembayaran
            pembayaran(nama, poli, harga, input);

            // Menampilkan data pasien setelah proses pembayaran
            System.out.println("\n===== DATA PASIEN =====");
            System.out.println("Nama: " + nama);
            System.out.println("Umur: " + umur);
            System.out.println("Poli: " + poli);
            System.out.println("Harga: Rp" + harga);
            System.out.println("Status pembayaran: " + ((harga > 0) ? "Pembayaran Berhasil" : "Belum dibayar"));
            System.out.println("Terima kasih telah berkunjung. Semoga lekas sembuh.");
            System.out.println("------------------------");

        } else { // Jika umur pasien atau pilihan poli tidak valid
            System.out.println("Umur atau pilihan poli tidak valid.");
        }

        input.close();
    }
}