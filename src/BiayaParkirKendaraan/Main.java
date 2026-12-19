package BiayaParkirKendaraan;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        boolean berhasil = false;

        // Mengulang program sampai transaksi berhasil
        while (!berhasil) {
            try {
                // Menampilkan judul dan menu kendaraan
                System.out.println("===== BIAYA PARKIR KENDARAAN =====");
                System.out.println("1. Motor");
                System.out.println("2. Mobil");
                System.out.println("3. Bus");

                // Meminta pilihan kendaraan
                System.out.print("Pilih jenis kendaraan : ");
                int pilihan = input.nextInt();

                Kendaraan kendaraan;
                String jenis;

                // Menentukan objek kendaraan
                if (pilihan == 1) {
                    kendaraan = new Motor();
                    jenis = "Motor";
                } else if (pilihan == 2) {
                    kendaraan = new Mobil();
                    jenis = "Mobil";
                } else if (pilihan == 3) {
                    kendaraan = new Bus();
                    jenis = "Bus";
                } else {
                    throw new IllegalArgumentException(
                        "Pilihan kendaraan tidak tersedia."
                    );
                }

                // Memasukkan lama parkir
                System.out.print("Masukkan lama parkir : ");
                int jam = input.nextInt();

                // Memeriksa lama parkir
                if (jam <= 0) {
                    throw new IllegalArgumentException(
                        "Lama parkir harus lebih dari 0."
                    );
                }

                // Menghitung biaya parkir
                int total = kendaraan.hitungBiaya(jam);
                int tarif = total / jam;

                // Menampilkan struk parkir
                System.out.println("==================");
                System.out.println("   STRUK PARKIR   ");
                System.out.println("==================");
                System.out.println("Jenis kendaraan : " + jenis);
                System.out.println("Tarif per jam : Rp" + tarif);
                System.out.println("Lama parkir : " + jam + " jam");
                System.out.println("Total biaya : Rp" + total);

                // Menandakan transaksi berhasil
                berhasil = true;

            } catch (InputMismatchException e) {
                // Menangani input yang bukan bilangan bulat
                System.out.println("Input harus berupa angka.");

                // Menghapus input yang salah
                input.nextLine();

            } catch (IllegalArgumentException e) {
                // Menampilkan pesan kesalahan
                System.out.println(e.getMessage());

            } finally {
                // Menampilkan pesan setelah setiap percobaan
                System.out.println("Pengecekan parkir sudah selesai.");
                System.out.println("==============================");

                if (!berhasil) {
                    System.out.println("Silakan masukkan kembali data.\n");
                }
            }
        }

        // Menutup Scanner
        input.close();
    }
}

