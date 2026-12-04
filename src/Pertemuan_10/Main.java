package Pertemuan_10;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data Karnivora
        System.out.println("===== DATA KARNIVORA =====");

        System.out.print("Jenis hewan: ");
        String jenis1 = input.nextLine();

        System.out.print("Umur: ");
        int umur1 = input.nextInt();
        input.nextLine();

        System.out.print("Habitat: ");
        String habitat1 = input.nextLine();

        System.out.print("Keunikan: ");
        String unik1 = input.nextLine();

        // Input data Herbivora
        System.out.println("\n===== DATA HERBIVORA =====");

        System.out.print("Jenis hewan: ");
        String jenis2 = input.nextLine();

        System.out.print("Umur: ");
        int umur2 = input.nextInt();
        input.nextLine();

        System.out.print("Habitat: ");
        String habitat2 = input.nextLine();

        System.out.print("Keunikan: ");
        String unik2 = input.nextLine();

        // Input data Omnivora
        System.out.println("\n===== DATA OMNIVORA =====");

        System.out.print("Jenis hewan: ");
        String jenis3 = input.nextLine();

        System.out.print("Umur: ");
        int umur3 = input.nextInt();
        input.nextLine();

        System.out.print("Habitat: ");
        String habitat3 = input.nextLine();

        System.out.print("Keunikan: ");
        String unik3 = input.nextLine();

        // Membuat objek
        Hewan h1 = new Karnivora(jenis1, umur1, habitat1, unik1);
        Hewan h2 = new Herbivora(jenis2, umur2, habitat2, unik2);
        Hewan h3 = new Omnivora(jenis3, umur3, habitat3, unik3);

        // Array objek
        Hewan[] daftarHewan = {h1, h2, h3};

        // Menampilkan seluruh data
        for (Hewan h : daftarHewan) {
            System.out.println("\n===== INFORMASI HEWAN =====");
            h.tampilkanData();

            System.out.println("===== AKTIVITAS MAKAN =====");
            h.tampilkanAktivitas();
        }

        input.close();
    }
}

