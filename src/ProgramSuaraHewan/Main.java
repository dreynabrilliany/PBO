package ProgramSuaraHewan;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Menampilkan menu pilihan hewan
        System.out.println("=== PROGRAM SUARA HEWAN ===");
        System.out.println("1. Kucing");
        System.out.println("2. Anjing");

        try {
            // Meminta input pilihan pengguna
            System.out.print("Masukkan pilihan : ");
            int pilihan = input.nextInt();

            // Membuat referensi bertipe superclass Hewan
            Hewan hewan;
            String namaHewan;

            // Memilih objek berdasarkan input
            if (pilihan == 1) {
                hewan = new Kucing();
                namaHewan = "Kucing";

            } else if (pilihan == 2) {
                hewan = new Anjing();
                namaHewan = "Anjing";

            } else {
                System.out.println("Pilihan hewan tidak tersedia!!");
                System.out.println("------------------------------");
                input.close();
                return;
            }

            // Menampilkan hewan yang dipilih
            System.out.println("Hewan yang dipilih : " + namaHewan);

            // Memanggil method suara sesuai objek
            hewan.suara();

        } catch (InputMismatchException e) {

            // Menangani input yang bukan angka
            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka.");
            System.out.println("------------------------------");

        }

        input.close();
    }
}

