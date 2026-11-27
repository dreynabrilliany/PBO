import java.util.Scanner;

class Buku {
    String judul;
    String penulis;
    int tahunTerbit;

    Scanner input = new Scanner(System.in);

    Buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    void tampilkanInfo() {
        System.out.println("\n=== DATA BUKU ===");
        System.out.println("Judul       : " + judul);
        System.out.println("Penulis     : " + penulis);
        System.out.println("Tahun Terbit : " + tahunTerbit);
    }
}

public class Main {
    public static void main(String[] args) {

        Buku buku1 = new Buku("Bintang", "Tere Liye", 2017);
        Buku buku2 = new Buku("Dikta Dan Hukum", "Dhian Farah", 2021);

        buku1.tampilkanInfo();
        buku2.tampilkanInfo();
    }
}