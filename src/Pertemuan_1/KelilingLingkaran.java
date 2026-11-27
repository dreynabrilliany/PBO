import java.util.Scanner;

public class KelilingLingkaran {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Deklarasi variabel
        double jariJari, keliling;
        double phi = 3.14;

        // Memasukkan jari-jari lingkaran
        System.out.print("Masukkan jari-jari lingkaran: ");
        jariJari = input.nextDouble();

        // Menghitung keliling lingkaran
        keliling = 2 * phi * jariJari;

        // Menampilkan hasil
        System.out.println("Keliling lingkaran = " + keliling);

        input.close();
    }
}